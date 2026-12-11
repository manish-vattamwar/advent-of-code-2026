package Day07;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class day7 {
    static void main() throws IOException {
        List<String> list = Files.readAllLines(Path.of("src/Day07/input.txt"));
        HashMap<String,String> map = new HashMap<>();
        for(String l : list){
            String key = l.substring(0,l.indexOf(" "));

            map.put(key,l);
        }
        int[] coords = findCoords("SHOVEL",map);

        System.out.println(Arrays.toString(coords));
    }
    static int[] findCoords(String target,HashMap<String,String> map){
        String line = map.get(target);
        int[] arr = new int[2];
        String[] words = line.split("[,\\s]+");
        if(line.contains("between")){
            int[] x = findCoords(words[3],map);
            int[] y = findCoords(words[5],map);
            arr[0] = (x[0] + y[0])/2;
            arr[1] = (x[1] + y[1])/2;
        }else if (line.contains("from")){
            int[] start = findCoords(words[5],map);
            arr[0] = start[0] + Integer.parseInt(words[2]);
            arr[1] = start[1] + Integer.parseInt(words[3]);
        }else{
            arr[0] = Integer.parseInt(words[3]);
            arr[1] = Integer.parseInt(words[4]);
        }
        return arr;
    }
}