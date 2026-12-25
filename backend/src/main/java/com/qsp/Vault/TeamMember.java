package com.qsp.Vault;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "team_members")
@CompoundIndex(name = "team_user_unique", def = "{'team': 1, 'user': 1}", unique = true)
@Getter
@Setter
@NoArgsConstructor
public class TeamMember {

    @Id
    private String id;

    @DBRef
    private Team team;

    @DBRef
    private VaultUser user;

    private TeamRole role;

    private LocalDateTime joinedAt;

    private boolean active = true;
}
