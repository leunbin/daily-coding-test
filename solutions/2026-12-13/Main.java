import java.io.*;
import java.util.*;

class Task{
    int start;
    int end;

    Task(int start, int end){
        this.start = start;
        this.end = end;
    }
}

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        PriorityQueue<Task> tasks = new PriorityQueue<>((a,b) -> a.start - b.start);
        ArrayList<Integer> servers = new ArrayList<>();

        for(int i = 0; i<N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());

            tasks.add(new Task(start, end));
        }

        Task init = tasks.poll();
        servers.add(init.end);

        outer:
        while (!tasks.isEmpty()){
            Task now = tasks.poll();

            for(int i = 0; i<servers.size(); i++){
                int server = servers.get(i);

                if(server <= now.start){
                    servers.set(i, now.end);
                    break outer;
                }
            }

            servers.add(now.end);
        }
        System.out.println(servers.size());
    }
}
