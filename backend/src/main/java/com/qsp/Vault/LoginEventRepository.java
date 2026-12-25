package com.qsp.Vault;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginEventRepository
        extends MongoRepository<LoginSecurityEvent, String> {

    List<LoginSecurityEvent>
    findByUserOrderByOccurredAtDesc(
            VaultUser user
    );
}
