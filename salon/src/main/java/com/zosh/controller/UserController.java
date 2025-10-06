package com.zosh.controller;

import com.zosh.exception.UserException;
import com.zosh.model.User;
import com.zosh.repository.UserRepository;
import com.zosh.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class UserController {

   @Autowired
   private  UserService userService;

    @PostMapping("/api/users")
    private ResponseEntity<User> createUser(@RequestBody @Valid User user) throws Exception {
       User createUser=userService.createUser(user);
       return new ResponseEntity<>(createUser, HttpStatus.CREATED);


        //          return new ResponseEntity<>()
//
   }

    @GetMapping("/api/users")
    public ResponseEntity<List<User>> getUser()  throws Exception{
   List<User> users=userService.getAllUsers();
        return new ResponseEntity<>(users, HttpStatus.OK);

    }

    @GetMapping("/api/users/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable("userId") Long id)  throws Exception{

      User user=userService.getUserById(id);
      return new ResponseEntity<>(user,HttpStatus.OK);

    }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<User> updateUser(@RequestBody User user,
                           @PathVariable Long id) throws Exception{

        User updaUser=userService.updateUser(id,user);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }

    @DeleteMapping("/api/users/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) throws Exception{
 userService.deleteUser(id);
 return new ResponseEntity<>("user deleted",HttpStatus.ACCEPTED);



    }

}
