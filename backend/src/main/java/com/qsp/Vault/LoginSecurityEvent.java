package com.qsp.Vault;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "login_security_events")
@Getter
@Setter
@NoArgsConstructor
public class LoginSecurityEvent {

    @Id
    private String id;

    /*
     * User who performed the login attempt.
     *
     * This can be null when somebody tries to log in
     * with a username that does not exist.
     */
    @DBRef
    private VaultUser user;

    /*
     * Username entered during login.
     *
     * This allows us to record failed attempts even
     * when the username does not exist.
     */
    private String attemptedUsername;

    /*
     * SUCCESS or FAILURE
     */
    private LoginSecurityEventStatus status;

    /*
     * Time of login attempt.
     */
    private LocalDateTime occurredAt;

    /*
     * IP address of the request.
     */
    private String ipAddress;

    /*
     * Browser/device information.
     */
    private String userAgent;
}
