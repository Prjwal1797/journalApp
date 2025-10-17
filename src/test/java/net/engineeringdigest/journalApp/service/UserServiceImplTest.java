package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.UserRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

import static org.mockito.Mockito.*;



@SpringBootTest
public class UserServiceImplTest {

   // @Autowired
    @InjectMocks
    private UserServiceImpl userServiceImpl;

    //@MockBean
   @Mock
    private UserRepo userRepo;

   @BeforeEach
   void setUp(){
       MockitoAnnotations.initMocks(this);
   }

    @Test
    void loadUserByUsernameTest(){
        when(userRepo.findByUserName(ArgumentMatchers.anyString())).thenReturn(User.builder().userName("milli").roles(new ArrayList<>()).password("ddddd").build());
     UserDetails user=  userServiceImpl.loadUserByUsername("ram");
        Assertions.assertNotNull(user);
    }

}
