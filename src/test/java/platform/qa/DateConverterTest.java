package platform.qa;

import static org.assertj.core.api.Assertions.assertThat;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import platform.qa.date.DateConverter;

class DateConverterTest {

  @Test
  @DisplayName("convertDateTimeByPattern: valid date string")
  void shouldConvertDateTimeByPattern() {
    String dateStr = "2022-07-05 08:52:11";
    String pattern = "yyyy-MM-dd HH:mm:ss";

    Date result = DateConverter.convertDateTimeByPattern(dateStr, pattern);

    assertThat(result).isNotNull();
    assertThat(result.getTime()).isGreaterThan(0);
  }

  @Test
  @DisplayName("convertDateTimeByPattern: invalid date string -> fallback Date returned")
  void shouldReturnFallbackDateWhenParsingFails() {
    String invalidDate = "NOT_A_DATE";
    String pattern = "yyyy-MM-dd HH:mm:ss";

    Date beforeCall = new Date();

    Date result = DateConverter.convertDateTimeByPattern(invalidDate, pattern);

    assertThat(result).isNotNull();
    // important: method returns default `new Date()` when parsing fails
    assertThat(result.getTime()).isGreaterThanOrEqualTo(beforeCall.getTime());
  }

  @Test
  @DisplayName("convertCurrentDateTimeByPattern: valid pattern")
  void shouldConvertCurrentDateTimeByPattern() throws ParseException {
    String pattern = "yyyy-MM-dd HH:mm:ss";

    Date result = DateConverter.convertCurrentDateTimeByPattern(pattern);

    SimpleDateFormat sdf = new SimpleDateFormat(pattern);
    Date expected = sdf.parse(sdf.format(new Date()));

    assertThat(result).isEqualTo(expected);
  }

  @Test
  @DisplayName("convertCurrentDateTimeByPattern: weird but valid pattern")
  void shouldHandleDifferentValidPattern() {
    String pattern = "dd.MM.yyyy";

    Date result = DateConverter.convertCurrentDateTimeByPattern(pattern);

    assertThat(result).isNotNull();
  }
}
