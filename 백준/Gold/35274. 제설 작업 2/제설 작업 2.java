import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    private static long N, M, L;
    private static long[] A = new long[100_001];

    private static boolean go(long target) {
        final long[] c = Arrays.copyOf(A, A.length + 1);
        long m = 0, t = target;
        for (int i = 1; i <= N; i++) {
            if (c[i] == 0) {
                continue;
            }

            if (c[i] <= t) {
                t -= c[i];
                m++;
            } else {
                long a = c[i] - t;
                long full = a / target;
                long rem = a % target;
                if (rem == 0) {
                    m += full + 1;
                    t = 0;
                } else {
                    m += full + 1 + 1;
                    t = target - rem;
                }
            }

            c[i] = 0;

            if (m > M) {
                return false;
            }

            if (t > 0) {
                for (int j = i + 1; j < i + L && j <= N; j++) {
                    if (c[j] >= t) {
                        c[j] -= t;
                        t = 0;
                    } else {
                        t -= c[j];
                        c[j] = 0;
                    }
                    if (c[j] != 0 || t == 0) {
                        break;
                    }
                }
            }

            t = target;
        }
        return m <= M;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Long.parseLong(st.nextToken());
        M = Long.parseLong(st.nextToken());
        L = Long.parseLong(st.nextToken());

        st = new StringTokenizer(br.readLine());

        for (int i = 1; i <= N; i++) {
            A[i] = Long.parseLong(st.nextToken());
        }

        long left = 1, right = (long) 1e15, ret = Long.MAX_VALUE;
        while (left <= right) {
            long mid = (left + right) / 2;
            if (go(mid)) {
                right = mid - 1;
                ret = mid;
            } else {
                left = mid + 1;
            }
        }

        if (ret == Long.MAX_VALUE) {
            bw.write(String.valueOf(-1) + '\n');
        } else {
            bw.write(String.valueOf(ret) + '\n');
        }

        br.close();
        bw.close();
    }
}