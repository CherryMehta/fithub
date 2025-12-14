package com.fithub.fithub.Service;

import com.fithub.fithub.Model.UserPrinciple;
import com.fithub.fithub.Model.UserInfo;
import com.fithub.fithub.Repository.AuthRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private  AuthRepo authRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserInfo user = authRepo.findByEmail(email);

        return new UserPrinciple(user);
    }

    public UserInfo getCurrentUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserPrinciple userPrinciple) {
            return authRepo.findByEmail(userPrinciple.getUsername());
        }
        return null;
    }

}