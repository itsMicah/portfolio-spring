package com.itsMicah.app.controllers

import com.itsMicah.app.domain.File
import com.itsMicah.app.services.FileService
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

        // new file
        javaFile = new java.io.File('./src/main/resources/lol.jpg')
        multipartFile = new MockMultipartFile('file', javaFile.getBytes())

        file = new File()
        file.id = 1
        file.title = 'test file'
        file.description = 'test description'
    }

    void 'upload new file'() {
        when: 'i upload a new file'
        def actualFileId = fileController.createFile(multipartFile, file.title, file.description, '')

        then: 'i verify the file was generated, store, saved and tags added'
        1 * fileController.fileService.validateFileType(_)
        1 * fileController.fileService.generateNewFile(*_) >> file
        1 * fileController.fileService.storeFile(*_)
        1 * fileController.fileService.saveFile(_) >> file
        1 * fileController.tagService.updateFileTags(*_)

        and: 'i verify the file was successfully returned'
        actualFileId == file.id
    }

}
