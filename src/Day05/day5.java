package Day05;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;

/*
[9] [*9] [/2] [1->9] [oct] [bksp]
[2] [*6] [0->9] [/2] [5] [1->9] [oct] [bksp] [*7]
the first option must always be the normal numbers since other operations dont modify the initial 0,so in the outer loop always check if its just a normal append operation.
the above is a wrong assumption a replace operation must also be factored.
 */
public class day5{
    static void main() throws IOException {
        String str = Files.readString(Path.of("src/Day05/input.txt"));
        int sum = 0;
        HashSet<Integer> set = new HashSet<>();// need to count distinct numbers
        set.add(0);//doesn't make any difference
        String[] ops = str.split("\\s++");
        //removing the square brackets for easier logic writing.
        Arrays.setAll(ops,i -> ops[i].substring(1,ops[i].length() - 1));// can also use ternary operator if any condition wise splitting occurs.
        System.out.println(Arrays.toString(ops));
        int n = ops.length;

        // permutations of three operations
        for(String op1 : ops){
            if(op1.length() == 1){
                int a = Integer.parseInt(op1);
                set.add(a);
                for(String op2 : ops) {
                    int b = performOp(a,op2);
                    set.add(b);
                    for(String op3 : ops){
                        set.add(performOp(b,op3));
                    }
                }
            }if(op1.contains("->")){
                int a = performOp(0,op1);
                set.add(a);
                for(String op2 : ops) {
                    int b = performOp(a,op2);
                    set.add(b);
                    for(String op3 : ops){
                        set.add(performOp(b,op3));
                    }
                }
            }
        }
        System.out.println(set);
        for(int s : set){
            sum += s;
        }
        System.out.println("sum = " + sum);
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