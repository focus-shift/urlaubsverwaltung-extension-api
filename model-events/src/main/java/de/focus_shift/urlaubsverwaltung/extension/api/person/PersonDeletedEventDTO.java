package de.focus_shift.urlaubsverwaltung.extension.api.person;

import static java.util.Objects.requireNonNull;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record PersonDeletedEventDTO(
    UUID id,
    Instant createdAt,
    String tenantId,
    Long personId,
    String username,
    String lastName,
    String firstName,
    String email,
    boolean enabled) {

  public PersonDeletedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(personId, "personId must not be null");
    requireNonNull(username, "username must not be null");
    requireNonNull(lastName, "lastName must not be null");
    requireNonNull(firstName, "firstName must not be null");
    requireNonNull(email, "email must not be null");
  }

  public static PersonDeletedEventDTO create(
      String tenantId,
      Long personId,
      String username,
      String lastName,
      String firstName,
      String email,
      boolean enabled) {
    return create(
        tenantId, personId, username, lastName, firstName, email, enabled, Clock.systemUTC());
  }

  public static PersonDeletedEventDTO create(
      String tenantId,
      Long personId,
      String username,
      String lastName,
      String firstName,
      String email,
      boolean enabled,
      Clock clock) {
    return new PersonDeletedEventDTO(
        UUID.randomUUID(),
        Instant.now(clock),
        tenantId,
        personId,
        username,
        lastName,
        firstName,
        email,
        enabled);
  }

  public static PersonDeletedEventDTOBuilder builder() {
    return new PersonDeletedEventDTOBuilder();
  }

  /** Builder for {@link PersonDeletedEventDTO}. */
  public static final class PersonDeletedEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;
    private @Nullable Long personId;
    private @Nullable String username;
    private @Nullable String lastName;
    private @Nullable String firstName;
    private @Nullable String email;
    private boolean enabled;

    private PersonDeletedEventDTOBuilder() {}

    public PersonDeletedEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public PersonDeletedEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public PersonDeletedEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public PersonDeletedEventDTOBuilder personId(Long personId) {
      this.personId = personId;
      return this;
    }

    public PersonDeletedEventDTOBuilder username(String username) {
      this.username = username;
      return this;
    }

    public PersonDeletedEventDTOBuilder lastName(String lastName) {
      this.lastName = lastName;
      return this;
    }

    public PersonDeletedEventDTOBuilder firstName(String firstName) {
      this.firstName = firstName;
      return this;
    }

    public PersonDeletedEventDTOBuilder email(String email) {
      this.email = email;
      return this;
    }

    public PersonDeletedEventDTOBuilder enabled(boolean enabled) {
      this.enabled = enabled;
      return this;
    }

    public PersonDeletedEventDTO build() {
      return new PersonDeletedEventDTO(
          id, createdAt, tenantId, personId, username, lastName, firstName, email, enabled);
    }
  }
}
