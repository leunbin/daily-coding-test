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
        PriorityQueue<Integer> servers = new PriorityQueue<>();

        for(int i = 0; i<N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());

            tasks.add(new Task(start, end));
        }

        Task init = tasks.poll();
        servers.add(init.end);

        while (!tasks.isEmpty()){
            Task now = tasks.poll();

            if(!servers.isEmpty() && servers.peek() <= now.start){
                servers.poll();
            }

            servers.offer(now.end);
        }
        System.out.println(servers.size());
    }
}
