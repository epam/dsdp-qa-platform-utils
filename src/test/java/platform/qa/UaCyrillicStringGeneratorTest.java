/*
 * Copyright 2022 EPAM Systems.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package platform.qa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import platform.qa.files.UaCyrillicStringGenerator;

import org.junit.jupiter.api.Test;

public class UaCyrillicStringGeneratorTest {

    @Test
    void generateShouldReturnCorrectLength() {
        int length = 10;
        String result = UaCyrillicStringGenerator.generate(length);

        assertNotNull(result, "Generated string should not be null");
        assertEquals(length, result.length(), "Generated string length should match requested length");
    }

    @Test
    void generateShouldReturnEmptyStringForZeroLength() {
        String result = UaCyrillicStringGenerator.generate(0);
        assertNotNull(result, "Generated string should not be null");
        assertEquals("", result, "Generated string should be empty for length 0");
    }

    @Test
    void generateShouldThrowExceptionForNegativeLength() {
        assertThrows(IllegalArgumentException.class, () -> UaCyrillicStringGenerator.generate(-5),
                "Negative length should throw IllegalArgumentException");
    }

    @Test
    void generateShouldProduceRandomResults() {
        String first = UaCyrillicStringGenerator.generate(20);
        String second = UaCyrillicStringGenerator.generate(20);

        // They might be equal by chance, but probability is astronomically low
        assertNotEquals(first, second, "Two consecutive generated strings should not usually be the same");
    }
}
