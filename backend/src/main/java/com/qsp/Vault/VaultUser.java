package com.qsp.Vault;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "users")
@Getter
@Setter
@NoArgsConstructor
public class VaultUser {

    @Id
    private String id;

    private String username;

    private String email;

    private String password;
}
