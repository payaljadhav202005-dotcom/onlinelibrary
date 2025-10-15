package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.onlinelibrary.OnlinelibraryProject.exception.ResourceNotFoundException;
import com.onlinelibrary.OnlinelibraryProject.model.Bookcart;
import com.onlinelibrary.OnlinelibraryProject.repository.BookcartRepository;

@Service
public class BookcartServiceImpl implements BookcartService {

    @Autowired
    private BookcartRepository bookcartRepo;

    @Override
    public Bookcart insert(Bookcart r) {
        return bookcartRepo.save(r);
    }

    @Override
    public void delete(int id) {
        Bookcart r = bookcartRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Bookcart not found with id: " + id));
        bookcartRepo.deleteById(id);
    }

    @Override
    public Bookcart update(int id, Bookcart r) {
        Bookcart existing = bookcartRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Bookcart not found with id: " + id));

        existing.setBookname(r.getBookname());
        existing.setEmailid(r.getEmailid());
        existing.setAmount(r.getAmount());
        existing.setPrize(r.getPrize());
        existing.setQuantity(r.getQuantity());

        return bookcartRepo.save(existing);
    }

    @Override
    public Bookcart search(int id) {
        return bookcartRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Bookcart not found with id: " + id));
    }

    @Override
    public List<Bookcart> getAll() {
        return bookcartRepo.findAll();
    }

    @Override
    public Bookcart searchbyemail(String emailid) {
        return bookcartRepo.findByEmailid(emailid).orElseThrow(() -> new ResourceNotFoundException("Bookcart not found with email: " + emailid));
    }
}
