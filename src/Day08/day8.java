package Day08;
/*
Seed: wfcvhqpj
Password start: 1673
Password length: 16
 */
public class day8 {
    static void main() {
        String seed = "abcde";
        int start = 60;
        int len = 8;
        
        int i = 1;
        StringBuilder sb = new StringBuilder(seed);
        while(sb.length() <= (start+len)){
            // start at i and take up i elements to copy and reverse and paste.
            String temp = sb.substring(i-1,i+i-1);
            StringBuilder tb = new StringBuilder(temp);
            sb.append(tb.reverse());
            i++;
        }
        System.out.println("password = " + sb.substring(start - 1,start+len-1));
    }
}