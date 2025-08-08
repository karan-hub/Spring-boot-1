package com.test.first;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FirstApplication implements CommandLineRunner {
	@Autowired
	final  Notification notification;

    public FirstApplication(Notification notification) {
        this.notification = notification;
    }

    public static void main(String[] args) {

		SpringApplication.run(FirstApplication.class, args);
	}
	@Override
	public void run(String... args)
	{
		notification.notifyUser();
	}

}
