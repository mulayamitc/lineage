package com.cts.linosapps.lineage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	
     @Autowired
	  private UserRepository userRepository;
      private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
	
	public void register(User user) {
		user.setPassword(encoder.encode(user.getPassword()));
		userRepository.save(user);
		
	}
   public boolean login(String userName, String password) {
	   User user=userRepository.findByUsername(userName);
	   if(user!=null && encoder.matches(password,user.getPassword())) {
		   return true;
	   }
	return false;
	   
   }
}
