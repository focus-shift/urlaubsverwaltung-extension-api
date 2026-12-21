package de.focus_shift.urlaubsverwaltung.extension.api.sicknote;

import static java.util.Objects.requireNonNull;

import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record SickNoteCancelledEventDTO(
    UUID id,
    Long sourceId,
    Instant createdAt,
    String tenantId,
    SickNotePersonDTO person,
    @Nullable SickNotePersonDTO applier,
    String type,
    String status,
    SickNotePeriodDTO period,
    @Nullable SickNotePeriodDTO medicalCertificatePeriod) {

  public SickNoteCancelledEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(person, "person must not be null");
    requireNonNull(type, "type must not be null");
    requireNonNull(status, "status must not be null");
    requireNonNull(period, "period must not be null");
  }

  public static SickNoteCancelledEventDTOBuilder builder() {
    return new SickNoteCancelledEventDTOBuilder();
  }

  /** Builder for {@link SickNoteCancelledEventDTO}. */
  public static final class SickNoteCancelledEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable Long sourceId;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;
    private @Nullable SickNotePersonDTO person;
    private @Nullable SickNotePersonDTO applier;
    private @Nullable String type;
    private @Nullable String status;
    private @Nullable SickNotePeriodDTO period;
    private @Nullable SickNotePeriodDTO medicalCertificatePeriod;

    private SickNoteCancelledEventDTOBuilder() {}

    public SickNoteCancelledEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public SickNoteCancelledEventDTOBuilder sourceId(Long sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public SickNoteCancelledEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public SickNoteCancelledEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public SickNoteCancelledEventDTOBuilder person(SickNotePersonDTO person) {
      this.person = person;
      return this;
    }

    public SickNoteCancelledEventDTOBuilder applier(@Nullable SickNotePersonDTO applier) {
      this.applier = applier;
      return this;
    }

    public SickNoteCancelledEventDTOBuilder type(String type) {
      this.type = type;
      return this;
    }

    public SickNoteCancelledEventDTOBuilder status(String status) {
      this.status = status;
      return this;
    }

    public SickNoteCancelledEventDTOBuilder period(SickNotePeriodDTO period) {
      this.period = period;
      return this;
    }

    public SickNoteCancelledEventDTOBuilder medicalCertificatePeriod(
        @Nullable SickNotePeriodDTO medicalCertificatePeriod) {
      this.medicalCertificatePeriod = medicalCertificatePeriod;
      return this;
    }

    public SickNoteCancelledEventDTO build() {
      return new SickNoteCancelledEventDTO(
          id,
          sourceId,
          createdAt,
          tenantId,
          person,
          applier,
          type,
          status,
          period,
          medicalCertificatePeriod);
    }
  }
}
