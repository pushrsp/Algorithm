import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {

    static int N;

    public static void main(String[] args) throws Exception {
        final BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());

        long gte = Long.MIN_VALUE, lte = Long.MAX_VALUE;
        for (int n = 0; n < N; n++) {
            st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());
            long c = Long.parseLong(st.nextToken());
            long r = c - b; // a*x <= r

            if (a > 0) {
                lte = Math.min(lte, Math.floorDiv(r, a));
            } else {
                gte = Math.max(gte, -Math.floorDiv(r, -a));
            }
        }

        if (gte == Long.MIN_VALUE || lte == Long.MAX_VALUE) {
            bw.write(String.valueOf(-1) + '\n');
        } else if (gte > lte) {
            bw.write(String.valueOf(0) + '\n');
        } else {
            bw.write(String.valueOf(lte - gte + 1) + '\n');
        }

        bw.close();
        br.close();
    }
}
