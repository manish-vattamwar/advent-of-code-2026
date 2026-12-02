package Day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
/*
    start at 'r' and find the farthest destination.
 */
public class day2_2 {
    static void main() throws IOException {
        String input = Files.readString(Path.of("src/Day02/input.txt"));
        int n = 6;
        String colours = "roygbv";
        int dist = 0;
        int[] freq = new int[6];

        for(char ch : input.toCharArray()){
            freq[colours.indexOf(ch)]++; // to keep track of the remaining colours
        }

        int pointer = 0;
        int reached = 0; // we need to reach all the colours
        while (reached < input.length()){
            // go from pointer to backwards if at y go to y-o-r-v-b-g
            boolean found = false; // if we find a destination colour dont need the second loop since first gives the maximum.
            for(int i = pointer;i>=0;i--){
                if(freq[i] > 0){
                    dist += (6 - (pointer - i));
                    freq[i]--;
                    pointer = i; // change the pointer to the destination u have chosen
                    found = true;
                    break;
                }
            }
            if(!found){
                for(int i = n-1;i>pointer;i--){
                    if(freq[i] > 0){
                        dist += i - pointer;
                        freq[i]--;
                        pointer = i;
                        break;
                    }
                }
            }
            reached++;
        }
        System.out.println("dist = " + dist);
    }
}