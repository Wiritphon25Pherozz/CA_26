import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class E {
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreTokens()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            String s = next();
            return s == null ? -1 : Integer.parseInt(s);
        }
    }

    public static void main(String[] args) {
        FastReader sc = new FastReader();
        
        String qStr = sc.next();
        if (qStr == null) return;
        int q = Integer.parseInt(qStr);

        Queue<Integer> duckQueue = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < q; i++) {
            String command = sc.next();
            if (command == null) break;

            if (command.equals("IN")) {
                int x = sc.nextInt();
                duckQueue.add(x);
            } else if (command.equals("OUT")) {
                if (!duckQueue.isEmpty()) {
                    sb.append(duckQueue.poll()).append("\n");
                } else {
                    sb.append("-1\n");
                }
            }
        }
        
        System.out.print(sb.toString());
    }
}