package de.focus_shift.urlaubsverwaltung.extension.api.companyvacation;

import static java.util.Objects.requireNonNull;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public record CompanyVacationPeriodDTO(Instant startDate, Instant endDate, DayLength dayLength) {

  public CompanyVacationPeriodDTO {
    requireNonNull(dayLength, "dayLength must not be null");
    requireNonNull(startDate, "startDate must not be null");
    requireNonNull(endDate, "endDate must not be null");
  }

  public static CompanyVacationPeriodDTOBuilder builder() {
    return new CompanyVacationPeriodDTOBuilder();
  }

  /** Builder for {@link CompanyVacationPeriodDTO}. */
  public static final class CompanyVacationPeriodDTOBuilder {

    private @Nullable Instant startDate;
    private @Nullable Instant endDate;
    private @Nullable DayLength dayLength;

    private CompanyVacationPeriodDTOBuilder() {}

    public CompanyVacationPeriodDTOBuilder startDate(Instant startDate) {
      this.startDate = startDate;
      return this;
    }

    public CompanyVacationPeriodDTOBuilder endDate(Instant endDate) {
      this.endDate = endDate;
      return this;
    }

    public CompanyVacationPeriodDTOBuilder dayLength(DayLength dayLength) {
      this.dayLength = dayLength;
      return this;
    }

    public CompanyVacationPeriodDTO build() {
      return new CompanyVacationPeriodDTO(startDate, endDate, dayLength);
    }
  }
}
