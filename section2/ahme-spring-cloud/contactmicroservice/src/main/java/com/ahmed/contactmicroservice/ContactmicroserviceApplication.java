package com.ahmed.contactmicroservice;

import java.util.Date;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.ahmed.contactmicroservice.entities.Contact;
import com.ahmed.contactmicroservice.repo.ContactRepo;

@SpringBootApplication
public class ContactmicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ContactmicroserviceApplication.class, args);


	}

	@Bean
CommandLineRunner commandLineRunner(ContactRepo contactRepo) {
    return args -> {
        contactRepo.save(Contact.builder()
            .name("Ahmed Mejrissi")
            .emailContact("ahmed@gmail.com")
            .dateCreation(new Date())
            .build());

        contactRepo.save(Contact.builder()
            .name("Sara Ben Ali")
            .emailContact("sara@gmail.com")
            .dateCreation(new Date())
            .build());
    };
}


}
