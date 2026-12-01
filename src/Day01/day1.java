package Day01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class day1 {
    static void main(String[] args) throws IOException {
        List<String> list = Files.readAllLines(Path.of("src/Day01/input.txt"));
        HashMap<Integer,Integer> map = new HashMap<>();

        // using a hashmap to keep track of the frequencies
        for(String num : list){
            int i = Integer.parseInt(num);
            map.put(i,map.getOrDefault(i,0)+1);
        }

        // use a comparator to sort the map based on values then retrieve
        Map<Integer,Integer> map1 = sortByValues(map);
        int n = map1.size();
        List<Integer> res = new ArrayList<>(map1.keySet());

        // part 1 of the puzzle.
        int prod = res.getLast() * res.get(n - 2) * res.get(n - 3);
        System.out.println("prod = " + prod);

        // part 2 of the puzzle.
        int prod1 = res.getFirst() * res.get(1) * res.get(2);
        System.out.println("prod1 = " + prod1);
    }

    static Map<Integer,Integer> sortByValues(Map<Integer,Integer> map){
        List<Map.Entry<Integer,Integer>> list = new LinkedList<>(map.entrySet());
        list.sort((o1, o2) -> o1.getValue().compareTo(o2.getValue()));
        Map<Integer,Integer> res = new LinkedHashMap<>();
        for(Map.Entry<Integer,Integer> li : list){
            res.put(li.getKey(), li.getValue());
        }
        return res;
    }
}
