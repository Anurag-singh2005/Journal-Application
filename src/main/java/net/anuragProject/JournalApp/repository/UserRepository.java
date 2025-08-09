package net.anuragProject.JournalApp.repository;

import net.anuragProject.JournalApp.entity.JournalEntry;
import net.anuragProject.JournalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {

    User findByUsername(String username);
}
