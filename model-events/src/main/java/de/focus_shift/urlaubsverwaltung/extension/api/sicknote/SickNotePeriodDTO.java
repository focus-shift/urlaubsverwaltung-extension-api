package de.focus_shift.urlaubsverwaltung.extension.api.sicknote;

import static java.util.Objects.requireNonNull;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public record SickNotePeriodDTO(Instant startDate, Instant endDate, DayLength dayLength) {

  public SickNotePeriodDTO {
    requireNonNull(dayLength, "dayLength must not be null");
    requireNonNull(startDate, "startDate must not be null");
    requireNonNull(endDate, "endDate must not be null");
  }

  public static SickNotePeriodDTOBuilder builder() {
    return new SickNotePeriodDTOBuilder();
  }

  /** Builder for {@link SickNotePeriodDTO}. */
  public static final class SickNotePeriodDTOBuilder {

    private @Nullable Instant startDate;
    private @Nullable Instant endDate;
    private @Nullable DayLength dayLength;

    private SickNotePeriodDTOBuilder() {}

    public SickNotePeriodDTOBuilder startDate(Instant startDate) {
      this.startDate = startDate;
      return this;
    }

    public SickNotePeriodDTOBuilder endDate(Instant endDate) {
      this.endDate = endDate;
      return this;
    }

    public SickNotePeriodDTOBuilder dayLength(DayLength dayLength) {
      this.dayLength = dayLength;
      return this;
    }

    public SickNotePeriodDTO build() {
      return new SickNotePeriodDTO(startDate, endDate, dayLength);
    }
  }
}
