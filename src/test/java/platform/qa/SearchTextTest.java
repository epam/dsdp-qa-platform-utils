package platform.qa;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import platform.qa.files.SearchText;

class SearchTextTest {

    @Test
    void shouldReturnMatchedSubstring_WhenPatternIsFound() {
        String text = "Hello, my number is 12345!";
        String pattern = "\\d+";

        String result = SearchText.searchTextByRegExp(text, pattern);

        assertThat(result).isEqualTo("12345");
    }

    @Test
    void shouldReturnEmptyString_WhenPatternNotFound() {
        String text = "No digits here!";
        String pattern = "\\d+";

        String result = SearchText.searchTextByRegExp(text, pattern);

        assertThat(result).isEmpty();
    }

    @Test
    void shouldMatchSpecialCharacters() {
        String text = "path/to/file.txt";
        String pattern = "file\\.txt";

        String result = SearchText.searchTextByRegExp(text, pattern);

        assertThat(result).isEqualTo("file.txt");
    }

    @Test
    void shouldBeCaseSensitiveByDefault() {
        String text = "Hello world";
        String pattern = "WORLD";

        String result = SearchText.searchTextByRegExp(text, pattern);

        assertThat(result).isEmpty();
    }

    @Test
    void shouldHandleEmptyText() {
        String result = SearchText.searchTextByRegExp("", "\\d+");

        assertThat(result).isEmpty();
    }
}
