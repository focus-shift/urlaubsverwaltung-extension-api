package de.focus_shift.urlaubsverwaltung.extension.api.companyvacation;

import static java.util.Objects.requireNonNull;

import java.time.Instant;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record CompanyVacationDeletedEventDTO(
    UUID id, String sourceId, Instant createdAt, String tenantId) {

  public CompanyVacationDeletedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
  }

  public static CompanyVacationDeletedEventDTOBuilder builder() {
    return new CompanyVacationDeletedEventDTOBuilder();
  }

  /** Builder for {@link CompanyVacationDeletedEventDTO}. */
  public static final class CompanyVacationDeletedEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable String sourceId;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;

    private CompanyVacationDeletedEventDTOBuilder() {}

    public CompanyVacationDeletedEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public CompanyVacationDeletedEventDTOBuilder sourceId(String sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public CompanyVacationDeletedEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public CompanyVacationDeletedEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public CompanyVacationDeletedEventDTO build() {
      return new CompanyVacationDeletedEventDTO(id, sourceId, createdAt, tenantId);
    }
  }
}
