package de.focus_shift.urlaubsverwaltung.extension.api.application;

import static java.util.Objects.requireNonNull;

public record ApplicationPersonDTO(Long personId, String username) {

  public ApplicationPersonDTO {
    requireNonNull(personId, "personId must not be null");
    requireNonNull(username, "username must not be null");
  }

  public static ApplicationPersonDTOBuilder builder() {
    return new ApplicationPersonDTOBuilder();
  }

  /** Builder for {@link ApplicationPersonDTO}. */
  public static final class ApplicationPersonDTOBuilder {

    private Long personId;
    private String username;

    private ApplicationPersonDTOBuilder() {}

    public ApplicationPersonDTOBuilder personId(Long personId) {
      this.personId = personId;
      return this;
    }

    public ApplicationPersonDTOBuilder username(String username) {
      this.username = username;
      return this;
    }

    public ApplicationPersonDTO build() {
      return new ApplicationPersonDTO(personId, username);
    }
  }
}
