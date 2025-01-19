package com.exam.service;

import com.exam.entity.User;
import com.exam.entity.UserRole;

import java.util.Set;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

public interface UserService {

    //create user
    public User createUser(User user, Set<UserRole> userRoles)throws Exception;

    //get user by username
    public  User getUser(String userName);

    //delete user by id
    public void deleteUser(Long userId);
}
