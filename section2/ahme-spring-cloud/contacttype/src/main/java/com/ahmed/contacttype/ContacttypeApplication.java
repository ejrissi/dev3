package com.ahmed.contacttype;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.ahmed.contacttype.entities.ContactType;
import com.ahmed.contacttype.repos.ContactTypeRepository;

@SpringBootApplication
public class ContacttypeApplication {

	public static void main(String[] args) {
		SpringApplication.run(ContacttypeApplication.class, args);
	}

	@Bean
CommandLineRunner commandLineRunner(ContactTypeRepository contactTypeRepository) {
    return args -> {
        contactTypeRepository.save(ContactType.builder()
                .contactName("Customer")
                .build());

        contactTypeRepository.save(ContactType.builder()
                .contactName("Supplier")
                .build());
    };
}


}
