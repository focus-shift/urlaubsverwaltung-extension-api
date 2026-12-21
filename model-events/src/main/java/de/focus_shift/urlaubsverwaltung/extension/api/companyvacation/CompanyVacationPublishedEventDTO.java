package de.focus_shift.urlaubsverwaltung.extension.api.companyvacation;

import static java.util.Objects.requireNonNull;

import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record CompanyVacationPublishedEventDTO(
    UUID id, String sourceId, Instant createdAt, String tenantId, CompanyVacationPeriodDTO period) {

  public CompanyVacationPublishedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(period, "period must not be null");
  }

  public static CompanyVacationPublishedEventDTOBuilder builder() {
    return new CompanyVacationPublishedEventDTOBuilder();
  }

  /** Builder for {@link CompanyVacationPublishedEventDTO}. */
  public static final class CompanyVacationPublishedEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable String sourceId;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;
    private @Nullable CompanyVacationPeriodDTO period;

    private CompanyVacationPublishedEventDTOBuilder() {}

    public CompanyVacationPublishedEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public CompanyVacationPublishedEventDTOBuilder sourceId(String sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public CompanyVacationPublishedEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public CompanyVacationPublishedEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public CompanyVacationPublishedEventDTOBuilder period(CompanyVacationPeriodDTO period) {
      this.period = period;
      return this;
    }

    public CompanyVacationPublishedEventDTO build() {
      return new CompanyVacationPublishedEventDTO(id, sourceId, createdAt, tenantId, period);
    }
  }
}
