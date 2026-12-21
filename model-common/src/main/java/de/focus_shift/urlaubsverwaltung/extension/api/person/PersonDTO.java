package de.focus_shift.urlaubsverwaltung.extension.api.person;

import static java.util.Objects.requireNonNull;

import java.util.Set;
import org.jspecify.annotations.Nullable;

/**
 * A person of the Urlaubsverwaltung.
 *
 * @param id identifier of the person, {@code null} if not yet persisted
 * @param username unique username of the person (OIDC subject)
 * @param lastName last name of the person
 * @param firstName first name of the person
 * @param email email address of the person
 * @param enabled whether the person is active, {@code true} by default when using the builder
 * @param permissions role names of the Urlaubsverwaltung (e.g. "USER", "OFFICE"). Unknown role
 *     names are rejected by the Urlaubsverwaltung.
 * @param notifications mail notification names of the Urlaubsverwaltung (e.g.
 *     "NOTIFICATION_EMAIL_APPLICATION_APPLIED"). Unknown names are rejected by the
 *     Urlaubsverwaltung.
 */
public record PersonDTO(
    @Nullable Long id,
    String username,
    String lastName,
    String firstName,
    String email,
    boolean enabled,
    Set<String> permissions,
    Set<String> notifications) {

  public PersonDTO {
    requireNonNull(username, "username must not be null");
    requireNonNull(lastName, "lastName must not be null");
    requireNonNull(firstName, "firstName must not be null");
    requireNonNull(email, "email must not be null");
    requireNonNull(permissions, "permissions must not be null");
    requireNonNull(notifications, "notifications must not be null");
  }

  public PersonDTO disable() {
    return new PersonDTO(id, username, lastName, firstName, email, false, Set.of(), notifications);
  }

  public PersonDTO enable() {
    return new PersonDTO(
        id, username, lastName, firstName, email, true, Set.of("USER"), notifications);
  }

  public static PersonDTOBuilder builder() {
    return new PersonDTOBuilder();
  }

  /** Builder for {@link PersonDTO}. */
  public static final class PersonDTOBuilder {

    private @Nullable Long id;
    private @Nullable String username;
    private @Nullable String lastName;
    private @Nullable String firstName;
    private @Nullable String email;
    private boolean enabled = true;
    private @Nullable Set<String> permissions;
    private @Nullable Set<String> notifications;

    private PersonDTOBuilder() {}

    public PersonDTOBuilder id(@Nullable Long id) {
      this.id = id;
      return this;
    }

    public PersonDTOBuilder username(String username) {
      this.username = username;
      return this;
    }

    public PersonDTOBuilder lastName(String lastName) {
      this.lastName = lastName;
      return this;
    }

    public PersonDTOBuilder firstName(String firstName) {
      this.firstName = firstName;
      return this;
    }

    public PersonDTOBuilder email(String email) {
      this.email = email;
      return this;
    }

    public PersonDTOBuilder enabled(boolean enabled) {
      this.enabled = enabled;
      return this;
    }

    public PersonDTOBuilder permissions(Set<String> permissions) {
      this.permissions = permissions;
      return this;
    }

    public PersonDTOBuilder notifications(Set<String> notifications) {
      this.notifications = notifications;
      return this;
    }

    public PersonDTO build() {
      return new PersonDTO(
          id, username, lastName, firstName, email, enabled, permissions, notifications);
    }
  }
}
