package com.Cyberbullying_Detection_System.CDS.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Cyberbullying_Detection_System.CDS.Model.CommentRecord;

@Repository
public interface CommentRepositories extends JpaRepository<CommentRecord, Long> {
}