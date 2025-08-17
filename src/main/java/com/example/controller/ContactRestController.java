package com.example.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.constants.AppConstants;
import com.example.entity.Contact;
import com.example.props.AppProperties;
import com.example.service.ContactService;

@RestController
@CrossOrigin
public class ContactRestController {
	@Autowired
	private ContactService contactService;
	@Autowired
	private AppProperties appProps;
	
	@PostMapping("/contact")
	public String saveContact(@RequestBody Contact contact) {
		boolean status = contactService.saveContact(contact);
		 Map<String, String> messages = appProps.getMessages();
		
		if(status) {
			return messages.get(AppConstants.CONTACT_SAVE_SUCC) ;
		}else {
		return messages.get(AppConstants.CONTACT_SAVE_FAIL);
		}
		
	}
	@GetMapping("/contacts")
	public List<Contact> getAllContact(){
		return contactService.getAllContacts();
		
		
	}
	
	@GetMapping("/contact/{cid}")
	public Contact editContact(@PathVariable("cid") Integer contactId) {
		return contactService.getContactById(contactId);
		
	}
	@DeleteMapping("/contact/{cid}")
	public String deleteContactById(@PathVariable("cid") Integer contactId) {
		boolean status = contactService.deleteContact(contactId);
		Map<String, String> messages = appProps.getMessages();
		if(status) {
			return messages.get(AppConstants.CONTACT_DEL_SUCC) ;
		}else {
		return messages.get(AppConstants.CONTACT_DEL_FAIL);
		}
		
	}
	
	

}
