package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.onlinelibrary.OnlinelibraryProject.exception.ResourceNotFoundException;
import com.onlinelibrary.OnlinelibraryProject.model.Book;
import com.onlinelibrary.OnlinelibraryProject.repository.BookRepository;
@Service
public class BookServiceImpl implements BookService{
	@Autowired
	@Qualifier("bookRepo")
	private BookRepository bookRepo;
	@Override
	public Book insert(Book r) {
		// TODO Auto-generated method stub
		return bookRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Book r=bookRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("not found"+id));
		bookRepo.deleteById(id);
		
	}

	@Override
	public Book update(int id, Book r) {
		Book rold=bookRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("not found"+id));
		rold.setbookid(r.getbookid());
		rold.setName(r.getName());
		rold.setLanguage(r.getLanguage());
		rold.setAuthornm(r.getAuthornm());
		rold.setPrize(r.getPrize());
		return bookRepo.save(rold);
	}

	@Override
	public Book search(int id) {
		Book rold=bookRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("not found"+id));
		return rold;
	}

	@Override
	public List<Book> getAll() {
		// TODO Auto-generated method stub
		return bookRepo.findAll();
	}

}
