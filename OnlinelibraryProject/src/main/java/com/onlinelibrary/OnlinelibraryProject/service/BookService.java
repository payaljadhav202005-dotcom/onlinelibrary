package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.onlinelibrary.OnlinelibraryProject.model.Book;

@Service
public interface BookService {
	Book insert (Book r);
	void delete(int id);
	Book update(int id,Book r);
	Book search (int id);
	List<Book> getAll();
}
