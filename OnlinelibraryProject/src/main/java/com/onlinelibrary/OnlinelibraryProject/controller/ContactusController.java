package com.onlinelibrary.OnlinelibraryProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.onlinelibrary.OnlinelibraryProject.model.Contactus;
import com.onlinelibrary.OnlinelibraryProject.service.ContactusService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class ContactusController {
	@Autowired
	private ContactusService es;
	
	@GetMapping("/contactus")
	public List<Contactus> getallemps()
	{
	 List<Contactus> ls=es.getAll();
	 return ls;
	}
	@PostMapping("/contactus")
	public ResponseEntity<Contactus> addem(@Valid @RequestBody Contactus e)
	{
		Contactus em=es.insert(e);
		return new ResponseEntity<Contactus>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/contactus/{id}")
	public ResponseEntity<Void> del(@PathVariable("id") int id)
	{
		es.delete(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	@PutMapping("/contactus/{id}")
	public ResponseEntity<Contactus> update(@PathVariable("id") int id,@Valid @RequestBody Contactus emp)
	{
		Contactus em=es.update(id, emp);
		return new ResponseEntity<Contactus>(em,HttpStatus.OK);
	}
	@GetMapping("/contactus/{id}")
	public ResponseEntity<Contactus> search(@PathVariable("id") int id)
	{
		Contactus em=es.search(id);
		return new ResponseEntity<Contactus>(em,HttpStatus.OK);
	}
	@GetMapping("/contactus/{emailid}")
	public ResponseEntity<Contactus> searchbyemail(@PathVariable("id")String emailid)
	{
		Contactus em=es.searchbyemail(emailid);
		return new ResponseEntity<Contactus>(em,HttpStatus.OK);
	}
}
