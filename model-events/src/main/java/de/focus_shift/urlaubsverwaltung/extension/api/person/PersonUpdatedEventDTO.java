package de.focus_shift.urlaubsverwaltung.extension.api.person;

import static java.util.Objects.requireNonNull;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record PersonUpdatedEventDTO(
    UUID id,
    Instant createdAt,
    String tenantId,
    Long personId,
    String username,
    String lastName,
    String firstName,
    String email,
    boolean enabled) {

  public PersonUpdatedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(personId, "personId must not be null");
    requireNonNull(username, "username must not be null");
    requireNonNull(lastName, "lastName must not be null");
    requireNonNull(firstName, "firstName must not be null");
    requireNonNull(email, "email must not be null");
  }

  public static PersonUpdatedEventDTO create(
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

  public static PersonUpdatedEventDTO create(
      String tenantId,
      Long personId,
      String username,
      String lastName,
      String firstName,
      String email,
      boolean enabled,
      Clock clock) {
    return new PersonUpdatedEventDTO(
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

  public static PersonUpdatedEventDTOBuilder builder() {
    return new PersonUpdatedEventDTOBuilder();
  }

  /** Builder for {@link PersonUpdatedEventDTO}. */
  public static final class PersonUpdatedEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;
    private @Nullable Long personId;
    private @Nullable String username;
    private @Nullable String lastName;
    private @Nullable String firstName;
    private @Nullable String email;
    private boolean enabled;

    private PersonUpdatedEventDTOBuilder() {}

    public PersonUpdatedEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public PersonUpdatedEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public PersonUpdatedEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public PersonUpdatedEventDTOBuilder personId(Long personId) {
      this.personId = personId;
      return this;
    }

    public PersonUpdatedEventDTOBuilder username(String username) {
      this.username = username;
      return this;
    }

    public PersonUpdatedEventDTOBuilder lastName(String lastName) {
      this.lastName = lastName;
      return this;
    }

    public PersonUpdatedEventDTOBuilder firstName(String firstName) {
      this.firstName = firstName;
      return this;
    }

    public PersonUpdatedEventDTOBuilder email(String email) {
      this.email = email;
      return this;
    }

    public PersonUpdatedEventDTOBuilder enabled(boolean enabled) {
      this.enabled = enabled;
      return this;
    }

    public PersonUpdatedEventDTO build() {
      return new PersonUpdatedEventDTO(
          id, createdAt, tenantId, personId, username, lastName, firstName, email, enabled);
    }
  }
}
