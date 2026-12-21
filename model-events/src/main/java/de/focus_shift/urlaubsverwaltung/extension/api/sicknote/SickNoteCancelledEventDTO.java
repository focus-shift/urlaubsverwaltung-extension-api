package de.focus_shift.urlaubsverwaltung.extension.api.sicknote;

import static java.util.Objects.requireNonNull;

import java.time.Instant;
import java.util.UUID;

public record SickNoteCancelledEventDTO(
    UUID id,
    Long sourceId,
    Instant createdAt,
    String tenantId,
    SickNotePersonDTO person,
    SickNotePersonDTO applier,
    String type,
    String status,
    SickNotePeriodDTO period,
    SickNotePeriodDTO medicalCertificatePeriod) {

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

    private UUID id;
    private Long sourceId;
    private Instant createdAt;
    private String tenantId;
    private SickNotePersonDTO person;
    private SickNotePersonDTO applier;
    private String type;
    private String status;
    private SickNotePeriodDTO period;
    private SickNotePeriodDTO medicalCertificatePeriod;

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

    public SickNoteCancelledEventDTOBuilder applier(SickNotePersonDTO applier) {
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
        SickNotePeriodDTO medicalCertificatePeriod) {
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
