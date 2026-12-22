package com.ankit.librarymanagement.repository;

import com.ankit.librarymanagement.entity.BookIssue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookIssueRepository extends JpaRepository<BookIssue, Long> {

    long countByStatus(String status);

    List<BookIssue> findByStudent_EmailOrderByIssueDateDesc(String email);

}