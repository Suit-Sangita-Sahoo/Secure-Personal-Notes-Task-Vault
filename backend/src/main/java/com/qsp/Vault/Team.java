package com.qsp.Vault;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "teams")
@Getter
@Setter
@NoArgsConstructor
public class Team {

    @Id
    private String id;

    private String name;

    @DBRef
    private VaultUser owner;

    private LocalDateTime createdAt;

    private boolean active = true;

    @Transient
    private List<TeamMember> members = new ArrayList<>();

    @Transient
    private List<TeamCredential> credentials = new ArrayList<>();
}
