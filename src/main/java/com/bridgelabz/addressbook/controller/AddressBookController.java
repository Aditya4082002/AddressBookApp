package com.bridgelabz.addressbook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bridgelabz.addressbook.dto.ContactDTO;
import com.bridgelabz.addressbook.model.Contact;
import com.bridgelabz.addressbook.service.AddressBookService;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {
	
	@Autowired
	private AddressBookService service;

	//Add Contact
	@PostMapping("/contacts")
	public Contact addContact(@RequestBody ContactDTO dto) {
		return service.addContact(dto);
	}
	
	//Get All contacts
	@GetMapping("/contacts")
	public List<Contact> getAllContacts(){
		return service.getAllContact();
	}
	
	//Get Contact by id
	@GetMapping("/contacts/{id}")
	public Contact getContactById(@PathVariable int id) {
		return service.getContactById(id);
	}
	
	//Update Contact 
	@PutMapping("/contacts/{id}")
	public Contact updateContact(@PathVariable int id,@RequestBody Contact contact) {
		return service.updateContact(id,contact);
	}
	
	//Delete Contact
	@DeleteMapping("/contacts/{id}")
	public void deleteContact(@PathVariable int id) {
		service.deleteContact(id);
	}
	
	
}