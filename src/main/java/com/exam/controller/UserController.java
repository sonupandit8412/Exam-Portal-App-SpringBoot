package com.exam.controller;

import com.exam.entity.Role;
import com.exam.entity.User;
import com.exam.entity.UserRole;
import com.exam.helper.UserNotFoundException;
import com.exam.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

         //create user
         @PostMapping("/")
         public User createUser(@RequestBody User user) throws Exception {
             System.out.println("User Enter:- "+user);

        user.setProfile("default.png");
        Set<UserRole> roles=new HashSet<>();

        Role role=new Role();
        role.setRoleId(46L);
        role.setRoleName("NORMAL");

        UserRole userRole=new UserRole();
        userRole.setUser(user);
        userRole.setRole(role);

        roles.add(userRole);

        return  this.userService.createUser(user,roles);


         }

         @GetMapping("/{userName}")
         public User getUser(@PathVariable("userName")String userName){

             return  this.userService.getUser(userName);
         }

         @DeleteMapping("/{userId}")
         public void deleteUser(@PathVariable("userId") Long userId){

             this.userService.deleteUser(userId);
         }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> handleUserNotFoundException(UserNotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

}
