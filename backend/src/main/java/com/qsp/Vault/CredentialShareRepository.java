package com.qsp.Vault;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CredentialShareRepository
        extends MongoRepository<CredentialShare, String> {

    Optional<CredentialShare>
    findByCredentialAndSharedUserAndActiveTrue(
            Credential credential,
            VaultUser sharedUser
    );

    List<CredentialShare> findByCredentialAndActiveTrue(
            Credential credential
    );

    List<CredentialShare> findBySharedUserAndActiveTrue(
            VaultUser sharedUser
    );
}
