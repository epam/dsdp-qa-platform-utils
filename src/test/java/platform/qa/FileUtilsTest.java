package platform.qa;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import platform.qa.files.FileUtils;

public class FileUtilsTest {

  @Test
  void shouldReadCsvFileWithDefaultSeparator(@TempDir Path tempDir) throws IOException {
    Path csv = tempDir.resolve("people.csv");
    Files.writeString(csv, "age,name\n25,Alice\n30,Bob");

    List<Person> result = FileUtils.readCsvFile(csv.toFile(), Person.class);

    assertThat(result).hasSize(2);
    assertThat(result.get(0).name).isEqualTo("Alice");
    assertThat(result.get(1).age).isEqualTo(30);
  }

  @Test
  void shouldReadCsvFileWithCustomSeparator(@TempDir Path tempDir) throws IOException {
    Path csv = tempDir.resolve("people_semicolon.csv");
    Files.writeString(csv, "age;name\n19;Kate\n21;Max");

    List<Person> result = FileUtils.readCsvFile(csv.toFile(), ';', Person.class);

    assertThat(result).hasSize(2);
    assertThat(result.get(0).name).isEqualTo("Kate");
    assertThat(result.get(1).age).isEqualTo(21);
  }

  @Test
  void shouldReturnEmptyList_WhenFileIsEmpty(@TempDir Path tempDir) throws IOException {
    Path csv = tempDir.resolve("empty.csv");
    Files.createFile(csv);

    List<Person> result = FileUtils.readCsvFile(csv.toFile(), Person.class);

    assertThat(result).isEmpty();
  }

  @Test
  void shouldHandleCommentsAndExtraLines(@TempDir Path tempDir) throws IOException {
    Path csv = tempDir.resolve("commented.csv");
    Files.writeString(csv, "age,name\n40,John\n# another comment\n35,Jane");

    List<Person> result = FileUtils.readCsvFile(csv.toFile(), ',', Person.class);

    assertThat(result).extracting("name").containsExactly("John", "Jane");
    assertThat(result).extracting("age").containsExactly(40, 35);
  }

  public static class Person {
    @JsonProperty("age")
    public int age;

    @JsonProperty("name")
    public String name;

    public Person() {}

    public Person(int age, String name) {
      this.age = age;
      this.name = name;
    }

    @Override
    public String toString() {
      return name + ":" + age;
    }
  }
}
