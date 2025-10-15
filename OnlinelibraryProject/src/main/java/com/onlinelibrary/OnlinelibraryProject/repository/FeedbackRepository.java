package com.onlinelibrary.OnlinelibraryProject.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.onlinelibrary.OnlinelibraryProject.model.Feedback;

@Repository
@Qualifier("feedRepo")
public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {
    List<Feedback> findAllByEmailid(String emailid); // ✅ field name should exactly match entity's field name
}
