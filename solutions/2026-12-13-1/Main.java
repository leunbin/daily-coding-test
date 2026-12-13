import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        int cnt = 0;

        int[] files = new int[N];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i<N; i++){
            files[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(files);

        int left = 0;
        int right = N-1;

        while(left <= right){
            if(files[left] + files[right] <= C){
                left++;
            }

            right--;
            cnt++;
        }

        System.out.println(cnt);
    }
}
