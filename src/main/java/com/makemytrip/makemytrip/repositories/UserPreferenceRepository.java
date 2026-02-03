package com.makemytrip.makemytrip.repositories;

import com.makemytrip.makemytrip.models.UserPreference;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserPreferenceRepository
        extends MongoRepository<UserPreference, String> {

    Optional<UserPreference> findByUserId(String userId);
}
