package de.focus_shift.urlaubsverwaltung.extension.api.vacationtype;

import static java.util.Objects.requireNonNull;

import java.time.Instant;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record VacationTypeUpdatedEventDTO(
    UUID id,
    Instant createdAt,
    String tenantId,
    Long sourceId,
    String category,
    boolean requiresApprovalToApply,
    boolean requiresApprovalToCancel,
    String color,
    boolean visibleToEveryone,
    Map<Locale, String> label) {

  public VacationTypeUpdatedEventDTO {
    requireNonNull(id, "id must not be null");
    requireNonNull(createdAt, "createdAt must not be null");
    requireNonNull(tenantId, "tenantId must not be null");
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(category, "category must not be null");
    requireNonNull(color, "color must not be null");
    requireNonNull(label, "label must not be null");
  }

  public static VacationTypeUpdatedEventDTOBuilder builder() {
    return new VacationTypeUpdatedEventDTOBuilder();
  }

  /** Builder for {@link VacationTypeUpdatedEventDTO}. */
  public static final class VacationTypeUpdatedEventDTOBuilder {

    private @Nullable UUID id;
    private @Nullable Instant createdAt;
    private @Nullable String tenantId;
    private @Nullable Long sourceId;
    private @Nullable String category;
    private boolean requiresApprovalToApply;
    private boolean requiresApprovalToCancel;
    private @Nullable String color;
    private boolean visibleToEveryone;
    private @Nullable Map<Locale, String> label;

    private VacationTypeUpdatedEventDTOBuilder() {}

    public VacationTypeUpdatedEventDTOBuilder id(UUID id) {
      this.id = id;
      return this;
    }

    public VacationTypeUpdatedEventDTOBuilder createdAt(Instant createdAt) {
      this.createdAt = createdAt;
      return this;
    }

    public VacationTypeUpdatedEventDTOBuilder tenantId(String tenantId) {
      this.tenantId = tenantId;
      return this;
    }

    public VacationTypeUpdatedEventDTOBuilder sourceId(Long sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public VacationTypeUpdatedEventDTOBuilder category(String category) {
      this.category = category;
      return this;
    }

    public VacationTypeUpdatedEventDTOBuilder requiresApprovalToApply(
        boolean requiresApprovalToApply) {
      this.requiresApprovalToApply = requiresApprovalToApply;
      return this;
    }

    public VacationTypeUpdatedEventDTOBuilder requiresApprovalToCancel(
        boolean requiresApprovalToCancel) {
      this.requiresApprovalToCancel = requiresApprovalToCancel;
      return this;
    }

    public VacationTypeUpdatedEventDTOBuilder color(String color) {
      this.color = color;
      return this;
    }

    public VacationTypeUpdatedEventDTOBuilder visibleToEveryone(boolean visibleToEveryone) {
      this.visibleToEveryone = visibleToEveryone;
      return this;
    }

    public VacationTypeUpdatedEventDTOBuilder label(Map<Locale, String> label) {
      this.label = label;
      return this;
    }

    public VacationTypeUpdatedEventDTO build() {
      return new VacationTypeUpdatedEventDTO(
          id,
          createdAt,
          tenantId,
          sourceId,
          category,
          requiresApprovalToApply,
          requiresApprovalToCancel,
          color,
          visibleToEveryone,
          label);
    }
  }
}
