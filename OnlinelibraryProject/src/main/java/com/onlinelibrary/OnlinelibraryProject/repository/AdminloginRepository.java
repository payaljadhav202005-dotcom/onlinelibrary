package com.onlinelibrary.OnlinelibraryProject.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.onlinelibrary.OnlinelibraryProject.model.Adminlogin;

@Repository
@Qualifier("admlogRepo")
public interface AdminloginRepository extends JpaRepository<Adminlogin, Integer> {
	List<Adminlogin>	findAllByEmailIdAndPassword(String emailId,String password);
}
