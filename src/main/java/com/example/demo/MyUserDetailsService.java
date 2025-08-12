package com.example.demo;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.demo.dto.UserPrincipal;
import com.example.demo.dto.UsersFromDb;
import com.example.demo.repository.EmployeeRepository;


@Component
public class MyUserDetailsService implements UserDetailsService  {
	
	@Autowired
	private EmployeeRepository emprepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		System.out.println("load by username");
		UsersFromDb user = emprepo.findByUserNamekim(username);
//		System.out.println(user.getPassword());
//		System.out.println(user.getUsername()+"in userdetails");
        if (user == null) {
            System.out.println("User Not Found");
            throw new UsernameNotFoundException("user not found");
        }
        
        return new UserPrincipal(user);
	}
}

