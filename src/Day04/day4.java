package Day04;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
/*
rgbrgbrgbr
?rv
o??v???y
??bg?v??
??b?????
???
 */
public class day4 {
    public static void main(String[] args) throws IOException {
        List<String> prints = Files.readAllLines(Path.of("src/Day04/input.txt"));

        int count = 0;
        for (String s : prints) {
            int n = s.length();
            if (s.matches("(.)\\1*")) {
                count++;
                continue;
            }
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
        }
        System.out.println("count = " + count);
    }
}