package net.engineeringdigest.journalApp.service;

import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.JournalRepo;
import net.engineeringdigest.journalApp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();



    public User saveEntry(User user) {
        try {
           return userRepo.save(user);
        } catch (Exception e) {
            log.error("Exception while saving user", e);
            throw e;  // re-throw to let controller know
        }
    }

    public User saveNewUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("user"));
       return userRepo.save(user);
    }
    public User saveAdmin(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("admin","user"));
        return userRepo.save(user);
    }


    public List<User> getAll(){
        return userRepo.findAll();
    }

    public Optional<User> findById(Long id){
        return  userRepo.findById(id);
    }

    public void deleteById(Long id){
        userRepo.deleteById(id);
    }

    public User findByUserName(String userName){
        return  userRepo.findByUserName(userName);
    }
}
