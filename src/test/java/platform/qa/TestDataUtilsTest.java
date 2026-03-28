package platform.qa;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import platform.qa.files.TestDataUtils;

class TestDataUtilsTest {

  private static final Path BPMN_DIR = Path.of("src/test/resources/data/files/bpmn");
  private static final Path DATA_DIR = Path.of("src/test/resources/data/files");
  private static final Path ROOT_DIR = Path.of("src/test/resources/data");
  private static final Logger log = LogManager.getLogger(TestDataUtilsTest.class);

  @BeforeAll
  static void setup() throws IOException {
    Files.createDirectories(BPMN_DIR);
    Files.createDirectories(DATA_DIR);
  }

  @AfterAll
  static void tearDown() throws IOException {
    if (Files.exists(BPMN_DIR)) Files.deleteIfExists(BPMN_DIR);
    if (Files.exists(DATA_DIR)) Files.deleteIfExists(DATA_DIR);
    if (Files.exists(ROOT_DIR)) Files.deleteIfExists(ROOT_DIR);
  }

  @AfterEach
  void cleanUp() throws IOException {
    cleanDirectory(BPMN_DIR);
    cleanDirectory(DATA_DIR);
  }

  private void cleanDirectory(Path dir) throws IOException {
    if (!Files.exists(dir)) {
      return;
    }
    try (var stream = Files.list(dir)) {
      stream.forEach(
          p -> {
            try {
              if (!Files.isDirectory(p)) {
                Files.deleteIfExists(p);
              }
            } catch (IOException e) {
              log.info("Failed to delete {}", p);
            }
          });
    }
  }

  @Test
  void shouldReturnEmptyMap_WhenListIsEmpty() {
    assertThat(TestDataUtils.getProcessData(List.of())).isEmpty();
  }

  @Test
  void shouldReturnEmptyMap_WhenFileNameIsEmpty() {
    assertThat(TestDataUtils.getProcessData("")).isEmpty();
  }

  @Test
  void shouldParseProcessIdAndName() throws IOException {
    Path bpmnFile = BPMN_DIR.resolve("processA.bpmn");
    Files.writeString(bpmnFile, "<bpmn:process id=\"p123\" name=\"ProcName\">");

    Map result = TestDataUtils.getProcessData("processA.bpmn");

    assertThat(result).containsEntry("processId", "p123").containsEntry("processName", "ProcName");
  }

  @Test
  void shouldHandleMultipleFiles() throws IOException {
    Path f1 = BPMN_DIR.resolve("one.bpmn");
    Path f2 = BPMN_DIR.resolve("two.bpmn");
    Files.writeString(f1, "<bpmn:process id=\"id1\" name=\"Name1\">");
    Files.writeString(f2, "<bpmn:process id=\"id2\" name=\"Name2\">");

    var result = TestDataUtils.getProcessData(List.of("one.bpmn", "two.bpmn"));

    assertThat(result).hasSize(2);
    assertThat(((Map) result.get("one.bpmn"))).containsEntry("processId", "id1");
    assertThat(((Map) result.get("two.bpmn"))).containsEntry("processName", "Name2");
  }

  @Test
  void shouldUpdateFormFile() throws IOException {
    Path formFile = DATA_DIR.resolve("form.json");
    Files.writeString(formFile, "PLACEHOLDER_ID PLACEHOLDER_NAME PLACEHOLDER_PATH");

    List<String> updated = TestDataUtils.getUpdatedFormFile("MyForm", formFile.toString());

    assertThat(updated.get(0)).contains("MyForm");
  }

  @Test
  void shouldUpdateFormFileWithTechnicalName() throws IOException {
    Path formFile = DATA_DIR.resolve("form2.json");
    Files.writeString(formFile, "PLACEHOLDER_ID PLACEHOLDER_NAME PLACEHOLDER_PATH");

    List<String> updated =
        TestDataUtils.getUpdatedFormFile("FormX", "TechFormX", formFile.toString());

    assertThat(updated.get(0)).contains("FormX").contains("TechFormX");
  }

  @Test
  void shouldReturnEmptyMap_WhenAbsolutePathIsEmpty() {
    Map<String, String> result = TestDataUtils.getProcessDataFromAbsolutePath("");

    assertThat(result).isEmpty();
  }

  @Test
  void shouldParseProcessDataFromAbsolutePath() throws Exception {
    Path bpmnFile = BPMN_DIR.resolve("abs.bpmn");
    Files.writeString(
            bpmnFile,
            "<bpmn:process id=\"absId\" name=\"AbsProcess\">"
    );

    Map<String, String> result =
            TestDataUtils.getProcessDataFromAbsolutePath(bpmnFile.toAbsolutePath().toString());

    assertThat(result)
            .containsEntry("processId", "absId")
            .containsEntry("processName", "AbsProcess");
  }

  @Test
  void shouldThrowUncheckedIOException_WhenFileDoesNotExist() {
    String nonExistingPath = "src/test/resources/data/files/bpmn/nope.bpmn";

    assertThatThrownBy(() ->
            TestDataUtils.getProcessDataFromAbsolutePath(nonExistingPath)
    )
            .isInstanceOf(UncheckedIOException.class)
            .hasMessageContaining("Failed to read BPMN file");
  }

}
