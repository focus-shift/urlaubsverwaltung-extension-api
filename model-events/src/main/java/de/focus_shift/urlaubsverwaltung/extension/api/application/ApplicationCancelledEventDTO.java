package de.focus_shift.urlaubsverwaltung.extension.api.application;

import static java.util.Objects.requireNonNull;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record ApplicationCancelledEventDTO(
    UUID id,
    Long sourceId,
    Instant createdAt,
    String tenantId,
    ApplicationPersonDTO person,
    @Nullable ApplicationPersonDTO appliedBy,
    @Nullable ApplicationPersonDTO cancelledBy,
    boolean twoStageApproval,
    ApplicationPeriodDTO period,
    VacationTypeDTO vacationType,
    @Nullable String reason,
    String status,
    boolean teamInformed,
    @Nullable Duration hours) {

  public ApplicationCancelledEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(person, "person must not be null");
    requireNonNull(period, "period must not be null");
    requireNonNull(vacationType, "vacationType must not be null");
    requireNonNull(status, "status must not be null");
  }

  public static ApplicationCancelledEventDTOBuilder builder() {
    return new ApplicationCancelledEventDTOBuilder();
  }

  /** Builder for {@link ApplicationCancelledEventDTO}. */
  public static final class ApplicationCancelledEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable Long sourceId;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;
    private @Nullable ApplicationPersonDTO person;
    private @Nullable ApplicationPersonDTO appliedBy;
    private @Nullable ApplicationPersonDTO cancelledBy;
    private boolean twoStageApproval;
    private @Nullable ApplicationPeriodDTO period;
    private @Nullable VacationTypeDTO vacationType;
    private @Nullable String reason;
    private @Nullable String status;
    private boolean teamInformed;
    private @Nullable Duration hours;

    private ApplicationCancelledEventDTOBuilder() {}

    public ApplicationCancelledEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder sourceId(Long sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder person(ApplicationPersonDTO person) {
      this.person = person;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder appliedBy(@Nullable ApplicationPersonDTO appliedBy) {
      this.appliedBy = appliedBy;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder cancelledBy(
        @Nullable ApplicationPersonDTO cancelledBy) {
      this.cancelledBy = cancelledBy;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder twoStageApproval(boolean twoStageApproval) {
      this.twoStageApproval = twoStageApproval;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder period(ApplicationPeriodDTO period) {
      this.period = period;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder vacationType(VacationTypeDTO vacationType) {
      this.vacationType = vacationType;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder reason(@Nullable String reason) {
      this.reason = reason;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder status(String status) {
      this.status = status;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder teamInformed(boolean teamInformed) {
      this.teamInformed = teamInformed;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder hours(@Nullable Duration hours) {
      this.hours = hours;
      return this;
    }

    public ApplicationCancelledEventDTO build() {
      return new ApplicationCancelledEventDTO(
          id,
          sourceId,
          createdAt,
          tenantId,
          person,
          appliedBy,
          cancelledBy,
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
