package org.example;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;

public class Main {
    static void main() throws IOException {

        var input = Files.readString(new File("src/main/resources/day1.txt").toPath());
        IO.println(dayOnePart1(input));
        IO.println(dayOnePart2(input));

        return;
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
