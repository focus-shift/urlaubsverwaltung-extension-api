package de.focus_shift.urlaubsverwaltung.extension.api.sicknote;

import static java.util.Objects.requireNonNull;

import java.time.Instant;
import java.util.UUID;

public record SickNoteCreatedEventDTO(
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

  public SickNoteCreatedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(person, "person must not be null");
    requireNonNull(type, "type must not be null");
    requireNonNull(status, "status must not be null");
    requireNonNull(period, "period must not be null");
  }

  public static SickNoteCreatedEventDTOBuilder builder() {
    return new SickNoteCreatedEventDTOBuilder();
  }

  /** Builder for {@link SickNoteCreatedEventDTO}. */
  public static final class SickNoteCreatedEventDTOBuilder {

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

    private SickNoteCreatedEventDTOBuilder() {}

    public SickNoteCreatedEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public SickNoteCreatedEventDTOBuilder sourceId(Long sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public SickNoteCreatedEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public SickNoteCreatedEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public SickNoteCreatedEventDTOBuilder person(SickNotePersonDTO person) {
      this.person = person;
      return this;
    }

    public SickNoteCreatedEventDTOBuilder applier(SickNotePersonDTO applier) {
      this.applier = applier;
      return this;
    }

    public SickNoteCreatedEventDTOBuilder type(String type) {
      this.type = type;
      return this;
    }

    public SickNoteCreatedEventDTOBuilder status(String status) {
      this.status = status;
      return this;
    }

    public SickNoteCreatedEventDTOBuilder period(SickNotePeriodDTO period) {
      this.period = period;
      return this;
    }

    public SickNoteCreatedEventDTOBuilder medicalCertificatePeriod(
        SickNotePeriodDTO medicalCertificatePeriod) {
      this.medicalCertificatePeriod = medicalCertificatePeriod;
      return this;
    }

    public SickNoteCreatedEventDTO build() {
      return new SickNoteCreatedEventDTO(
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
