package com.bridgelabz.addressbook.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bridgelabz.addressbook.dto.ContactDTO;
import com.bridgelabz.addressbook.model.Contact;
import com.bridgelabz.addressbook.repository.AddressBookRepository;

@Service
public class AddressBookService {

	@Autowired
	private AddressBookRepository repository;
	
	//Add Contact
	public Contact addContact(ContactDTO dto) {
		Contact contact = new Contact(dto);
		return repository.save(contact);
		
	}
	
	//Get All Contacts
	public List<Contact> getAllContact(){
		return repository.findAll();
	}
	
	//Get Contact By Id
	public Contact getContactById(Integer id) {
		return repository.findById(id).orElse(null);
	}
	
	//Update contact
	public Contact updateContact(Integer id,Contact updatedContact) {
		Contact existingContact=repository.findById(id).orElse(null);
		
		if(existingContact!=null) {
			existingContact.setName(updatedContact.getName());
			existingContact.setCity(updatedContact.getCity());
	        existingContact.setPhone(updatedContact.getPhone());
	        existingContact.setEmail(updatedContact.getEmail());
	        return repository.save(existingContact);
		}
		return null;
	}
	
	//Delete Contact
	public String deleteContact(Integer id) {
		repository.deleteById(id);
		return "Contact deleted successfully";
	}
}