package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.onlinelibrary.OnlinelibraryProject.model.Feedback;

@Service
public interface FeedbackService {
	Feedback insert (Feedback r);
	void delete(int id);
	Feedback update(int id,Feedback r);
	Feedback search (int id);
	List<Feedback> getAll();
	Feedback searchbyemail(String emailid);
}
