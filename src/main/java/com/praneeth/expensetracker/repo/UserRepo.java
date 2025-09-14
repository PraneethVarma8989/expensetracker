package com.praneeth.expensetracker.repo;

import com.praneeth.expensetracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
    public User findByUserName(String userName);
}
