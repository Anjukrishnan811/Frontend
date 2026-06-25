package com.zoho.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zoho.entity.User;
import com.zoho.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository repository;

    public User signup(User user) {
        return repository.save(user);
    }

    public User login(String username, String password) {

        User user = repository.findByUsername(username);

        if(user != null &&
           user.getPassword().equals(password)) {

            return user;
        }

        return null;
    }

    public User getProfile(Long id) {
        return repository.findById(id).orElse(null);
    }

    public User updateProfile(Long id, User profile) {

        User user = repository.findById(id).orElse(null);

        if(user != null) {

            user.setPhoto(profile.getPhoto());
            user.setFullname(profile.getFullname());
            user.setAddress(profile.getAddress());
            user.setEducation(profile.getEducation());

            return repository.save(user);
        }

        return null;
    }
}