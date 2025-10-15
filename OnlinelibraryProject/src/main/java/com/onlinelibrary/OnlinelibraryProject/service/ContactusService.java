package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.onlinelibrary.OnlinelibraryProject.model.Contactus;
@Service
public interface ContactusService {
	Contactus insert (Contactus r);
	void delete(int id);
	Contactus update(int id,Contactus r);
	Contactus search (int id);
	List<Contactus> getAll();
	Contactus searchbyemail(String emailid);
}