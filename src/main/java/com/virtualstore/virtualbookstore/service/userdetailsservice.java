package com.virtualstore.virtualbookstore.service;

import com.virtualstore.virtualbookstore.model.User;
import com.virtualstore.virtualbookstore.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;
@Service
public class userdetailsservice implements UserDetailsService{
    @Autowired
    private UserRepo repo;

    @Override

    public UserDetails loadUserByUsername(String  email) throws UsernameNotFoundException {

        User user = repo.findByEmail(email)
                .orElseThrow(()->
                        new UsernameNotFoundException("User not found with email" + email));

        return new UserPrincipal(user);
    }

}
