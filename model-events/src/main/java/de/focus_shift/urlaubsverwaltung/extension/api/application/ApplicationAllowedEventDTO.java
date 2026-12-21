package de.focus_shift.urlaubsverwaltung.extension.api.application;

import static java.util.Objects.requireNonNull;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record ApplicationAllowedEventDTO(
    UUID id,
    Long sourceId,
    Instant createdAt,
    String tenantId,
    ApplicationPersonDTO person,
    @Nullable ApplicationPersonDTO appliedBy,
    @Nullable ApplicationPersonDTO allowedBy,
    boolean twoStageApproval,
    ApplicationPeriodDTO period,
    VacationTypeDTO vacationType,
    @Nullable String reason,
    String status,
    boolean teamInformed,
    @Nullable Duration hours) {

  public ApplicationAllowedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(person, "person must not be null");
    requireNonNull(period, "period must not be null");
    requireNonNull(vacationType, "vacationType must not be null");
    requireNonNull(status, "status must not be null");
  }

  public static ApplicationAllowedEventDTOBuilder builder() {
    return new ApplicationAllowedEventDTOBuilder();
  }

  /** Builder for {@link ApplicationAllowedEventDTO}. */
  public static final class ApplicationAllowedEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable Long sourceId;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;
    private @Nullable ApplicationPersonDTO person;
    private @Nullable ApplicationPersonDTO appliedBy;
    private @Nullable ApplicationPersonDTO allowedBy;
    private boolean twoStageApproval;
    private @Nullable ApplicationPeriodDTO period;
    private @Nullable VacationTypeDTO vacationType;
    private @Nullable String reason;
    private @Nullable String status;
    private boolean teamInformed;
    private @Nullable Duration hours;

    private ApplicationAllowedEventDTOBuilder() {}

    public ApplicationAllowedEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder sourceId(Long sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder person(ApplicationPersonDTO person) {
      this.person = person;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder appliedBy(@Nullable ApplicationPersonDTO appliedBy) {
      this.appliedBy = appliedBy;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder allowedBy(@Nullable ApplicationPersonDTO allowedBy) {
      this.allowedBy = allowedBy;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder twoStageApproval(boolean twoStageApproval) {
      this.twoStageApproval = twoStageApproval;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder period(ApplicationPeriodDTO period) {
      this.period = period;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder vacationType(VacationTypeDTO vacationType) {
      this.vacationType = vacationType;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder reason(@Nullable String reason) {
      this.reason = reason;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder status(String status) {
      this.status = status;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder teamInformed(boolean teamInformed) {
      this.teamInformed = teamInformed;
      return this;
    }

    public ApplicationAllowedEventDTOBuilder hours(@Nullable Duration hours) {
      this.hours = hours;
      return this;
    }

    public ApplicationAllowedEventDTO build() {
      return new ApplicationAllowedEventDTO(
          id,
          sourceId,
          createdAt,
          tenantId,
          person,
          appliedBy,
          allowedBy,
          twoStageApproval,
          period,
          vacationType,
          reason,
          status,
          teamInformed,
          hours);
    }
  }
}
