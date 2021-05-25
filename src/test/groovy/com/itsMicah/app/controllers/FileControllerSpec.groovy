package com.itsMicah.app.controllers

import com.itsMicah.app.domain.File
import com.itsMicah.app.dto.EditFile
import com.itsMicah.app.exceptions.FileNotFoundException
import com.itsMicah.app.services.FileService
import com.itsMicah.app.services.GoogleStorageService
import com.itsMicah.app.services.TagService
import org.springframework.mock.web.MockMultipartFile
import org.springframework.web.multipart.MultipartFile
import spock.lang.Specification

class FileControllerSpec extends Specification {

    FileController fileController

    File file
    java.io.File javaFile
    MultipartFile multipartFile

    void setup() {
        fileController = new FileController()
        fileController.fileService = Mock(FileService)
        fileController.tagService = Mock(TagService)
        fileController.googleStorageService = Mock(GoogleStorageService)

        // new file
        javaFile = new java.io.File('./src/main/resources/lol.jpg')
        multipartFile = new MockMultipartFile('file', javaFile.getBytes())

        file = new File()
        file.id = 1
        file.name = 'test file'
        file.title = 'test file'
        file.description = 'test description'
    }

    void 'upload new file'() {
        when: 'i upload a new file'
        Long actualFileId = fileController.createFile(multipartFile, file.title, file.description)

        then: 'i verify the file was generated, store, saved and tags added'
        1 * fileController.fileService.validateFileType(_)
        1 * fileController.fileService.generateNewFile(*_) >> file
        1 * fileController.googleStorageService.createFile(*_)
        1 * fileController.fileService.saveFile(_) >> file

        and: 'i verify the file was successfully returned'
        actualFileId == file.id
    }

    void 'get file by id'() {
        when: 'i fetch a file by id'
        File actualFile = fileController.getFile(file.id)

        then: 'i should receive the file'
        1 * fileController.fileService.getFile(_) >> Optional.of(file)
        actualFile.id == file.id
    }

    void 'get nonexistent file'() {
        when: 'i fetch a file by id'
        File actualFile = fileController.getFile(file.id)

        then: 'i should receive the file'
        1 * fileController.fileService.getFile(_) >> Optional.empty()
        thrown(FileNotFoundException)
        ! actualFile
    }

    void 'edit file by id'() {
        given: 'i edit a file'
        EditFile editedFile = new EditFile()
        editedFile.title = 'new title'
        editedFile.description = 'description has been edited'

        when: 'edit a file by id'
        fileController.editFile(file.id, editedFile)

        then: 'i verify the file was edited'
        1 * fileController.fileService.getFile(_) >> Optional.of(file)
        1 * fileController.fileService.saveFile(_)
    }

    void 'edit nonexistent file'() {
        given: 'i edit a file'
        EditFile editedFile = new EditFile()
        editedFile.title = 'new title'
        editedFile.description = 'description has been edited'

        when: 'edit a file by id'
        fileController.editFile(file.id, editedFile)

        then: 'i verify the file was edited'
        1 * fileController.fileService.getFile(_) >> Optional.empty()
        thrown(FileNotFoundException)
    }

    void 'delete file by id'() {
        when: 'i delete a file by id'
        Boolean actual = fileController.deleteFile(file.id)

        then: 'the file should be deleted'
        1 * fileController.fileService.deleteFile(_)
        actual
    }
}
