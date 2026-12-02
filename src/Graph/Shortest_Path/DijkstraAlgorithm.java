package Graph.Shortest_Path;

// Question -> Given an undirected weighted graph with V vertices numbered from 0 to V - 1, an edge list,
// and a source vertex, find the shortest distance from source to every vertex.
// Every edge appears as [u, v, weight] and every weight is non-negative. Return -1 for each vertex unreachable from source.


import java.util.*;

// We are using a adjacency list here .

// Dijkstra’s algorithm finds shortest paths from the starting node to all nodes of
//the graph, like the Bellman–Ford algorithm. The benefit of Dijsktra’s algorithm
//is that it is more efficient and can be used for processing large graphs. However,
//the algorithm requires that there are no negative weight edges in the graph.
//Like the Bellman–Ford algorithm, Dijkstra’s algorithm maintains distances
//to the nodes and reduces them during the search. Dijkstra’s algorithm is efficient,
//because it only processes each edge in the graph once, using the fact that there
//are no negative edges.

// Smallest distance from source to other node .

class Pair implements Comparable<Pair>{
    int f , s ;
    Pair(int f , int s){
        this.f = f ; // distance .
        this.s = s ; // node .
    }
    public int compareTo(Pair p){
        if(this.f==p.f) return Integer.compare(this.s,p.s) ;
        return Integer.compare(this.f , p.f) ;
    }
}
public class DijkstraAlgorithm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int v = sc.nextInt() ;
        int source = sc.nextInt() ;
        int e = sc.nextInt() ;

        List<int[]>edges = new ArrayList<>() ;

        for (int i = 0; i < e; i++) {
            edges.add(new int[3]) ;
        }

        for (int i = 0; i < e; i++) {
            edges.get(i)[0] = sc.nextInt() ;
            edges.get(i)[1] = sc.nextInt() ;
            edges.get(i)[2] = sc.nextInt() ;
        }

        List<List<int[]>>adj = new ArrayList<>() ;

        for(int i=0; i<v; i++){
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];
            int weight = edge[2];

            adj.get(a).add(new int[]{b, weight});
            adj.get(b).add(new int[]{a, weight});
        }


        int INF = 100000000 ;

        int[] dist = new int[v] ;
        Arrays.fill(dist,INF) ;

        boolean vis[] = new boolean[v] ;

        PriorityQueue<Pair>pq = new PriorityQueue<>() ;
        pq.add(new Pair(0,source)) ;
        dist[source] = 0 ;

        while(pq.size()>0){
            Pair p = pq.remove() ;
            int d = p.f ;
            int node = p.s ;

            if(vis[node]) continue ;
            vis[node] = true ;

            for(int[] edge : adj.get(node)){
                int to = edge[0] ;
                int wt = edge[1] ;
                if(d + wt < dist[to]){
                    dist[to] = d + wt ;
                    pq.add(new Pair(dist[to],to)) ;
                }
            }
        }

        for(int i=0;i<v;i++){
            if(dist[i]==INF){
                System.out.print(-1 + " ");
            }else{
                System.out.print(dist[i]+" ");
            }

        }
    }
}
