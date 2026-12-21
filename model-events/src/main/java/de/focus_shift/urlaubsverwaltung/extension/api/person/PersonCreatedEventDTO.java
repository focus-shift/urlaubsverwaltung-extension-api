package de.focus_shift.urlaubsverwaltung.extension.api.person;

import static java.util.Objects.requireNonNull;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record PersonCreatedEventDTO(
    UUID id,
    Instant createdAt,
    String tenantId,
    Long personId,
    String username,
    String lastName,
    String firstName,
    String email,
    boolean enabled) {

  public PersonCreatedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(personId, "personId must not be null");
    requireNonNull(username, "username must not be null");
    requireNonNull(lastName, "lastName must not be null");
    requireNonNull(firstName, "firstName must not be null");
    requireNonNull(email, "email must not be null");
  }

  public static PersonCreatedEventDTO create(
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

  public static PersonCreatedEventDTO create(
      String tenantId,
      Long personId,
      String username,
      String lastName,
      String firstName,
      String email,
      boolean enabled,
      Clock clock) {
    return new PersonCreatedEventDTO(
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

  public static PersonCreatedEventDTOBuilder builder() {
    return new PersonCreatedEventDTOBuilder();
  }

  /** Builder for {@link PersonCreatedEventDTO}. */
  public static final class PersonCreatedEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;
    private @Nullable Long personId;
    private @Nullable String username;
    private @Nullable String lastName;
    private @Nullable String firstName;
    private @Nullable String email;
    private boolean enabled;

    private PersonCreatedEventDTOBuilder() {}

    public PersonCreatedEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public PersonCreatedEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public PersonCreatedEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public PersonCreatedEventDTOBuilder personId(Long personId) {
      this.personId = personId;
      return this;
    }

    public PersonCreatedEventDTOBuilder username(String username) {
      this.username = username;
      return this;
    }

    public PersonCreatedEventDTOBuilder lastName(String lastName) {
      this.lastName = lastName;
      return this;
    }

    public PersonCreatedEventDTOBuilder firstName(String firstName) {
      this.firstName = firstName;
      return this;
    }

    public PersonCreatedEventDTOBuilder email(String email) {
      this.email = email;
      return this;
    }

    public PersonCreatedEventDTOBuilder enabled(boolean enabled) {
      this.enabled = enabled;
      return this;
    }

    public PersonCreatedEventDTO build() {
      return new PersonCreatedEventDTO(
          id, createdAt, tenantId, personId, username, lastName, firstName, email, enabled);
    }
  }
}
