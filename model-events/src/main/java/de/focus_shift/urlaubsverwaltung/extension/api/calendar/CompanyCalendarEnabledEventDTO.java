package de.focus_shift.urlaubsverwaltung.extension.api.calendar;

import static java.util.Objects.requireNonNull;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

/**
 * Published when the company calendar has been enabled.
 *
 * @param id unique event identifier
 * @param createdAt timestamp when the event was created
 * @param tenantId identifier of the tenant
 */
public record CompanyCalendarEnabledEventDTO(UUID id, Instant createdAt, String tenantId) {
  public CompanyCalendarEnabledEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
  }

  public static CompanyCalendarEnabledEventDTO create(String tenantId) {
    return create(tenantId, Clock.systemUTC());
  }

  public static CompanyCalendarEnabledEventDTO create(String tenantId, Clock clock) {
    return new CompanyCalendarEnabledEventDTO(UUID.randomUUID(), Instant.now(clock), tenantId);
  }
}
