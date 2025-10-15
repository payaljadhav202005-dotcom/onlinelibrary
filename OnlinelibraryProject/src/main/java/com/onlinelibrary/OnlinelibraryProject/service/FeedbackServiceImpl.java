package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.onlinelibrary.OnlinelibraryProject.exception.ResourceNotFoundException;
import com.onlinelibrary.OnlinelibraryProject.model.Feedback;
import com.onlinelibrary.OnlinelibraryProject.repository.FeedbackRepository;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    @Autowired
    @Qualifier("feedRepo")
    private FeedbackRepository feedRepo;

    @Override
    public Feedback insert(Feedback r) {
        return feedRepo.save(r);
    }

    @Override
    public void delete(int id) {
        Feedback r = feedRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Feedback not found with ID: " + id));
        feedRepo.deleteById(id);
    }

    @Override
    public Feedback update(int id, Feedback r) {
        Feedback rold = feedRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Feedback not found with ID: " + id));
        rold.setName(r.getName());
        rold.setEmailid(r.getEmailid());
        rold.setFeedback(r.getFeedback());
        return feedRepo.save(rold);
    }

    @Override
    public Feedback search(int id) {
        return feedRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Feedback not found with ID: " + id));
    }

    @Override
    public List<Feedback> getAll() {
        return feedRepo.findAll();
    }

    @Override
    public Feedback searchbyemail(String emailid) {
        return (Feedback) feedRepo.findAllByEmailid(emailid);
    }
}
