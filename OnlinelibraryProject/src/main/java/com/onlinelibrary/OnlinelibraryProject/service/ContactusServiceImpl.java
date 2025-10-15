package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.onlinelibrary.OnlinelibraryProject.exception.ResourceNotFoundException;
import com.onlinelibrary.OnlinelibraryProject.model.Contactus;
import com.onlinelibrary.OnlinelibraryProject.repository.ContactusRepository;

@Service
public class ContactusServiceImpl implements ContactusService {

    @Autowired
    @Qualifier("conusRepo")
    private ContactusRepository conusRepo;

    @Override
    public Contactus insert(Contactus r) {
        return conusRepo.save(r);
    }

    @Override
    public void delete(int id) {
        Contactus r = conusRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contactus not found with ID: " + id));
        conusRepo.deleteById(id);
    }

    @Override
    public Contactus update(int id, Contactus r) {
        Contactus rold = conusRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contactus not found with ID: " + id));
        rold.setRegid(r.getRegid());
        rold.setName(r.getName());
        rold.setEmailid(r.getEmailid());
        rold.setMobile(r.getMobile());
        return conusRepo.save(rold);
    }

    @Override
    public Contactus search(int id) {
        return conusRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contactus not found with ID: " + id));
    }

    @Override
    public List<Contactus> getAll() {
        return conusRepo.findAll();
    }

    @Override
    public Contactus searchbyemail(String emailid) {
        return (Contactus) conusRepo.findAllByEmailid(emailid);  // FIXED: use correct method and return type
    }
}
