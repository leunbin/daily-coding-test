import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] nodes = new ArrayList[n+1];

        for(int i = 1; i<n+1; i++){
            nodes[i] = new ArrayList<>();
        }

        int[] distance = new int[n+1];
        Arrays.fill(distance, -1);

        Queue<Integer> queue = new ArrayDeque<>();

        st = new StringTokenizer(br.readLine());

        for(int i = 0; i<k; i++){
            int server = Integer.parseInt(st.nextToken());
            distance[server] = 0;
            queue.offer(server);
        }

        for(int i = 0; i<m; i++){
            st = new StringTokenizer(br.readLine());

            int first = Integer.parseInt(st.nextToken());
            int second = Integer.parseInt(st.nextToken());

            nodes[first].add(second);
            nodes[second].add(first);
        }

        int maxTime = 0;
        int brokeCount = k;

        while(!queue.isEmpty()){
            int current = queue.poll();

            for(int next : nodes[current]){
                if(distance[next] != -1){
                    continue;
                }

                distance[next] = distance[current]+1;
                maxTime = Math.max(maxTime, distance[next]);
                brokeCount++;

                queue.offer(next);
            }
        }

        if(brokeCount == n){
            System.out.println(maxTime);
        } else {
            System.out.println(-1);
        }
    }
}