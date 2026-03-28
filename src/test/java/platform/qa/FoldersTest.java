package platform.qa;

import static org.assertj.core.api.Assertions.assertThat;

import platform.qa.files.Folders;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FoldersTest {
  @Test
  @DisplayName("Should return correct folder names for all enum values")
  void shouldReturnCorrectFolderNames() {
    assertThat(Folders.BPMN_FOLDER.getName()).isEqualTo("bpmn");
    assertThat(Folders.DMN_FOLDER.getName()).isEqualTo("dmn");
    assertThat(Folders.FORMS_FOLDER.getName()).isEqualTo("forms");
    assertThat(Folders.GLOBAL_VARS_FOLDER.getName()).isEqualTo("global-vars");
    assertThat(Folders.DATA_FOLDER.getName()).isEqualTo("data-model");
    assertThat(Folders.TARGET_FOLDER.getName()).isEqualTo("target");
    assertThat(Folders.BP_AUTH_FOLDER.getName()).isEqualTo("bp-auth");
    assertThat(Folders.ROLES.getName()).isEqualTo("roles");
    assertThat(Folders.REPORTS.getName()).isEqualTo("reports");
  }

  @Test
  @DisplayName("values() should contain all enum constants")
  void shouldContainAllEnumValues() {
    assertThat(Folders.values())
        .hasSize(9)
        .contains(
            Folders.BPMN_FOLDER,
            Folders.DMN_FOLDER,
            Folders.FORMS_FOLDER,
            Folders.GLOBAL_VARS_FOLDER,
            Folders.DATA_FOLDER,
            Folders.TARGET_FOLDER,
            Folders.BP_AUTH_FOLDER,
            Folders.ROLES,
            Folders.REPORTS);
  }

  @Test
  @DisplayName("valueOf should return correct enum by name")
  void shouldResolveEnumByValueOf() {
    assertThat(Folders.valueOf("BPMN_FOLDER")).isEqualTo(Folders.BPMN_FOLDER);
    assertThat(Folders.valueOf("REPORTS")).isEqualTo(Folders.REPORTS);
  }
}
