package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@Configuration
public class UserServiceImpl implements UserDetailsService {

   @Autowired
   private UserRepo userRepo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByUserName(username);
        if (user != null) {
            // Convert List<String> roles to String[] without prefix
            String[] rolesArray = user.getRoles().toArray(new String[0]);

            return org.springframework.security.core.userdetails.User
                    .builder()
                    .username(user.getUserName())
                    .password(user.getPassword())
                    .roles(rolesArray)  // <-- this will add ROLE_ prefix automatically
                    .build();
        }
        throw new UsernameNotFoundException("User not found with User Name: " + username);
    }


}
