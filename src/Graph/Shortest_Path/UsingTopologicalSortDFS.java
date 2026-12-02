package Graph.Shortest_Path;

import java.util.*;

// Time Complexity: O(V+E), where V and E are the numbers of vertices and directed edges; topological DFS and relaxation process each vertex and edge once.
// Space Complexity: O(V+E), where the adjacency list stores V vertices and E edges, while the visited, stack, recursion, and distance storage require O(V) space.

// We need to find the shortest path from the source node 0 to all other vertices in a weighted Directed Acyclic Graph .
// Because there are no cycles , we didn't need Priority as in dijsktra's Algorithm or multiple passes as like Bellman's Ford Algorithm .
// Instead , we can find in strictly O(V+E) time complexity using topological sort .


// Why Topological Sort Works Here ?
// Ans -> In topologiacal ordering , if there is a directed edge u->v , vertex u always appears before v , This gives us huge advantage during relaxation .
// When we reach any vertex node every single predecessor that could possibly lead into node has been already been processed and relaxed .
// Beacause there are no back edges or cycles , dist[node] is already finalized and will never decrease again - so we can safely relax all the node's outgoing edges in one sweep .

public class UsingTopologicalSortDFS {
    public static int[] shortestPath(int v , int e , int[][] edges){

        // Step 1 :- Build a weighted adjacency list from the edge list, storing every destination vertex with the corresponding edge weight
        List<List<int[]>> adj = new ArrayList<>() ;

        for(int node = 0 ; node < v; node++){
            adj.add(new ArrayList<>()) ;
        }

        for(int[] edge : edges){
            int from = edge[0] ;
            int to = edge[1] ;
            int weigth = edge[2] ;
            adj.get(from).add(new int[] {to,weigth}) ;
        }

        int[] visited = new int[v] ;

        // Topological stack ensures that every predecessor is processed before the corresponding dependent vertex .
        Stack<Integer>topo = new Stack<>() ;

        // Run DFS from every component to cover all vertices .

        for(int node = 0 ; node < v ; node++){
            if(visited[node]==0) dfs(node , adj , visited , topo) ;
        }

        int INF = 100000000 ;

        int[] dist = new int[v] ;
        Arrays.fill(dist,INF);

        // Mark source vertex distance = 0 .
        dist[0] = 0 ;

        // Relax edge using topological order .
        while(!topo.isEmpty()){
            int node = topo.pop();

            // Skip the vertices unreachible from the source .
            if(dist[node]==INF){
                continue ;
            }

            // Improve distance of outgoing neighbors
            for(int[] edge : adj.get(node)){
                int nextNode = edge[0] ;
                int weight = edge[1] ;

                if(dist[node] + weight < dist[nextNode]){
                    dist[nextNode] = dist[node] + weight ;
                }
            }
        }

        // Convert unreachable vertices from INF to -1 .
        for(int node = 0 ; node < v ; node++){
            if(dist[node]==INF) dist[node] = -1 ;
        }

        return dist ;

    }

    private static void dfs(int node, List<List<int[]>> adj, int[] visited, Stack<Integer> topo) {
        // Mark current node visited .
        visited[node] = 1 ;

        // Visit every outgoing neighbour
        for(int[] edge : adj.get(node)){
            int nextNode = edge[0] ;
            if(visited[nextNode]==0){
                dfs(nextNode,adj,visited,topo) ;
            }
        }
        // Push after decendents to create topological order .
        topo.push(node) ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int v = sc.nextInt();
        int e = sc.nextInt();
        int[][] edges = new int[e][3] ;

        for(int i=0;i<e;i++){
            for(int j=0 ; j<3 ; j++){
                edges[i][j] = sc.nextInt();
            }
        }

        int[] ans = shortestPath(v,e,edges) ;
        for(int i = 0; i < ans.length; i++){
            System.out.print(ans[i]+" ") ;
        }

    }
}
