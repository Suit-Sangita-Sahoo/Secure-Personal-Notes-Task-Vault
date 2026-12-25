package com.qsp.Vault;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CredentialRepository
        extends MongoRepository<Credential, String> {

    List<Credential> findByOwner(VaultUser owner);
}
