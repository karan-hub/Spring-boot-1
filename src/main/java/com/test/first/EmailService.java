package com.test.first;

import org.springframework.stereotype.Service;

@Service
public class EmailService implements  MessageService{

    @Override
    public String msg() {
        return "Email sent";
    }
}
