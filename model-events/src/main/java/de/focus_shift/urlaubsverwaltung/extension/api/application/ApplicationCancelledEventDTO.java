package de.focus_shift.urlaubsverwaltung.extension.api.application;

import static java.util.Objects.requireNonNull;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

public record ApplicationCancelledEventDTO(
    UUID id,
    Long sourceId,
    Instant createdAt,
    String tenantId,
    ApplicationPersonDTO person,
    ApplicationPersonDTO appliedBy,
    ApplicationPersonDTO cancelledBy,
    boolean twoStageApproval,
    ApplicationPeriodDTO period,
    VacationTypeDTO vacationType,
    String reason,
    String status,
    boolean teamInformed,
    Duration hours) {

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

    private UUID id;
    private Long sourceId;
    private Instant createdAt;
    private String tenantId;
    private ApplicationPersonDTO person;
    private ApplicationPersonDTO appliedBy;
    private ApplicationPersonDTO cancelledBy;
    private boolean twoStageApproval;
    private ApplicationPeriodDTO period;
    private VacationTypeDTO vacationType;
    private String reason;
    private String status;
    private boolean teamInformed;
    private Duration hours;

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

    public ApplicationCancelledEventDTOBuilder appliedBy(ApplicationPersonDTO appliedBy) {
      this.appliedBy = appliedBy;
      return this;
    }

    public ApplicationCancelledEventDTOBuilder cancelledBy(ApplicationPersonDTO cancelledBy) {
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

    public ApplicationCancelledEventDTOBuilder reason(String reason) {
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

    public ApplicationCancelledEventDTOBuilder hours(Duration hours) {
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
