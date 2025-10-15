package com.onlinelibrary.OnlinelibraryProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.onlinelibrary.OnlinelibraryProject.exception.ResourceNotFoundException;
import com.onlinelibrary.OnlinelibraryProject.model.Register;
import com.onlinelibrary.OnlinelibraryProject.repository.RegisterRepository;

@Service
public class RegisterServiceImpl implements RegisterService {

    @Autowired
    @Qualifier("regRepo")
    private RegisterRepository regRepo;

    @Override
    public Register insert(Register r) {
        return regRepo.save(r);
    }

    @Override
    public void delete(int id) {
        Register r = regRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Register not found with id: " + id));
        regRepo.deleteById(id);
    }

    @Override
    public Register update(int id, Register r) {
        Register existing = regRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Register not found with id: " + id));
        existing.setAddress(r.getAddress());
        existing.setCity(r.getCity());
        existing.setGender(r.getGender());
        existing.setMobile(r.getMobile());
        existing.setName(r.getName());
        existing.setPassword(r.getPassword());
        return regRepo.save(existing);
    }

    @Override
    public Register search(int id) {
        return regRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Register not found with id: " + id));
    }

    @Override
    public List<Register> getAll() {
        return regRepo.findAll();
    }

    @Override
    public List<Register> login(String emailid, String password) {
        return regRepo.findAllByEmailidAndPassword(emailid, password);
    }

    @Override
    public Register searchbyemail(String emailid) {
        return regRepo.findByEmailid(emailid);
    }
}
