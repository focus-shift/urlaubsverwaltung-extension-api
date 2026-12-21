package de.focus_shift.urlaubsverwaltung.extension.api.department;

import static java.util.Objects.requireNonNull;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

/**
 * Published when a department head has been assigned to a department.
 *
 * @param id unique event identifier
 * @param sourceId identifier of the department in the source system
 * @param createdAt timestamp when the event was created
 * @param tenantId identifier of the tenant
 * @param departmentHeadUsername unique username of the assigned department head (OIDC subject)
 */
public record DepartmentHeadAssignedEventDTO(
    UUID id, Long sourceId, Instant createdAt, String tenantId, String departmentHeadUsername) {
  public DepartmentHeadAssignedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(departmentHeadUsername, "departmentHeadUsername must not be null");
  }

  public static DepartmentHeadAssignedEventDTO create(
      Long sourceId, String tenantId, String departmentHeadUsername) {
    return create(sourceId, tenantId, departmentHeadUsername, Clock.systemUTC());
  }

  public static DepartmentHeadAssignedEventDTO create(
      Long sourceId, String tenantId, String departmentHeadUsername, Clock clock) {
    return new DepartmentHeadAssignedEventDTO(
        UUID.randomUUID(), sourceId, Instant.now(clock), tenantId, departmentHeadUsername);
  }
}
