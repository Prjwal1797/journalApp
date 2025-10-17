package net.engineeringdigest.journalApp.service;

import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.JournalRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@Component
public class JournalEntryService {

    @Autowired
    private JournalRepo journalRepo;

    @Autowired
    private UserService userService;

    @Transactional
    public JournalEntry saveEntry(JournalEntry journalEntry, String userName) {
        User user = userService.findByUserName(userName);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        try {
            journalEntry.setUser(user);             // <---- Set the user here
            journalEntry.setDate(LocalDateTime.now());



            JournalEntry savedEntry = journalRepo.save(journalEntry);

            // Optional: add savedEntry to user's entries list for bidirectional sync
            user.getJournalEntries().add(savedEntry);
            userService.saveEntry(user);

            log.info("Saving journal entry: {}", journalEntry);
            log.info("Saved journal entry with ID: {}", savedEntry.getId());

            return savedEntry;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void saveEntry(JournalEntry journalEntry) {


         journalRepo.save(journalEntry);
    }


    public Optional<JournalEntry> findById(Long id){
        return  journalRepo.findById(id);
    }

    public void deleteById(Long id, String userName){
        User user = userService.findByUserName(userName);
        user.getJournalEntries().removeIf(x -> x.getId().equals(id));
        userService.saveEntry(user);
        journalRepo.deleteById(id);
    }
}
