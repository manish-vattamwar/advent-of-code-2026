package Day03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class day3{
    static void main() throws IOException {
        List<String> lines = Files.readAllLines(Path.of("src/Day03/input.txt"));
        int n = lines.size();
        int m = lines.getFirst().length();
        char[][] mat = new char[n][m];

        int idx = 0;
        for(String line : lines){
            mat[idx++] = line.toCharArray();
        }

        int count = 0;
        // just axis based coounting
//        for(int i = 0;i<n;i++){
//            for(int j = 0;j<m;j++){
//                if(mat[i][j] == '#'){
//                    for(int k = 1;j+k<m;k++){
//                        if(i+k < n && mat[i][j+k] == '#' && mat[i+k][j] == '#' && mat[i+k][j+k] == '#'){
//                            count++;
//                        }
//                    }
//                }
//            }
//        }
        List<int[]> coords = new ArrayList<>();
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(mat[i][j] == '#'){
                    coords.add(new int[]{i,j});
                }
            }
        }
        for(int[] p1 : coords){
            for(int[] p2 : coords){
                int x = p2[0] - p1[0];
                int y = p2[1] - p1[1];
                if(x > 0 && y >=0){
                    if(check(mat,p2[0]-y,p2[1]+x) && check(mat,p1[0]-y,p1[1]+x)){
                        count++;
                    }
                }
            }
        }
        System.out.println("count = " + count);
    }
    static boolean check(char[][] mat,int row,int col){
        return row < mat.length && row >= 0 && col < mat[0].length && col >= 0 && mat[row][col] == '#';
    }
}