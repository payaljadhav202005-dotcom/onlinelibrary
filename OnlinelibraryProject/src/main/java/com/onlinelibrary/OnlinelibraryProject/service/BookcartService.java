package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import com.onlinelibrary.OnlinelibraryProject.model.Bookcart;
import com.onlinelibrary.OnlinelibraryProject.repository.BookcartRepository;

public interface BookcartService {
	Bookcart insert (Bookcart r);
	void delete(int id);
	Bookcart update(int id,Bookcart r);
	Bookcart search (int id);
	List<Bookcart> getAll();
	Bookcart searchbyemail(String emailid);
}
