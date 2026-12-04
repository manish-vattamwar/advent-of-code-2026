package Day04;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class day4_1 {
    static void main() throws IOException {
        List<String> prints = Files.readAllLines(Path.of("src/Day04/input.txt"));
        StringBuilder sb = new StringBuilder();
        for(String s : prints){
            sb.append(s);
        }
        String s = sb.toString();
        int count = 0;
        int n = s.length();
        System.out.println(n);
        for (int len = 1; len <= n; len++) {
            char[] seen = new char[len];
            boolean ok = true;
            for (int i = 0; i < n && ok; i++) {
                char c = s.charAt(i);
                if (c == '?') continue;
                int r = i % len;
                if (seen[r] == 0) seen[r] = c;
                else if (seen[r] != c) ok = false;
            }
            if (ok) {
                count += len;
                break;
            }
        }
        System.out.println(count);
    }
}