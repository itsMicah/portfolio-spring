package com.itsMicah.app

import com.itsMicah.app.controllers.ExceptionHandlerController;
import com.itsMicah.app.controllers.PostController
import com.itsMicah.app.controllers.TagController
import com.itsMicah.app.controllers.UserController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest
import spock.lang.Ignore;
import spock.lang.Specification;

@Ignore
@SpringBootTest
class AppApplicationSpec extends Specification {

    @Autowired(required = false)
    private PostController postController;

    @Autowired(required = false)
    private TagController tagController;

    @Autowired(required = false)
    private UserController userController;

    @Autowired(required = false)
    private ExceptionHandlerController exceptionHandlerController;

    void "when context is loaded then all expected beans are created"() {
        expect: "the PostController is created"
        postController

        and: "the TagController is created"
        tagController

        and: "the UserController is created"
        userController

        and: "the ExceptionHandlerController is created"
        exceptionHandlerController
    }

}
