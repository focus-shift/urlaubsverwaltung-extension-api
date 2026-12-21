package de.focus_shift.urlaubsverwaltung.extension.api.application;

import static java.util.Objects.requireNonNull;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record ApplicationCreatedFromSickNoteEventDTO(
    UUID id,
    Long sourceId,
    Instant createdAt,
    String tenantId,
    ApplicationPersonDTO person,
    @Nullable ApplicationPersonDTO appliedBy,
    boolean twoStageApproval,
    ApplicationPeriodDTO period,
    VacationTypeDTO vacationType,
    @Nullable String reason,
    String status,
    boolean teamInformed,
    @Nullable Duration hours) {

  public ApplicationCreatedFromSickNoteEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(person, "person must not be null");
    requireNonNull(period, "period must not be null");
    requireNonNull(vacationType, "vacationType must not be null");
    requireNonNull(status, "status must not be null");
  }

  public static ApplicationCreatedFromSickNoteEventDTOBuilder builder() {
    return new ApplicationCreatedFromSickNoteEventDTOBuilder();
  }

  /** Builder for {@link ApplicationCreatedFromSickNoteEventDTO}. */
  public static final class ApplicationCreatedFromSickNoteEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable Long sourceId;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;
    private @Nullable ApplicationPersonDTO person;
    private @Nullable ApplicationPersonDTO appliedBy;
    private boolean twoStageApproval;
    private @Nullable ApplicationPeriodDTO period;
    private @Nullable VacationTypeDTO vacationType;
    private @Nullable String reason;
    private @Nullable String status;
    private boolean teamInformed;
    private @Nullable Duration hours;

    private ApplicationCreatedFromSickNoteEventDTOBuilder() {}

    public ApplicationCreatedFromSickNoteEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder sourceId(Long sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder person(ApplicationPersonDTO person) {
      this.person = person;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder appliedBy(
        @Nullable ApplicationPersonDTO appliedBy) {
      this.appliedBy = appliedBy;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder twoStageApproval(
        boolean twoStageApproval) {
      this.twoStageApproval = twoStageApproval;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder period(ApplicationPeriodDTO period) {
      this.period = period;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder vacationType(
        VacationTypeDTO vacationType) {
      this.vacationType = vacationType;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder reason(@Nullable String reason) {
      this.reason = reason;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder status(String status) {
      this.status = status;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder teamInformed(boolean teamInformed) {
      this.teamInformed = teamInformed;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTOBuilder hours(@Nullable Duration hours) {
      this.hours = hours;
      return this;
    }

    public ApplicationCreatedFromSickNoteEventDTO build() {
      return new ApplicationCreatedFromSickNoteEventDTO(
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
