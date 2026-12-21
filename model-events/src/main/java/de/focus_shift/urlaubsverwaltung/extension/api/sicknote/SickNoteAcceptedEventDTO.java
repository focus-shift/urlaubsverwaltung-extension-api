package de.focus_shift.urlaubsverwaltung.extension.api.sicknote;

import static java.util.Objects.requireNonNull;

import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record SickNoteAcceptedEventDTO(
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

  public SickNoteAcceptedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(person, "person must not be null");
    requireNonNull(type, "type must not be null");
    requireNonNull(status, "status must not be null");
    requireNonNull(period, "period must not be null");
  }

  public static SickNoteAcceptedEventDTOBuilder builder() {
    return new SickNoteAcceptedEventDTOBuilder();
  }

  /** Builder for {@link SickNoteAcceptedEventDTO}. */
  public static final class SickNoteAcceptedEventDTOBuilder {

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

    private SickNoteAcceptedEventDTOBuilder() {}

    public SickNoteAcceptedEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public SickNoteAcceptedEventDTOBuilder sourceId(Long sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public SickNoteAcceptedEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public SickNoteAcceptedEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public SickNoteAcceptedEventDTOBuilder person(SickNotePersonDTO person) {
      this.person = person;
      return this;
    }

    public SickNoteAcceptedEventDTOBuilder applier(@Nullable SickNotePersonDTO applier) {
      this.applier = applier;
      return this;
    }

    public SickNoteAcceptedEventDTOBuilder type(String type) {
      this.type = type;
      return this;
    }

    public SickNoteAcceptedEventDTOBuilder status(String status) {
      this.status = status;
      return this;
    }

    public SickNoteAcceptedEventDTOBuilder period(SickNotePeriodDTO period) {
      this.period = period;
      return this;
    }

    public SickNoteAcceptedEventDTOBuilder medicalCertificatePeriod(
        @Nullable SickNotePeriodDTO medicalCertificatePeriod) {
      this.medicalCertificatePeriod = medicalCertificatePeriod;
      return this;
    }

    public SickNoteAcceptedEventDTO build() {
      return new SickNoteAcceptedEventDTO(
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
