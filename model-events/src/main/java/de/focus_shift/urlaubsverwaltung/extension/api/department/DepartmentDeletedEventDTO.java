package de.focus_shift.urlaubsverwaltung.extension.api.department;

import static java.util.Objects.requireNonNull;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

/**
 * Published when a department has been deleted.
 *
 * @param id unique event identifier
 * @param sourceId identifier of the department in the source system
 * @param createdAt timestamp when the event was created
 * @param tenantId identifier of the tenant
 */
public record DepartmentDeletedEventDTO(
    UUID id, Long sourceId, Instant createdAt, String tenantId) {
  public DepartmentDeletedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
  }

  public static DepartmentDeletedEventDTO create(Long sourceId, String tenantId) {
    return create(sourceId, tenantId, Clock.systemUTC());
  }

  public static DepartmentDeletedEventDTO create(Long sourceId, String tenantId, Clock clock) {
    return new DepartmentDeletedEventDTO(UUID.randomUUID(), sourceId, Instant.now(clock), tenantId);
  }
}
