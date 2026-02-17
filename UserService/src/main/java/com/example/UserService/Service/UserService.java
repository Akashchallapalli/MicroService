package com.example.UserService.Service;

import com.example.UserService.Entity.UserEntity;
import com.example.UserService.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public UserEntity createUser(UserEntity user) {
        return repository.save(user);
    }

    public List<UserEntity> getAllUsers() {
        return repository.findAll();
    }

    public UserEntity getUserById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}
