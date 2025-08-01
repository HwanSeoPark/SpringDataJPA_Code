package com.pppspring.demo;

import java.util.NoSuchElementException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.pppspring.demo.entity.Person;
import com.pppspring.demo.repository.PersonRepository;

@SpringBootApplication
public class GettingStartApplication {

	public static void main(String[] args) {
		SpringApplication.run(GettingStartApplication.class, args);
	}
	
	@Bean
	CommandLineRunner runner(PersonRepository repository) {
		
		return args -> {
			Person person = new Person();
			person.setName("John");

			///////////////////////////////
			repository.save(person); // insert Query가 나감
			///////////////////////////////
			
			Person saved = repository.
					findById(person.getId()). // select Query가 나감
					orElseThrow(NoSuchElementException::new);
	    };
	}

}
