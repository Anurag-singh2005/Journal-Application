package net.anuragProject.JournalApp.controller;


import net.anuragProject.JournalApp.entity.User;
import net.anuragProject.JournalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/user")
public class UserControllerV2 {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAll(){
      return userService.getAll();
    }

    @PostMapping
    public void createUser(@RequestBody User user){
        userService.saveEntry(user);
    }

    @PutMapping("/{username}")
    public ResponseEntity<?> updateUser(@RequestBody User user,@PathVariable String username){
        User userinDB=userService.findByUsername(username);
        if(userinDB!=null){
            userinDB.setUsername(user.getUsername());
            userinDB.setPassword(user.getPassword());
            userService.saveEntry(userinDB);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
