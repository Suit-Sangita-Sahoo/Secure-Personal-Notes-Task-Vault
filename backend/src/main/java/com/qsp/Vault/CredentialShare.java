package com.qsp.Vault;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "credential_shares")
@Getter
@Setter
@NoArgsConstructor
public class CredentialShare {

    @Id
    private String id;

    @DBRef
    private Credential credential;

    @DBRef
    private VaultUser owner;

    @DBRef
    private VaultUser sharedUser;

    private SharePermission permission;

    private LocalDateTime expiresAt;

    private LocalDateTime createdAt;

    private boolean active;
}
