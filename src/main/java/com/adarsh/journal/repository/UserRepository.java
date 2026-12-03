package com.adarsh.journal.repository;

import com.adarsh.journal.Entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUserName (String userName);
    void deleteByUserName (String UserName);
}
