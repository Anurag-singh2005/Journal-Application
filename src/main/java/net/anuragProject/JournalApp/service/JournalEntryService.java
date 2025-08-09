package net.anuragProject.JournalApp.service;

import net.anuragProject.JournalApp.entity.JournalEntry;
import net.anuragProject.JournalApp.entity.User;
import net.anuragProject.JournalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {
    @Autowired
    private JournalEntryRepository journalEntryRepository;
    @Autowired
    private UserService userService;

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String username){
        try {
            User user=userService.findByUsername(username);
            JournalEntry saved=journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
            user.setUsername(null);
            userService.saveEntry(user);
        } catch (Exception e) {
            System.out.print(e);
            throw new RuntimeException("An error occured while saving the entry",e);
        }

    }

    public void saveEntry(JournalEntry journalEntry){
       journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id){
        return journalEntryRepository.findById(id);
    }

    public void deleteById(ObjectId id, String username){
        User user=userService.findByUsername(username);
        user.getJournalEntries().removeIf(x -> x.getId().equals(id));//remove the referece
        userService.saveEntry(user);
        journalEntryRepository.deleteById(id);
    }
}
