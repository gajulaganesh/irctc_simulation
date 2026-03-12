package com.irctc.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.irctc.Entity.User;
import com.irctc.Repository.UserRepository;


@Repository
public class UserDAO {

@Autowired
UserRepository repo;

public User save(User user){
return repo.save(user);
}

public User findByUsername(String username){
return repo.findByUsername(username);
}

}
