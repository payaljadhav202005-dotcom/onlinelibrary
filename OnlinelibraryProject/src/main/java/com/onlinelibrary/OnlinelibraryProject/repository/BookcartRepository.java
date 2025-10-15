package com.onlinelibrary.OnlinelibraryProject.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.onlinelibrary.OnlinelibraryProject.model.Bookcart;

public interface BookcartRepository extends JpaRepository<Bookcart, Integer> {
    Optional<Bookcart> findByEmailid(String emailid); // Optional is safer than returning null
}
