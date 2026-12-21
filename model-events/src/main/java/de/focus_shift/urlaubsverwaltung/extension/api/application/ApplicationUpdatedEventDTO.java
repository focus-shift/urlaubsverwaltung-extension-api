package de.focus_shift.urlaubsverwaltung.extension.api.application;

import static java.util.Objects.requireNonNull;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record ApplicationUpdatedEventDTO(
    UUID id,
    Long sourceId,
    Instant createdAt,
    String tenantId,
    ApplicationPersonDTO person,
    @Nullable ApplicationPersonDTO appliedBy,
    @Nullable ApplicationPersonDTO updatedBy,
    boolean twoStageApproval,
    ApplicationPeriodDTO period,
    VacationTypeDTO vacationType,
    @Nullable String reason,
    String status,
    boolean teamInformed,
    @Nullable Duration hours) {

  public ApplicationUpdatedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(person, "person must not be null");
    requireNonNull(period, "period must not be null");
    requireNonNull(vacationType, "vacationType must not be null");
    requireNonNull(status, "status must not be null");
  }

  public static ApplicationUpdatedEventDTOBuilder builder() {
    return new ApplicationUpdatedEventDTOBuilder();
  }

  /** Builder for {@link ApplicationUpdatedEventDTO}. */
  public static final class ApplicationUpdatedEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable Long sourceId;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;
    private @Nullable ApplicationPersonDTO person;
    private @Nullable ApplicationPersonDTO appliedBy;
    private @Nullable ApplicationPersonDTO updatedBy;
    private boolean twoStageApproval;
    private @Nullable ApplicationPeriodDTO period;
    private @Nullable VacationTypeDTO vacationType;
    private @Nullable String reason;
    private @Nullable String status;
    private boolean teamInformed;
    private @Nullable Duration hours;

    private ApplicationUpdatedEventDTOBuilder() {}

    public ApplicationUpdatedEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder sourceId(Long sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder person(ApplicationPersonDTO person) {
      this.person = person;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder appliedBy(@Nullable ApplicationPersonDTO appliedBy) {
      this.appliedBy = appliedBy;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder updatedBy(@Nullable ApplicationPersonDTO updatedBy) {
      this.updatedBy = updatedBy;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder twoStageApproval(boolean twoStageApproval) {
      this.twoStageApproval = twoStageApproval;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder period(ApplicationPeriodDTO period) {
      this.period = period;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder vacationType(VacationTypeDTO vacationType) {
      this.vacationType = vacationType;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder reason(@Nullable String reason) {
      this.reason = reason;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder status(String status) {
      this.status = status;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder teamInformed(boolean teamInformed) {
      this.teamInformed = teamInformed;
      return this;
    }

    public ApplicationUpdatedEventDTOBuilder hours(@Nullable Duration hours) {
      this.hours = hours;
      return this;
    }

    public ApplicationUpdatedEventDTO build() {
      return new ApplicationUpdatedEventDTO(
          id,
          sourceId,
          createdAt,
          tenantId,
          person,
          appliedBy,
          updatedBy,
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
