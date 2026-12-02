package Day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
/*
     the sequence that robot follows is roygbv
     robot starts at red at first
 */
public class day2{
    static void main() throws IOException {
        String input = Files.readString(Path.of("src/Day02/input.txt"));
        int n = 6;
        String colours = "roygbv";
        int pointer = 0;// start at red
        int dist = 0;
        for(char ch : input.toCharArray()){
            if(ch == colours.charAt(pointer)){
                dist += 6;
            }else if (colours.indexOf(ch) > pointer){
                dist += colours.indexOf(ch) - pointer;
            }else{
                dist += (n - pointer - 1) + (colours.indexOf(ch) + 1);// distance of pointer to 'v' then distance of ch from 'r'.
            }
            pointer = colours.indexOf(ch);// change the pointer to the new destination.
        }
        System.out.println("dist = " + dist);
    }
}