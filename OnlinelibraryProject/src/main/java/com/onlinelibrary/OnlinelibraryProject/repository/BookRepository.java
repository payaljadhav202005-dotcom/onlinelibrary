package com.onlinelibrary.OnlinelibraryProject.repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.onlinelibrary.OnlinelibraryProject.model.Book;
@Repository
@Qualifier("bookRepo")
public interface BookRepository extends JpaRepository<Book, Integer>{
	
}
