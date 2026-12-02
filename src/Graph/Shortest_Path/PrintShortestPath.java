package Graph.Shortest_Path;

// We are using Dijkstra's Algorithm to find the shortest path .
import java.util.*;


public class PrintShortestPath {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        int e = sc.nextInt();

        int[][] edges = new int[e][3] ;

        for(int i=0;i<e;i++){
                edges[i][0] = sc.nextInt() ;
                edges[i][1] = sc.nextInt();
                edges[i][2] = sc.nextInt();
        }

        // Creating an adjacency List .

        List<List<int[]>>adj = new ArrayList<>() ;

        for(int i=0;i<v+1;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<e;i++){
            int U = edges[i][0] ;
            int V = edges[i][1] ;
            int wt = edges[i][2] ;

            adj.get(U).add(new int[]{V,wt}) ;
            adj.get(V).add(new int[]{U,wt}) ;
        }

        int source = 1 ;
        int destination = v ;

        boolean[] vis = new boolean[v+1] ;

        int INF = 100000000 ;
        int[] dist = new int[v+1] ;
        Arrays.fill(dist,INF);
        dist[source] = 0 ;

        PriorityQueue<Pair>pq = new PriorityQueue<>() ;
        pq.add(new Pair(0,source)) ;

        int[] parent = new int[v+1] ;

        for(int i=1;i<=v;i++){
            parent[i] = i ;
        }

        while(pq.size()>0){
            Pair p = pq.remove() ;
            int from = p.s ;
            int weight = p.f ;

            if(vis[from]) continue ;
            vis[from] = true ;

            for(int[] edge : adj.get(from)){
                int wt = edge[1] ;
                int to = edge[0] ;

                if(wt + weight < dist[to]){
                    dist[to] = wt + weight ;
                    pq.add(new Pair(dist[to],to));
                    parent[to] = from ;
                }
            }
        }

        if(dist[v]==INF){
            System.out.println(-1);
            return ;
        }

        List<Integer>path = new ArrayList<>() ;

        int node = destination ;

        while(parent[node]!=node){
            path.add(node) ;
            node = parent[node] ;
        }

        path.add(source) ;

        Collections.reverse(path) ;

        System.out.print(dist[destination]+ " " + path);


    }
}
