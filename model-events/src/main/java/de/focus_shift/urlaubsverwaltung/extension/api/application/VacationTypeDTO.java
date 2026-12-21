package de.focus_shift.urlaubsverwaltung.extension.api.application;

import static java.util.Objects.requireNonNull;

import org.jspecify.annotations.Nullable;

public record VacationTypeDTO(
    Long sourceId,
    String category,
    @Nullable String translationKey,
    boolean requiresApprovalToApply,
    boolean requiresApprovalToCancel,
    String color,
    boolean visibleToEveryone) {

  public VacationTypeDTO {
    requireNonNull(sourceId, "sourceId must not be null");
    requireNonNull(category, "category must not be null");
    requireNonNull(color, "color must not be null");
  }

  public static VacationTypeDTOBuilder builder() {
    return new VacationTypeDTOBuilder();
  }

  /** Builder for {@link VacationTypeDTO}. */
  public static final class VacationTypeDTOBuilder {

    private @Nullable Long sourceId;
    private @Nullable String category;
    private @Nullable String translationKey;
    private boolean requiresApprovalToApply;
    private boolean requiresApprovalToCancel;
    private @Nullable String color;
    private boolean visibleToEveryone;

    private VacationTypeDTOBuilder() {}

    public VacationTypeDTOBuilder sourceId(Long sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    public VacationTypeDTOBuilder category(String category) {
      this.category = category;
      return this;
    }

    public VacationTypeDTOBuilder translationKey(@Nullable String translationKey) {
      this.translationKey = translationKey;
      return this;
    }

    public VacationTypeDTOBuilder requiresApprovalToApply(boolean requiresApprovalToApply) {
      this.requiresApprovalToApply = requiresApprovalToApply;
      return this;
    }

    public VacationTypeDTOBuilder requiresApprovalToCancel(boolean requiresApprovalToCancel) {
      this.requiresApprovalToCancel = requiresApprovalToCancel;
      return this;
    }

    public VacationTypeDTOBuilder color(String color) {
      this.color = color;
      return this;
    }

    public VacationTypeDTOBuilder visibleToEveryone(boolean visibleToEveryone) {
      this.visibleToEveryone = visibleToEveryone;
      return this;
    }

    public VacationTypeDTO build() {
      return new VacationTypeDTO(
          sourceId,
          category,
          translationKey,
          requiresApprovalToApply,
          requiresApprovalToCancel,
          color,
          visibleToEveryone);
    }
  }
}
