package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.onlinelibrary.OnlinelibraryProject.model.Adminlogin;

@Service
public interface AdminloginService {
	Adminlogin insert (Adminlogin r);
	void delete(int id);
	Adminlogin update(int id,Adminlogin r);
	Adminlogin search (int id);
	List<Adminlogin> getAll();
	List<Adminlogin> login(String emailId,String password);
}
