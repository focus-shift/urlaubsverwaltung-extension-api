package de.focus_shift.urlaubsverwaltung.extension.api.person;

import lombok.Builder;
import lombok.NonNull;

import java.util.Set;

/**
 * A person of the Urlaubsverwaltung.
 *
 * @param id identifier of the person, {@code null} if not yet persisted
 * @param username unique username of the person (OIDC subject)
 * @param lastName last name of the person
 * @param firstName first name of the person
 * @param email email address of the person
 * @param enabled whether the person is active
 * @param permissions role names of the Urlaubsverwaltung (e.g. "USER", "OFFICE"). Unknown role
 *     names are rejected by the Urlaubsverwaltung.
 * @param notifications mail notification names of the Urlaubsverwaltung (e.g.
 *     "NOTIFICATION_EMAIL_APPLICATION_APPLIED"). Unknown names are rejected by the
 *     Urlaubsverwaltung.
 */
public record PersonDTO(
        Long id,
        @NonNull String username,
        @NonNull String lastName,
        @NonNull String firstName,
        @NonNull String email,
        Boolean enabled,
        @NonNull Set<String> permissions,
        @NonNull Set<String> notifications
) {

    @Builder
    public PersonDTO(
            Long id,
            @NonNull String username,
            @NonNull String lastName,
            @NonNull String firstName,
            @NonNull String email,
            Boolean enabled,
            @NonNull Set<String> permissions,
            @NonNull Set<String> notifications
    ) {
        this.id = id;
        this.username = username;
        this.lastName = lastName;
        this.firstName = firstName;
        this.email = email;
        this.enabled = enabled != null ? enabled : Boolean.TRUE;
        this.permissions = permissions;
        this.notifications = notifications;
    }

    @Builder
    public PersonDTO(
            Long id,
            @NonNull String username,
            @NonNull String lastName,
            @NonNull String firstName,
            @NonNull String email,
            @NonNull Set<String> permissions,
            @NonNull Set<String> notifications
    ) {
        this(id, username, lastName, firstName, email, true, permissions, notifications);
    }

    public PersonDTO disable() {
        return new PersonDTO(
                id,
                username,
                lastName,
                firstName,
                email,
                false,
                Set.of(),
                notifications
        );
    }

    public PersonDTO enable() {
        return new PersonDTO(
                id,
                username,
                lastName,
                firstName,
                email,
                true,
                Set.of("USER"),
                notifications
        );
    }
}
