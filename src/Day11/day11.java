package Day11;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public class day11{
    static void main() throws IOException {
        List<String> lines = Files.readAllLines(Path.of("src/Day11/input.txt"));
        long acc = 460;

        for(String line : lines){
            String[] arr = line.split("\\s+");
            if(line.contains(">")){
                long var = Long.parseLong(arr[8]);
                if(acc > var){
                    if(arr[3].equals("+")){
                        acc += Long.parseLong(arr[4]);
                    }else{
                        acc = Long.parseLong(arr[2]) - acc;
                    }
                }
            } else if (line.contains("<")) {
                long var = Long.parseLong(arr[8]);
                if(acc < var){
                    if(arr[3].equals("+")){
                        acc += Long.parseLong(arr[4]);
                    }else{
                        acc = Long.parseLong(arr[2]) - acc;
                    }
                }
            } else{
                if(arr[3].equals("+")){
                    acc += Long.parseLong(arr[4]);
                }else{
                    acc = Long.parseLong(arr[2]) - acc;
                }
            }
        }
        System.out.println("acc = " + acc);
    }
}