package com.example.url_shortner.service;

import com.example.url_shortner.entity.DatabaseSequence;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class SequenceService {

    @Autowired
    private MongoTemplate mongoTemplate;

    public long getNextSequence(String key) {

        Query query = new Query(Criteria.where("_id").is(key)); // ✅ FIXED

        Update update = new Update().inc("value", 1);

        FindAndModifyOptions options = new FindAndModifyOptions()
                .returnNew(true)
                .upsert(true);

        DatabaseSequence seq = mongoTemplate.findAndModify(
                query,
                update,
                options,
                DatabaseSequence.class
        );

        return (seq != null) ? seq.getValue() : 1; // ✅ SAFE RETURN
    }
}