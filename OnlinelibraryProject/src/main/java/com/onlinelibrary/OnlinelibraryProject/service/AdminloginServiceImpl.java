package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.onlinelibrary.OnlinelibraryProject.exception.ResourceNotFoundException;
import com.onlinelibrary.OnlinelibraryProject.model.Adminlogin;
import com.onlinelibrary.OnlinelibraryProject.repository.AdminloginRepository;

@Service
public class AdminloginServiceImpl implements AdminloginService {
	@Autowired
	@Qualifier("admlogRepo")
	private AdminloginRepository admlogRepo;
	@Override
	public Adminlogin insert(Adminlogin r) {
		// TODO Auto-generated method stub
		return admlogRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Adminlogin r=admlogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("not found"+id));
		admlogRepo.deleteById(id);
		
	}

	@Override
	public Adminlogin update(int id, Adminlogin r) {
		Adminlogin rold=admlogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("not found"+id));
		rold.setAid(r.getAid());
		rold.setEmailid(r.getEmailid());
		rold.setPassword(r.getPassword());
		return admlogRepo.save(rold);
	}

	@Override
	public Adminlogin search(int id) {
		Adminlogin rold=admlogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("not found"+id));
		return rold;
	}

	@Override
	public List<Adminlogin> getAll() {
		// TODO Auto-generated method stub
		return admlogRepo.findAll();
	}

	@Override
	public List<Adminlogin> login(String emailid, String password) {
		return admlogRepo.findAllByEmailIdAndPassword(emailid, password);
	}

}
