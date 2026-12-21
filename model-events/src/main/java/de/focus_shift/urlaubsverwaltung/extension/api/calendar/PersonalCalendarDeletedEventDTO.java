package de.focus_shift.urlaubsverwaltung.extension.api.calendar;

import static java.util.Objects.requireNonNull;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

/**
 * Published when a personal calendar has been deleted for a person.
 *
 * @param id unique event identifier
 * @param createdAt timestamp when the event was created
 * @param tenantId identifier of the tenant
 * @param username unique username of the person (OIDC subject)
 */
public record PersonalCalendarDeletedEventDTO(
    UUID id, Instant createdAt, String tenantId, String username) {
  public PersonalCalendarDeletedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(username, "username must not be null");
  }

  public static PersonalCalendarDeletedEventDTO create(String tenantId, String username) {
    return create(tenantId, username, Clock.systemUTC());
  }

  public static PersonalCalendarDeletedEventDTO create(
      String tenantId, String username, Clock clock) {
    return new PersonalCalendarDeletedEventDTO(
        UUID.randomUUID(), Instant.now(clock), tenantId, username);
  }
}
