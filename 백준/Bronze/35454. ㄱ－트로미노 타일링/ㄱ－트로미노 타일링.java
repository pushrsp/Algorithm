import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {

    static int T, N;

    public static void main(String[] args) throws Exception {
        final BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        long[] dp = new long[101];
        dp[3] = 2;

        for (int i = 6; i < 100; i += 3) {
            dp[i] = dp[i - 3] * 2L;
        }

        T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            N = Integer.parseInt(br.readLine());
            bw.write(String.valueOf(dp[N]) + '\n');
        }

        bw.close();
        br.close();
    }
}

