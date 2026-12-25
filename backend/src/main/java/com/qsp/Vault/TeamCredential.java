package com.qsp.Vault;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "team_credentials")
@CompoundIndex(name = "team_credential_unique", def = "{'team': 1, 'credential': 1}", unique = true)
@Getter
@Setter
@NoArgsConstructor
public class TeamCredential {

    @Id
    private String id;

    @DBRef
    private Team team;

    @DBRef
    private Credential credential;

    private SharePermission permission;

    private LocalDateTime addedAt;

    private boolean active = true;
}
