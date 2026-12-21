package de.focus_shift.urlaubsverwaltung.extension.api.person;

import static java.util.Objects.requireNonNull;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record PersonDisabledEventDTO(
    UUID id,
    Instant createdAt,
    String tenantId,
    Long personId,
    String username,
    String lastName,
    String firstName,
    String email) {

  public PersonDisabledEventDTO {
    requireNonNull(id, "id must not be null");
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
        email);
  }

  public static PersonDisabledEventDTOBuilder builder() {
    return new PersonDisabledEventDTOBuilder();
  }

  /** Builder for {@link PersonDisabledEventDTO}. */
  public static final class PersonDisabledEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;
    private @Nullable Long personId;
    private @Nullable String username;
    private @Nullable String lastName;
    private @Nullable String firstName;
    private @Nullable String email;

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

    public PersonDisabledEventDTO build() {
      return new PersonDisabledEventDTO(
          id, createdAt, tenantId, personId, username, lastName, firstName, email);
    }
  }
}
