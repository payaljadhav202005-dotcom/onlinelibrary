package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.onlinelibrary.OnlinelibraryProject.model.Register;
@Service
public interface RegisterService {
	Register insert (Register r);
	void delete(int id);
	Register update(int id,Register r);
	Register search (int id);
	List<Register> getAll();
	List<Register> login(String emailid,String password);
	Register searchbyemail(String emailid);
}
