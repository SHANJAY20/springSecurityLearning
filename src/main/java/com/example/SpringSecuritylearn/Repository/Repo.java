package com.example.SpringSecuritylearn.Repository;

import com.example.SpringSecuritylearn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repo extends JpaRepository<User,Long> {
    User findByName(String name);
}
