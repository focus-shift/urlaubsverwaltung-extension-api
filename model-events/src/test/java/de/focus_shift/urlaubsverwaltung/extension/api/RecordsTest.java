package de.focus_shift.urlaubsverwaltung.extension.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.RecordComponent;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/** Checks the hand-written builders and the null checks of every record of this module. */
class RecordsTest {

  static Stream<Class<?>> records() throws Exception {
    final Path classes =
        Path.of(RecordsTest.class.getProtectionDomain().getCodeSource().getLocation().toURI())
            .resolveSibling("classes");
    try (Stream<Path> files = Files.walk(classes)) {
      final List<Class<?>> records =
          files
              .filter(path -> path.toString().endsWith(".class"))
              .<Class<?>>map(path -> toClass(classes, path))
              .filter(Class::isRecord)
              .toList();
      assertThat(records).isNotEmpty();
      return records.stream();
    }
  }

  static Stream<Class<?>> recordsWithBuilder() throws Exception {
    return records().filter(RecordsTest::hasBuilder);
  }

  static Stream<Arguments> objectComponents() throws Exception {
    return records()
        .flatMap(type ->
            Arrays.stream(type.getRecordComponents())
                .filter(component -> !component.getType().isPrimitive())
                .map(component -> Arguments.of(type.getSimpleName(), component)));
  }

  @ParameterizedTest
  @MethodSource("recordsWithBuilder")
  void builderSetsEveryComponent(Class<?> recordClass) throws Exception {
    final Object built = buildWithSampleValues(recordClass);

    for (RecordComponent component : recordClass.getRecordComponents()) {
      assertThat(component.getAccessor().invoke(built))
          .as(component.getName())
          .isEqualTo(sample(component.getType()));
    }
  }

  @ParameterizedTest(name = "{0}.{1}")
  @MethodSource("objectComponents")
  void rejectsNullUnlessNullable(String recordName, RecordComponent component) throws Exception {
    final Class<?> recordClass = component.getDeclaringRecord();
    final RecordComponent[] components = recordClass.getRecordComponents();
    final Object[] args = new Object[components.length];
    for (int i = 0; i < components.length; i++) {
      args[i] =
          components[i].getName().equals(component.getName())
              ? null
              : sample(components[i].getType());
    }
    final Constructor<?> constructor = canonicalConstructor(recordClass);

    if (component.getAnnotatedType().isAnnotationPresent(Nullable.class)) {
      assertThatCode(() -> constructor.newInstance(args)).doesNotThrowAnyException();
    } else {
      assertThatThrownBy(() -> constructor.newInstance(args))
          .isInstanceOf(InvocationTargetException.class)
          .cause()
          .isInstanceOf(NullPointerException.class)
          .hasMessage(component.getName() + " must not be null");
    }
  }

  private static Object buildWithSampleValues(Class<?> recordClass) throws Exception {
    final Object builder = recordClass.getMethod("builder").invoke(null);
    for (RecordComponent component : recordClass.getRecordComponents()) {
      builder
          .getClass()
          .getMethod(component.getName(), component.getType())
          .invoke(builder, sample(component.getType()));
    }
    return builder.getClass().getMethod("build").invoke(builder);
  }

  // values differ from the builder defaults, so a component that is not passed on fails
  private static Object sample(Class<?> type) throws Exception {
    if (type == String.class) return "sample";
    if (type == Long.class) return 42L;
    if (type == boolean.class || type == Boolean.class) return true;
    if (type == int.class) return 7;
    if (type == UUID.class) return new UUID(1, 2);
    if (type == Instant.class) return Instant.ofEpochSecond(1_000_000);
    if (type == LocalDate.class) return LocalDate.of(2026, 12, 24);
    if (type == Duration.class) return Duration.ofHours(3);
    if (type == Map.class) return Map.of(Locale.GERMAN, "sample");
    // shortcut: assumes String elements, which all collections of the API have today
    if (type == Set.class) return Set.of("sample");
    if (type == List.class) return List.of("sample");
    if (type.isEnum()) return type.getEnumConstants()[type.getEnumConstants().length - 1];
    if (type.isRecord()) {
      final RecordComponent[] components = type.getRecordComponents();
      final Object[] args = new Object[components.length];
      for (int i = 0; i < components.length; i++) {
        args[i] = sample(components[i].getType());
      }
      return canonicalConstructor(type).newInstance(args);
    }
    throw new IllegalArgumentException("no sample value for " + type);
  }

  private static Constructor<?> canonicalConstructor(Class<?> recordClass) throws Exception {
    final Class<?>[] types =
        Arrays.stream(recordClass.getRecordComponents())
            .map(RecordComponent::getType)
            .toArray(Class<?>[]::new);
    return recordClass.getDeclaredConstructor(types);
  }

  private static boolean hasBuilder(Class<?> type) {
    try {
      return Modifier.isStatic(type.getMethod("builder").getModifiers());
    } catch (NoSuchMethodException e) {
      return false;
    }
  }

  private static Class<?> toClass(Path root, Path file) {
    final String name =
        root.relativize(file).toString().replace(".class", "").replace('/', '.').replace('\\', '.');
    try {
      return Class.forName(name);
    } catch (ClassNotFoundException e) {
      throw new IllegalStateException(e);
    }
  }
}
