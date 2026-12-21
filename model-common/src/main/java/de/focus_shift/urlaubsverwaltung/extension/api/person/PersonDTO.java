package de.focus_shift.urlaubsverwaltung.extension.api.person;

import static java.util.Objects.requireNonNull;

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
    String username,
    String lastName,
    String firstName,
    String email,
    Boolean enabled,
    Set<String> permissions,
    Set<String> notifications) {

  public PersonDTO(
      Long id,
      String username,
      String lastName,
      String firstName,
      String email,
      Boolean enabled,
      Set<String> permissions,
      Set<String> notifications) {
    this.id = id;
    this.username = requireNonNull(username, "username must not be null");
    this.lastName = requireNonNull(lastName, "lastName must not be null");
    this.firstName = requireNonNull(firstName, "firstName must not be null");
    this.email = requireNonNull(email, "email must not be null");
    this.enabled = enabled != null ? enabled : Boolean.TRUE;
    this.permissions = requireNonNull(permissions, "permissions must not be null");
    this.notifications = requireNonNull(notifications, "notifications must not be null");
  }

  public PersonDTO(
      Long id,
      String username,
      String lastName,
      String firstName,
      String email,
      Set<String> permissions,
      Set<String> notifications) {
    this(id, username, lastName, firstName, email, true, permissions, notifications);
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

    private Long id;
    private String username;
    private String lastName;
    private String firstName;
    private String email;
    private Boolean enabled;
    private Set<String> permissions;
    private Set<String> notifications;

    private PersonDTOBuilder() {}

    public PersonDTOBuilder id(Long id) {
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

    public PersonDTOBuilder enabled(Boolean enabled) {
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
