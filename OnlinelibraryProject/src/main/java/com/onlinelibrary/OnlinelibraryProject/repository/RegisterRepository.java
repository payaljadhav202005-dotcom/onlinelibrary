package com.onlinelibrary.OnlinelibraryProject.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.onlinelibrary.OnlinelibraryProject.model.Register;

@Repository
@Qualifier("regRepo")
public interface RegisterRepository extends JpaRepository<Register, Integer> {

    // Note: The method names must match the field names exactly (case-sensitive)
    List<Register> findAllByEmailidAndPassword(String emailid, String password);

    Register findByEmailid(String emailid);
}
