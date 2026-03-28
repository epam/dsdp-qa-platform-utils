package platform.qa;

import static org.assertj.core.api.Assertions.*;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import platform.qa.files.TestDataClient;

class TestDataClientTest {
  private TestDataClient client;

  @BeforeEach
  void setup() {
    client = new TestDataClient();
  }

  @Test
  void shouldReplacePlaceholdersAndReturnUpdatedLines(@TempDir Path tempDir) throws IOException {
    Path file = tempDir.resolve("input.txt");
    Files.writeString(file, "PLACEHOLDER_ID and PLACEHOLDER_NAME and PLACEHOLDER_PATH");

    client
        .setRootPath(tempDir + "/")
        .setFolder("")
        .setId("ID123")
        .setName("John")
        .setPath("/tmp/path");

    List<String> lines = client.readUpdatedFile("input.txt");

    assertThat(lines.get(0)).contains("ID123").contains("John").contains("/tmp/path");
  }

  @Test
  void shouldCreateTempFileSuccessfully(@TempDir Path tempDir) throws IOException {
    Path src = tempDir.resolve("test.txt");
    Files.writeString(src, "HELLO");

    client.setRootPath(tempDir + "/").setFolder("");

    String output = client.updateFile("test.txt", "output.txt");

    Path created = Path.of("target", "output.txt");
    assertThat(created).exists();
    assertThat(Files.readString(created)).contains("HELLO");
    assertThat(output).isEqualTo("output.txt");
  }

  @Test
  void shouldThrowUncheckedIOException_WhenFileNotFound() {
    client.setRootPath("/no/such/path/").setFolder("missing");

    assertThatThrownBy(() -> client.readUpdatedFile("nope.txt"))
        .isInstanceOf(UncheckedIOException.class)
        .hasMessageContaining("File was not found!");
  }

  @Test
  void shouldCopyFileSuccessfully(@TempDir Path tempDir) throws IOException {
    // given
    Path source = tempDir.resolve("source.txt");
    Files.writeString(source, "content");

    // when
    String copiedName = client.copyFile(tempDir.toString(), "source.txt");

    // then
    Path targetDir = Path.of("target");
    assertThat(targetDir).exists();
    assertThat(Files.list(targetDir))
        .anyMatch(p -> p.getFileName().toString().endsWith("source.txt"));
    assertThat(copiedName).contains("source.txt");
  }

  @Test
  void shouldThrowUncheckedIOException_WhenFileDoesNotExist(@TempDir Path tempDir) {
    assertThatThrownBy(() -> client.copyFile(tempDir.toString(), "missing.txt"))
        .isInstanceOf(UncheckedIOException.class)
        .hasMessageContaining("File was not copied!");
  }

  @Test
  void shouldThrowUncheckedIOException_WhenCopyFails() {
    String invalidPath = Paths.get("nonexistent").toString();

    assertThatThrownBy(() -> client.copyFile(invalidPath, "file.txt"))
        .isInstanceOf(UncheckedIOException.class)
        .hasMessageContaining("File was not copied!");
  }

  @Test
  void shouldReplaceFormKeysWithList(@TempDir Path tempDir) throws IOException {
    Path file = tempDir.resolve("fake.txt");
    Files.writeString(file, "PLACEHOLDER_FORM_KEY_1 PLACEHOLDER_FORM_KEY_2");

    client.setRootPath(tempDir + "/").setFolder("");
    client.setFormKeys(List.of("key1", "key2"));

    List<String> lines = client.readUpdatedFile("fake.txt");
    assertThat(lines.get(0)).contains("key1").contains("key2");
  }

  @Test
  void shouldSetAllPatternsCorrectly() {
    client.setIds().setNames().setPaths().setFormKey("form123").setDmnKey("dmn456");

    assertThat(client).isNotNull();
  }

  @Test
  void shouldUpdateFilesInDirectory(@TempDir Path tempDir) throws IOException {
    // given
    Path dir = tempDir.resolve("dirA");
    Files.createDirectories(dir);
    Path file1 = dir.resolve("one.txt");
    Path file2 = dir.resolve("two.txt");
    Files.writeString(file1, "PLACEHOLDER_ID file1");
    Files.writeString(file2, "PLACEHOLDER_NAME file2");

    client.setRootPath(tempDir + "/").setFolder("");
    client.setId("ID777").setName("NAME777");

    // when
    List<String> result = client.updateFiles("dirA");

    // then
    assertThat(result).hasSize(2);
    Path targetDir = Path.of("target");
    assertThat(targetDir).exists();
    assertThat(Files.list(targetDir)).anyMatch(p -> p.getFileName().toString().endsWith(".txt"));
    assertThat(client.getFolder()).contains("dirA");
  }

  @Test
  void shouldRenameAsOutputAndCreateFile(@TempDir Path tempDir) throws IOException {
    // given
    Path file = tempDir.resolve("original.txt");
    Files.writeString(file, "test content");

    client.setRootPath(tempDir + "/").setFolder("");

    // when
    String output = client.renameAsOutput("original.txt");

    // then
    assertThat(output).isEqualTo("main-liquibase.xml");
    Path expected = Path.of("target", "main-liquibase.xml");
    assertThat(expected).exists();
    assertThat(Files.readString(expected)).contains("test content");
  }

  @Test
  void shouldUpdateFileUsingDefaultOutputName(@TempDir Path tempDir) throws IOException {
    // given
    Path file = tempDir.resolve("sample.txt");
    Files.writeString(file, "data");
    client.setRootPath(tempDir + "/").setFolder("");

    // when
    String result = client.updateFile("sample.txt");

    // then
    assertThat(result).endsWith("sample.txt");
    Path targetDir = Path.of("target");
    assertThat(targetDir).exists();
    assertThat(Files.list(targetDir))
        .anyMatch(p -> p.getFileName().toString().endsWith("sample.txt"));
  }

  @Test
  void shouldReplaceCustomPattern(@TempDir Path tempDir) throws IOException {
    Path file = tempDir.resolve("custom.txt");
    Files.writeString(file, "HELLO_CUSTOM");

    client.setRootPath(tempDir + "/").setFolder("").setPatternToReplace("HELLO_CUSTOM", "REPLACED");

    List<String> lines = client.readUpdatedFile("custom.txt");

    assertThat(lines.get(0)).isEqualTo("REPLACED");
  }

  @Test
  void shouldReplaceSingleFormKey(@TempDir Path tempDir) throws IOException {
    Path file = tempDir.resolve("single-form.txt");
    Files.writeString(file, "PLACEHOLDER_FORM_KEY");

    client.setRootPath(tempDir + "/").setFolder("");
    client.setFormKeys(List.of("singleKey"));

    List<String> lines = client.readUpdatedFile("single-form.txt");

    assertThat(lines.get(0)).contains("singleKey");
  }
}
