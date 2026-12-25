package com.qsp.Vault;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "credentials")
@Getter
@Setter
@NoArgsConstructor
public class Credential {

    @Id
    private String id;

    private String title;

    private String username;

    private String encryptedPassword;

    private String website;

    private String encryptedNotes;

    @DBRef
    private VaultUser owner;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
