import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int K = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[] times = new int[K];
        int minTime  = Integer.MAX_VALUE;

        st = new StringTokenizer(br.readLine());

        for(int i = 0; i<K; i++){
            times[i] = Integer.parseInt(st.nextToken());
            minTime = Math.min(minTime, times[i]);
        }

        long left = 0;
        long right = (long) minTime * M;

        while(left < right){
            long mid = left + (right - left) / 2;
            long count = 0;

            for(int time : times){
                count += mid / time;

                if(count >= M) {
                    break;
                }
            }

            if(count >= M) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(left);
    }
}
