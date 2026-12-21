package de.focus_shift.urlaubsverwaltung.extension.api.person;

import static java.util.Objects.requireNonNull;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

public record PersonDisabledEventDTO(
    UUID id,
    Instant createdAt,
    String tenantId,
    Long personId,
    String username,
    String lastName,
    String firstName,
    String email,
    boolean enabled) {

  public PersonDisabledEventDTO {
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(personId, "personId must not be null");
    requireNonNull(username, "username must not be null");
    requireNonNull(lastName, "lastName must not be null");
    requireNonNull(firstName, "firstName must not be null");
    requireNonNull(email, "email must not be null");
  }

  public static PersonDisabledEventDTO create(
      String tenantId,
      Long personId,
      String username,
      String lastName,
      String firstName,
      String email) {
    return create(tenantId, personId, username, lastName, firstName, email, Clock.systemUTC());
  }

  public static PersonDisabledEventDTO create(
      String tenantId,
      Long personId,
      String username,
      String lastName,
      String firstName,
      String email,
      Clock clock) {
    return new PersonDisabledEventDTO(
        UUID.randomUUID(),
        Instant.now(clock),
        tenantId,
        personId,
        username,
        lastName,
        firstName,
        email,
        false);
  }

  public static PersonDisabledEventDTOBuilder builder() {
    return new PersonDisabledEventDTOBuilder();
  }

  /** Builder for {@link PersonDisabledEventDTO}. */
  public static final class PersonDisabledEventDTOBuilder {

    private UUID id;
    private Instant createdAt;
    private String tenantId;
    private Long personId;
    private String username;
    private String lastName;
    private String firstName;
    private String email;
    private boolean enabled;

    private PersonDisabledEventDTOBuilder() {}

    public PersonDisabledEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public PersonDisabledEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public PersonDisabledEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public PersonDisabledEventDTOBuilder personId(Long personId) {
      this.personId = personId;
      return this;
    }

    public PersonDisabledEventDTOBuilder username(String username) {
      this.username = username;
      return this;
    }

    public PersonDisabledEventDTOBuilder lastName(String lastName) {
      this.lastName = lastName;
      return this;
    }

    public PersonDisabledEventDTOBuilder firstName(String firstName) {
      this.firstName = firstName;
      return this;
    }

    public PersonDisabledEventDTOBuilder email(String email) {
      this.email = email;
      return this;
    }

    public PersonDisabledEventDTOBuilder enabled(boolean enabled) {
      this.enabled = enabled;
      return this;
    }

    public PersonDisabledEventDTO build() {
      return new PersonDisabledEventDTO(
          id, createdAt, tenantId, personId, username, lastName, firstName, email, enabled);
    }
  }
}
