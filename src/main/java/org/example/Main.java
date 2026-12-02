package org.example;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;

public class Main {
    static void main() throws IOException {

        var input = Files.readString(new File("src/main/resources/day2.txt").toPath());
        IO.println(dayTwoPart1(input));
        IO.println(dayTwoPart2(input));

        return;
    }


    static long dayTwoPart1(String input) {

        int totalDistance = 0;
        for (var command : input.toCharArray()) {
            int next;
            switch(command) {
                case 'r' -> next = 0;
                case 'o' -> next = 1;
                case 'y' -> next = 2;
                case 'g' -> next = 3;
                case 'b' -> next = 4;
                case 'v' -> next = 5;
                default -> next = 0;
            }

            var current = totalDistance % 6;
            if (current < next) {
                totalDistance += next - current;
            } else {
                totalDistance += next + (6 - current);
            }
        }

        return totalDistance;
    }

    static long dayTwoPart2(String input) {

        // What im thinking is the list has to be sorted to
        // rrrrr...vvvvvv...bbbbb...gggggg....yyyyyy.....ooooo
        // if any is missing it should still be best to pick
        // in this order

        var countMap = new HashMap<Character, Integer>();
        for (var command : input.toCharArray()) {
            countMap.put(command, countMap.getOrDefault(command, 0) + 1);
        }

        var newInput = new StringBuilder();

        newInput.repeat("r", countMap.getOrDefault('r', 0));
        newInput.repeat("v", countMap.getOrDefault('v', 0));
        newInput.repeat("b", countMap.getOrDefault('b', 0));
        newInput.repeat("g", countMap.getOrDefault('g', 0));
        newInput.repeat("y", countMap.getOrDefault('y', 0));
        newInput.repeat("o", countMap.getOrDefault('o', 0));

        return dayTwoPart1(newInput.toString());
    }


    static long dayOnePart1(String input) {
        var ids = input.split("\\R");
        var idMap = new HashMap<String, Long>();
        for (var id : ids) {
            if (idMap.containsKey(id)) {
                idMap.put(id, idMap.get(id) + 1L);
            } else {
                idMap.put(id, 1L);
            }
        }

        record Pair(String id, long count) {}
        var idCountList = new ArrayList<Pair>();
        for (var id : idMap.keySet()) {
            idCountList.add(new Pair(id, idMap.get(id)));
        }

        idCountList.sort(Comparator.comparingLong(p -> p.count));

        var last = idCountList.size();
        var first = Long.parseLong(idCountList.get(last - 1).id);
        var second = Long.parseLong(idCountList.get(last - 2).id);
        var third = Long.parseLong(idCountList.get(last - 3).id);

        return first * second * third;
    }

    static long dayOnePart2(String input) {
        var ids = input.split("\\R");
        var idMap = new HashMap<String, Long>();
        for (var id : ids) {
            if (idMap.containsKey(id)) {
                idMap.put(id, idMap.get(id) + 1L);
            } else {
                idMap.put(id, 1L);
            }
        }

        record Pair(String id, long count) {}
        var idCountList = new ArrayList<Pair>();
        for (var id : idMap.keySet()) {
            idCountList.add(new Pair(id, idMap.get(id)));
        }

        idCountList.sort(Comparator.comparingLong(p -> p.count));

        var first = Long.parseLong(idCountList.get(0).id);
        var second = Long.parseLong(idCountList.get(1).id);
        var third = Long.parseLong(idCountList.get(2).id);

        return first * second * third;
    }
}
