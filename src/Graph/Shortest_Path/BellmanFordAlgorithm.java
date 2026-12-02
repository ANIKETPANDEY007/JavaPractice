package Graph.Shortest_Path;

// The Bellman–Ford algorithm finds shortest paths from a starting node to all
//nodes of the graph. The algorithm can process all kinds of graphs, provided that
//the graph does not contain a cycle with negative length. If the graph contains a
//negative cycle, the algorithm can detect this.
//The algorithm keeps track of distances from the starting node to all nodes
//of the graph. Initially, the distance to the starting node is 0 and the distance to
//all other nodes in infinite. The algorithm reduces the distances by finding edges
//that shorten the paths until it is not possible to reduce any distance.


// Question -> Given a directed weighted graph with V vertices numbered from 0 to V-1,
// an edge list containing entries [from,to,weight], and a source vertex,
// compute the shortest distance from the source to every vertex.
//Negative edge weights are allowed. Store 100000000 for every unreachable vertex.
// Return [-1] when a negative-weight cycle is reachable from the source
// because finite shortest distances do not exist for the affected graph.

// No need to create the adjacency list in the Bellman Ford Algorithm .

import java.util.*;

public class BellmanFordAlgorithm {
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


        int INF = 100000000 ;

        int[] dist = new int[v] ;
        Arrays.fill(dist,INF) ;

        dist[source] = 0 ;

        for(int i=0;i<v-1;i++){
            for(int[] edge : edges){
                int from = edge[0] ;
                int to = edge[1] ;
                int wt = edge[2] ;
                if(dist[from] != INF && dist[from] + wt < dist[to]){
                    dist[to] = dist[from] + wt;
                }
            }
        }

        for(int[] edge : edges){
            int from = edge[0] ;
            int to = edge[1] ;
            int wt = edge[2] ;
            if(dist[from] != INF && dist[to] > dist[from] + wt){
                System.out.println(-1);
                return ;
            }
        }

        for (int i = 0; i < v; i++) {
            System.out.print(dist[i] + " ");
        }

        return ;
    }
}
