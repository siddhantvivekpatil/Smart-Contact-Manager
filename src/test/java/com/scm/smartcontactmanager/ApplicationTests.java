package com.scm.smartcontactmanager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import com.scm.smartcontactmanager.services.EmailService;


@SpringBootTest
public class ApplicationTests {

    @Autowired
    private EmailService service;

    @org.junit.jupiter.api.Test
    void sendEmailTest() {
        service.sendEmail("siddhantvivekpatilsp@gmail.com", "just managing email service",
                "this is scm project working on email service ok");

    }
}

