package com.qsp.Vault;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamRepository extends MongoRepository<Team, String> {

    Optional<Team> findByName(String name);

    List<Team> findByOwner(VaultUser owner);
}
