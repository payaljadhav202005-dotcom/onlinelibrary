package com.onlinelibrary.OnlinelibraryProject.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.onlinelibrary.OnlinelibraryProject.model.Contactus;

@Repository
@Qualifier("conusRepo")
public interface ContactusRepository extends JpaRepository<Contactus, Integer> {
    
    // FIXED: Match the exact field name from the Contactus entity
    List<Contactus> findAllByEmailid(String emailid);
}
