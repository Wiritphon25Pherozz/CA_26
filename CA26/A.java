import java.util.Scanner;
public class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        String S = sc.next();
        int n = 1;
        char current = '0';

        for(int i = 0; i < S.length() - 1; i++) {

            current = S.charAt(i);
            if(current == S.charAt(i + 1)) {
                n++;
            } else {
                if(Character.isDigit(current)) {
                sb.append(n).append("/").append(current).append(" ");
                n = 1;
            } else {
                sb.append(n).append(current).append(" ");
                n = 1;
            }

            }
        }

        current = S.charAt(S.length() - 1);

    if(Character.isDigit(current)) {
                sb.append(n).append("/").append(current).append(" ");
            } else {
                sb.append(n).append(current).append(" ");
            }
    
            System.out.println(sb.toString().trim()); 

        sc.close();
    }
}
