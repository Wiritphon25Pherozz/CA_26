import java.util.Scanner;
import java.util.Arrays;
public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int M = sc.nextInt();
        int N = sc.nextInt();
        int Sum = 0;
        int n = 0;
        int[] Nw = new int[N];

        for(int i = 0; i < N; i++) {
            Nw[i] = sc.nextInt();
        }
        Arrays.sort(Nw);

        for(int i = 0; i < N; i++) {
            if(Sum + Nw[i] <= M) {
                Sum += Nw[i];
                n++;
            } else {
                break;
            }
        }

        System.out.println(n);
        sc.close();
    }
}
