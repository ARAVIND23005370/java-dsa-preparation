package Graph;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFS {
    void BFS(int start , List<List<Integer>> graph)
    {
        boolean[] vis = new boolean[graph.size()];
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        vis[start]=true;
        while(!q.isEmpty())
        {
            int node = q.poll();
            System.out.println(node);
            for(int num :graph.get(node))
            {
                if(!vis[num])
                {
                    vis[num]=true;
                    q.add(num);
                }
            }
        }
    }
}
