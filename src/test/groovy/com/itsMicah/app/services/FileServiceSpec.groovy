package com.itsMicah.app.services

import com.itsMicah.app.domain.File
import com.itsMicah.app.exceptions.InvalidFileTypeException
import com.itsMicah.app.repositories.FileRepository
import org.springframework.mock.web.MockMultipartFile
import org.springframework.web.multipart.MultipartFile
import spock.lang.Specification

class FileServiceSpec extends Specification {

    FileService fileService

    File file

    void setup() {
        fileService = new FileService()
        fileService.fileRepository = Mock(FileRepository)
        fileService.googleStorageService = Mock(GoogleStorageService)

        file = new File()
        file.id = 1
        file.title = 'test title'
        file.description = 'test description'
    }

    void 'valid file type upload'() {
        given: 'i create invalid file type'
        java.io.File javaFile = new java.io.File('./src/main/resources/lol.jpg')
        MultipartFile multipartFile = new MockMultipartFile('lol.jpg', 'lol.jpg', 'image/jpeg', javaFile.getBytes())

        when: 'i upload the invalid file'
        fileService.validateFileType(multipartFile)

        then: 'i verify the file is accepted'
        notThrown(InvalidFileTypeException)
    }

    void 'invalid file type upload'() {
        given: 'i create invalid file type'
        java.io.File javaFile = new java.io.File('./src/main/resources/lol.jpg')
        MultipartFile multipartFile = new MockMultipartFile('lol.jpg', 'lol.jpg', 'image/mov', javaFile.getBytes())

        when: 'i upload the invalid file'
        fileService.validateFileType(multipartFile)

        then: 'i verify the file is rejected'
        thrown(InvalidFileTypeException)
    }

    void 'delete file by id'() {
        when: 'i delete a file by id'
        fileService.deleteFile(file.id)

        then: 'the file should be deleted'
        1 * fileService.fileRepository.findById(_) >> Optional.of(file)
        1 * fileService.googleStorageService.deleteFile(_)
        1 * fileService.fileRepository.deleteById(_)
    }

}
