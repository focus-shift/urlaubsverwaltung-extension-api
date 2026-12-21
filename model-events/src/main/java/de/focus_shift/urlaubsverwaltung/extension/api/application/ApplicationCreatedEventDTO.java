package de.focus_shift.urlaubsverwaltung.extension.api.application;

import static java.util.Objects.requireNonNull;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

public record ApplicationCreatedEventDTO(
    UUID id,
    Long sourceId,
    Instant createdAt,
    String tenantId,
    ApplicationPersonDTO person,
    ApplicationPersonDTO appliedBy,
    boolean twoStageApproval,
    ApplicationPeriodDTO period,
    VacationTypeDTO vacationType,
    String reason,
    String status,
    boolean teamInformed,
    Duration hours) {

  public ApplicationCreatedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(person, "person must not be null");
    requireNonNull(period, "period must not be null");
    requireNonNull(vacationType, "vacationType must not be null");
    requireNonNull(status, "status must not be null");
  }

  public static ApplicationCreatedEventDTOBuilder builder() {
    return new ApplicationCreatedEventDTOBuilder();
  }

  /** Builder for {@link ApplicationCreatedEventDTO}. */
  public static final class ApplicationCreatedEventDTOBuilder {

    private UUID id;
    private Long sourceId;
    private Instant createdAt;
    private String tenantId;
    private ApplicationPersonDTO person;
    private ApplicationPersonDTO appliedBy;
    private boolean twoStageApproval;
    private ApplicationPeriodDTO period;
    private VacationTypeDTO vacationType;
    private String reason;
    private String status;
    private boolean teamInformed;
    private Duration hours;

    private ApplicationCreatedEventDTOBuilder() {}

    public ApplicationCreatedEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder sourceId(Long sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder person(ApplicationPersonDTO person) {
      this.person = person;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder appliedBy(ApplicationPersonDTO appliedBy) {
      this.appliedBy = appliedBy;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder twoStageApproval(boolean twoStageApproval) {
      this.twoStageApproval = twoStageApproval;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder period(ApplicationPeriodDTO period) {
      this.period = period;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder vacationType(VacationTypeDTO vacationType) {
      this.vacationType = vacationType;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder reason(String reason) {
      this.reason = reason;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder status(String status) {
      this.status = status;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder teamInformed(boolean teamInformed) {
      this.teamInformed = teamInformed;
      return this;
    }

    public ApplicationCreatedEventDTOBuilder hours(Duration hours) {
      this.hours = hours;
      return this;
    }

    public ApplicationCreatedEventDTO build() {
      return new ApplicationCreatedEventDTO(
          id,
          sourceId,
          createdAt,
          tenantId,
          person,
          appliedBy,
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
