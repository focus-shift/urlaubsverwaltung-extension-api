package de.focus_shift.urlaubsverwaltung.extension.api.application;

import static java.util.Objects.requireNonNull;

import java.time.Instant;

public record ApplicationPeriodDTO(Instant startDate, Instant endDate, DayLength dayLength) {

  public ApplicationPeriodDTO {
    requireNonNull(startDate, "startDate must not be null");
    requireNonNull(endDate, "endDate must not be null");
    requireNonNull(dayLength, "dayLength must not be null");
  }

  public static ApplicationPeriodDTOBuilder builder() {
    return new ApplicationPeriodDTOBuilder();
  }

  /** Builder for {@link ApplicationPeriodDTO}. */
  public static final class ApplicationPeriodDTOBuilder {

    private Instant startDate;
    private Instant endDate;
    private DayLength dayLength;

    private ApplicationPeriodDTOBuilder() {}

    public ApplicationPeriodDTOBuilder startDate(Instant startDate) {
      this.startDate = startDate;
      return this;
    }

    public ApplicationPeriodDTOBuilder endDate(Instant endDate) {
      this.endDate = endDate;
      return this;
    }

    public ApplicationPeriodDTOBuilder dayLength(DayLength dayLength) {
      this.dayLength = dayLength;
      return this;
    }

    public ApplicationPeriodDTO build() {
      return new ApplicationPeriodDTO(startDate, endDate, dayLength);
    }
  }
}
