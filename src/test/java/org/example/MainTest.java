package org.example;

import static org.example.Main.*;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @org.junit.jupiter.api.Test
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