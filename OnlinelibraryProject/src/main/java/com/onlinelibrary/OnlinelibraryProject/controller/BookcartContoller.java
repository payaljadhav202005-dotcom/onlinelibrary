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

import com.onlinelibrary.OnlinelibraryProject.model.Bookcart;
import com.onlinelibrary.OnlinelibraryProject.repository.BookcartRepository;
import com.onlinelibrary.OnlinelibraryProject.service.BookcartService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class BookcartContoller {
	@Autowired
	private BookcartService es;
	
	@GetMapping("/bookcart")
	public List<Bookcart> getallemps()
	{
	 List<Bookcart> ls=es.getAll();
	 return ls;
	}
	@PostMapping("/bookcart")
	public ResponseEntity<Bookcart> addem(@Valid @RequestBody Bookcart e)
	{
		Bookcart em=es.insert(e);
		return new ResponseEntity<Bookcart>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/bookcart/{id}")
	public ResponseEntity<Void> del(@PathVariable("id") int id)
	{
		es.delete(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	@PutMapping("/bookcart/{id}")
	public ResponseEntity<Bookcart> update(@PathVariable("id") int id,@Valid @RequestBody Bookcart emp)
	{
		Bookcart em=es.update(id, emp);
		return new ResponseEntity<Bookcart>(em,HttpStatus.OK);
	}
	@GetMapping("/bookcart/{id}")
	public ResponseEntity<Bookcart> search(@PathVariable("id") int id)
	{
		Bookcart em=es.search(id);
		return new ResponseEntity<Bookcart>(em,HttpStatus.OK);
	}
	@GetMapping("/bookcart/{emailid}")
	public ResponseEntity<Bookcart> searchbyemail(@PathVariable("id")String emailid)
	{
		Bookcart em=es.searchbyemail(emailid);
		return new ResponseEntity<Bookcart>(em,HttpStatus.OK);
	}
}
