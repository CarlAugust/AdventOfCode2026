package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.example.Main.*;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @ParameterizedTest
    @CsvSource({
            "roygbv, 11",
            "vbgyor, 30",
            "vvvvvv, 35"

    })
    void dayTwoPart1Test(String input, long expected) {
        assertEquals(expected, dayTwoPart1(input));
    }

    @ParameterizedTest
    @CsvSource({
            "vrvbvg, 33",
            "groovyyoyo, 55",
            "roygbvroygbvroygbv, 103"

    })
    void dayTwoPart2Test(String input, long expected) {
        assertEquals(expected, dayTwoPart2(input));
    }

    @Test
    void dayOneTest() {
        String input = "57\n" +
                "57\n" +
                "55\n" +
                "57\n" +
                "76\n" +
                "78\n" +
                "57\n" +
                "45\n" +
                "43\n" +
                "78\n" +
                "43\n" +
                "76\n" +
                "43\n" +
                "78\n" +
                "57\n" +
                "45\n" +
                "57\n" +
                "76\n" +
                "43\n" +
                "43\n" +
                "76";

        long expected = 186276;
        long actual = dayOnePart1(input);
        assertEquals(expected, actual);

        expected = 193050;
        actual = dayOnePart2(input);
        assertEquals(expected, actual);
    }
}