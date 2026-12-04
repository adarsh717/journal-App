package com.adarsh.journal.repository;

import com.adarsh.journal.Entity.JournalEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepository extends MongoRepository<JournalEntry,Object> {
    }