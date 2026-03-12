package com.irctc.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.irctc.Dao.UserDAO;
import com.irctc.Entity.User;

@Service
public class UserService {

@Autowired
UserDAO dao;

public User signup(User user){
return dao.save(user);
}

public User login(String username,String password){

User user=dao.findByUsername(username);

if(user!=null && user.getPassword().equals(password))
return user;

return null;
}

}
