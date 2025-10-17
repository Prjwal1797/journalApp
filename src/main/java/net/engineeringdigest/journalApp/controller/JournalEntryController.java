package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.JournalEntryService;
import net.engineeringdigest.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
   private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;



    @PostMapping("/{userName}")
    public ResponseEntity<JournalEntry> addEntry(@RequestBody JournalEntry newEntry,
                                                 @PathVariable String userName) {
        try {
            JournalEntry savedEntry = journalEntryService.saveEntry(newEntry, userName);

            if (savedEntry.getId() == null) {
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            }

            return new ResponseEntity<>(savedEntry, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/{userName}")
    public ResponseEntity<?> getAllEntriesByUser(@PathVariable String userName){
        User user = userService.findByUserName(userName);
        List<JournalEntry> allEntries = user.getJournalEntries();
        if(allEntries != null && !allEntries.isEmpty()){
            return new ResponseEntity<>(allEntries, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> getById(@PathVariable Long myId){
        Optional<JournalEntry> journalEntry = journalEntryService.findById(myId);
        if(journalEntry.isPresent()){
            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(journalEntry.get(), HttpStatus.NOT_FOUND);
    }

    @PutMapping("/id/{userName}/{myId}")
    public ResponseEntity<?> updateByJournalId(@PathVariable Long myId ,
                                               @RequestBody JournalEntry newEntries,
                                                @PathVariable String userName){
        JournalEntry old = journalEntryService.findById(myId).orElse(null);
        if(old != null){
            if (newEntries.getContent() != null && !newEntries.getContent().isEmpty()) {
                old.setContent(newEntries.getContent());
            }
            if (newEntries.getTitle() != null && !newEntries.getTitle().isEmpty()) {
                old.setTitle(newEntries.getTitle());

            }
            return new ResponseEntity<>(old , HttpStatus.OK);
        }
        journalEntryService.saveEntry(old);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/id/{userName}/{myId}")
    public ResponseEntity<?> deleteEntriesById(@PathVariable Long myId, @PathVariable String userName){
        journalEntryService.deleteById(myId, userName);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }



}
