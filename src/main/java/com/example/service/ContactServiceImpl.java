package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.example.entity.Contact;
import com.example.repository.ContactRepository;
@Service
public class ContactServiceImpl implements ContactService {
	@Autowired
	private ContactRepository contactRepository;
	@Override
	public boolean saveContact(Contact contact) {
		 contact.setActivesw("Y");
	 Contact save = contactRepository.save(contact);
	
	 if(save.getContactId()!=null) {
		 return true;
	 }
		return false;
	}

	@Override
	public List<Contact> getAllContacts() {
		Contact contact = new Contact();
		contact.setActivesw("Y");
		return contactRepository.findAll(Example.of(contact));
	}

	@Override
	public Contact getContactById(Integer ContactId) {
	Optional<Contact> findById = contactRepository.findById(ContactId);
	if(findById.isPresent()) {
		return findById.get();
	}
		return null;
	}

	@Override
	public boolean deleteContact(Integer ContactId) {
		Optional<Contact> findById = contactRepository.findById(ContactId);
		if(findById.isPresent()) {
			Contact contact = findById.get();
			contact.setActivesw("N");
			contactRepository.save(contact);
			return true;
		}
		return false;
	}

}
