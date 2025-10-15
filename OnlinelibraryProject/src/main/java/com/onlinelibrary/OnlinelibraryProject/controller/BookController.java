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

import com.onlinelibrary.OnlinelibraryProject.model.Book;
import com.onlinelibrary.OnlinelibraryProject.service.BookService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class BookController {
	@Autowired
	private BookService es;
	@GetMapping("/book")
	public List<Book> getallemps()
	{
	 List<Book> ls=es.getAll();
	 return ls;
	}
	@PostMapping("/book")
	public ResponseEntity<Book> addem(@Valid @RequestBody Book e)
	{
		Book em=es.insert(e);
		return new ResponseEntity<Book>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/book/{id}")
	public ResponseEntity<Void> del(@PathVariable("id") int id)
	{
		es.delete(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	@PutMapping("/book/{id}")
	public ResponseEntity<Book> update(@PathVariable("id") int id,@Valid @RequestBody Book emp)
	{
		Book em=es.update(id, emp);
		return new ResponseEntity<Book>(em,HttpStatus.OK);
	}
	@GetMapping("/book/{id}")
	public ResponseEntity<Book> search(@PathVariable("id") int id)
	{
		Book em=es.search(id);
		return new ResponseEntity<Book>(em,HttpStatus.OK);
	}

}
