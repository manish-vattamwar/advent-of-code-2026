package Day05;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
/*
for part 2 using recursion where the base condition is that number on display cant exceed 4 digits
 */
public class day5_1 {
    static void main() throws IOException {
        String str = Files.readString(Path.of("src/Day05/input.txt"));
        int sum = 0;
        HashSet<Integer> set = new HashSet<>();// need to count distinct numbers
        String[] ops = str.split("\\s++");
        //removing the square brackets for easier logic writing.
        Arrays.setAll(ops, i -> ops[i].substring(1,ops[i].length() - 1));// can also use ternary operator if any condition wise splitting occurs.
        System.out.println(Arrays.toString(ops));
        int n = ops.length;
        solve(0,ops,set);
        for(int s:set){
            sum += s;
        }
        System.out.println("sum = " + sum);
    }
    static void solve(int num,String[] ops,HashSet<Integer> set){

        if(!set.add(num)){// adding and checking if it contains at the same time.
            return;
        }

        for(String op : ops){
            if(op.equals("bksp") && num == 0){
                return;// checking for infinite loop chat told me this.
            }
            int next = performOp(num,op);
            if(next <= 9999){
                solve(next,ops,set);
            }
        }
    }
    static int performOp(int b,String s){
        int var = 0;
        if(s.length() == 1){
            // append operation
            var = Integer.parseInt(s);
            if(b == 0){
                b = var;
            }else{
                b = b * 10 + var;
            }
        } else if (s.charAt(0) == '*') {
            // multiply operation
            var = Integer.parseInt(s.substring(1,2));
            b *= var;
        } else if (s.charAt(0) == '/') {
            // divide operation
            var = Integer.parseInt(s.substring(1,2));
            b /= var;
        } else if (s.charAt(0) == 'o') { // could've just used equals instead
            // octal operation
            b = Integer.parseInt(Integer.toOctalString(b));
        } else if (s.charAt(0) == 'b') {
            // backspace operation
            if(b<10){
                b = 0;
            }else{
                b /= 10;
            }
        }else{
            // replace operation
            int n = s.length();
            String left = s.substring(0,1);
            String right = s.substring(n-1,n);
            String str = String.valueOf(b);
            if (!left.equals(right))
                b = Integer.parseInt(str.replaceAll(left,right));
        }
        return b;
    }
}