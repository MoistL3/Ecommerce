package com.example.ecommerceapplication.security.services;

import com.example.ecommerceapplication.Repository.UserRepository;
import com.example.ecommerceapplication.model.User;
import jakarta.transaction.Transactional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
   private UserRepository userRepository ;
   public UserDetailsServiceImpl(UserRepository userRepository){
       this.userRepository = userRepository ;
   }
    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUserName(username)
                .orElseThrow(()-> new UsernameNotFoundException("User Not found with username"));

        return UserDetailsImpl.build(user) ;
    }
}
