/*
 * Copyright 2022 EPAM Systems.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package platform.qa.files;

import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class UaCyrillicStringGenerator {

  private static final String CHARSET = "абвгґдеєжзиіїйклмнопрстуфхцчшщьюя";

  private UaCyrillicStringGenerator() {
    // Utility class: prevent instantiation
  }

  /**
   * Generates a random Ukrainian Cyrillic string of the specified length.
   *
   * @param length the length of the generated string (must be >= 0)
   * @return the generated string
   * @throws IllegalArgumentException if length is negative
   */
  public static String generate(int length) {
    if (length < 0) {
      throw new IllegalArgumentException("Length must be non-negative, but was " + length);
    }

    return IntStream.range(0, length)
        .mapToObj(
            i -> {
              int index = ThreadLocalRandom.current().nextInt(CHARSET.length());
              return String.valueOf(CHARSET.charAt(index));
            })
        .collect(Collectors.joining());
  }
}
