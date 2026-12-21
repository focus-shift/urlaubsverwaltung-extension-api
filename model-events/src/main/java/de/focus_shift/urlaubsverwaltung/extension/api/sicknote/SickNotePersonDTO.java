package de.focus_shift.urlaubsverwaltung.extension.api.sicknote;

import static java.util.Objects.requireNonNull;

import org.jspecify.annotations.Nullable;

public record SickNotePersonDTO(Long personId, String username) {

  public SickNotePersonDTO {
    requireNonNull(personId, "personId must not be null");
    requireNonNull(username, "username must not be null");
  }

  public static SickNotePersonDTOBuilder builder() {
    return new SickNotePersonDTOBuilder();
  }

  /** Builder for {@link SickNotePersonDTO}. */
  public static final class SickNotePersonDTOBuilder {

    private @Nullable Long personId;
    private @Nullable String username;

    private SickNotePersonDTOBuilder() {}

    public SickNotePersonDTOBuilder personId(Long personId) {
      this.personId = personId;
      return this;
    }

    public SickNotePersonDTOBuilder username(String username) {
      this.username = username;
      return this;
    }

    public SickNotePersonDTO build() {
      return new SickNotePersonDTO(personId, username);
    }
  }
}
