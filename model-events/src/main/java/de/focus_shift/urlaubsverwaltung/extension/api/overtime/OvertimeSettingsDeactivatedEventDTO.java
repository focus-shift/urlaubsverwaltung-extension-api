package de.focus_shift.urlaubsverwaltung.extension.api.overtime;

import static java.util.Objects.requireNonNull;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

/**
 * Published when the overtime feature has been deactivated in the settings.
 *
 * @param id unique event identifier
 * @param createdAt timestamp when the event was created
 * @param tenantId identifier of the tenant
 */
public record OvertimeSettingsDeactivatedEventDTO(UUID id, Instant createdAt, String tenantId) {
  public OvertimeSettingsDeactivatedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
  }

  public static OvertimeSettingsDeactivatedEventDTO create(String tenantId) {
    return create(tenantId, Clock.systemUTC());
  }

  public static OvertimeSettingsDeactivatedEventDTO create(String tenantId, Clock clock) {
    return new OvertimeSettingsDeactivatedEventDTO(UUID.randomUUID(), Instant.now(clock), tenantId);
  }
}
