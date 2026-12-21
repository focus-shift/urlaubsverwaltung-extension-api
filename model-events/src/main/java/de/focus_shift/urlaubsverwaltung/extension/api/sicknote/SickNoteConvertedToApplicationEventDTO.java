package de.focus_shift.urlaubsverwaltung.extension.api.sicknote;

import static java.util.Objects.requireNonNull;

import java.time.Instant;
import java.util.UUID;

public record SickNoteConvertedToApplicationEventDTO(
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

  public SickNoteConvertedToApplicationEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(person, "person must not be null");
    requireNonNull(type, "type must not be null");
    requireNonNull(status, "status must not be null");
    requireNonNull(period, "period must not be null");
  }

  public static SickNoteConvertedToApplicationEventDTOBuilder builder() {
    return new SickNoteConvertedToApplicationEventDTOBuilder();
  }

  /** Builder for {@link SickNoteConvertedToApplicationEventDTO}. */
  public static final class SickNoteConvertedToApplicationEventDTOBuilder {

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

    private SickNoteConvertedToApplicationEventDTOBuilder() {}

    public SickNoteConvertedToApplicationEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public SickNoteConvertedToApplicationEventDTOBuilder sourceId(Long sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public SickNoteConvertedToApplicationEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public SickNoteConvertedToApplicationEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public SickNoteConvertedToApplicationEventDTOBuilder person(SickNotePersonDTO person) {
      this.person = person;
      return this;
    }

    public SickNoteConvertedToApplicationEventDTOBuilder applier(SickNotePersonDTO applier) {
      this.applier = applier;
      return this;
    }

    public SickNoteConvertedToApplicationEventDTOBuilder type(String type) {
      this.type = type;
      return this;
    }

    public SickNoteConvertedToApplicationEventDTOBuilder status(String status) {
      this.status = status;
      return this;
    }

    public SickNoteConvertedToApplicationEventDTOBuilder period(SickNotePeriodDTO period) {
      this.period = period;
      return this;
    }

    public SickNoteConvertedToApplicationEventDTOBuilder medicalCertificatePeriod(
        SickNotePeriodDTO medicalCertificatePeriod) {
      this.medicalCertificatePeriod = medicalCertificatePeriod;
      return this;
    }

    public SickNoteConvertedToApplicationEventDTO build() {
      return new SickNoteConvertedToApplicationEventDTO(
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
