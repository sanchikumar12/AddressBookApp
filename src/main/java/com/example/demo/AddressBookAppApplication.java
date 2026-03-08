package com.example.demo;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.Service.AddressBook;
import com.model.Contact;

@SpringBootApplication
public class AddressBookAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(AddressBookAppApplication.class, args);
		
		System.out.println("Welcome to Address Book System");
		
	
		
		AddressBook addressBook = new AddressBook();
		Contact c =new Contact();
		
		
		addressBook.addContact();
	
	
	}

}
