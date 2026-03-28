package platform.qa;

import static org.assertj.core.api.Assertions.assertThatCode;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import platform.qa.asserts.CustomListAsserts;

class CustomListAssertsTest {

    @Test
    @DisplayName("Alphabetic sorting ASC (Cyrillic)")
    void assertAlphabeticSorting_shouldPassForSortedList() {
        List<String> list = Arrays.asList("Альфа", "Бета", "Гамма");

        assertThatCode(() ->
                CustomListAsserts.assertAlphabeticSorting(list)
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Alphabetic sorting DESC (Cyrillic)")
    void assertAlphabeticReverseSorting_shouldPassForReverseSortedList() {
        List<String> list = Arrays.asList("Гамма", "Бета", "Альфа");

        assertThatCode(() ->
                CustomListAsserts.assertAlphabeticReverseSorting(list)
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("List size assertion")
    void assertListSize_shouldPassWhenSizesMatch() {
        List<String> expected = List.of("a", "b", "c");
        List<String> actual = List.of("1", "2", "3");

        assertThatCode(() ->
                CustomListAsserts.assertListSize(expected, actual)
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Generic sorting ASC")
    void assertSorting_shouldPassForSortedList() {
        List<Integer> list = List.of(1, 2, 3, 4, 5);

        assertThatCode(() ->
                CustomListAsserts.assertSorting(list)
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Generic sorting DESC")
    void assertReverseSorting_shouldPassForReverseSortedList() {
        List<Integer> list = List.of(5, 4, 3, 2, 1);

        assertThatCode(() ->
                CustomListAsserts.assertReverseSorting(list)
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Date sorting ASC with default pattern")
    void assertDateSorting_shouldPassForAscendingDates() {
        List<String> list = Arrays.asList(
                "16.12.2020 19:36",
                "17.12.2020 10:15",
                "18.12.2020 08:00"
        );

        assertThatCode(() ->
                CustomListAsserts.assertDateSorting(list)
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Date sorting DESC with default pattern")
    void assertDateReverseSorting_shouldPassForDescendingDates() {
        List<String> list = Arrays.asList(
                "18.12.2020 08:00",
                "17.12.2020 10:15",
                "16.12.2020 19:36"
        );

        assertThatCode(() ->
                CustomListAsserts.assertDateReverseSorting(list)
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Date sorting ASC with custom pattern")
    void assertDateSortingWithPattern_shouldPass() {
        List<String> list = Arrays.asList(
                "12/16/2020 10:00",
                "12/17/2020 11:00",
                "12/18/2020 12:00"
        );

        assertThatCode(() ->
                CustomListAsserts.assertDateSorting(list, "MM/dd/yyyy HH:mm")
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Date sorting DESC with custom pattern")
    void assertDateReverseSortingWithPattern_shouldPass() {
        List<String> list = Arrays.asList(
                "12/18/2020 12:00",
                "12/17/2020 11:00",
                "12/16/2020 10:00"
        );

        assertThatCode(() ->
                CustomListAsserts.assertDateReverseSorting(list, "MM/dd/yyyy HH:mm")
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Date sorting DESC for global format")
    void assertDateReverseSortingForGlobal_shouldPass() {
        List<String> list = Arrays.asList(
                "12/18/2020 12:00 AM",
                "12/17/2020 11:00 AM",
                "12/16/2020 10:00 AM"
        );

        assertThatCode(() ->
                CustomListAsserts.assertDateReverseSortingForGlobal(
                        list,
                        "MM/dd/yyyy hh:mm a"
                )
        ).doesNotThrowAnyException();
    }
}
