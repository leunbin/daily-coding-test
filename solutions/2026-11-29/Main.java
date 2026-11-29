import java.io.*;
import java.util.*;

public class Main {
    static int n;
    static int count;
    static boolean[] visited;
    static boolean[][] blocked;

    static void backtrack(int depth, int last){
        if(depth == n) {
            count += 1;
            return;
        }

        for(int next = 1; next <=n; next++){
            if(visited[next] || blocked[last][next]){
                continue;
            }

            visited[next] = true;
            backtrack(depth+1, next);
            visited[next] = false;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        visited = new boolean[n+1];
        blocked = new boolean[n+1][n+1];

        for(int i = 0; i<m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            blocked[a][b] = true;
            blocked[b][a] = true;
        }

        backtrack(0, 0);
        System.out.println(count);
    }
}
