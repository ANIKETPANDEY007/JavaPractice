package Graph.Shortest_Path;

import java.util.*;

public class UsingTopologicalSortBFS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int v = sc.nextInt() ;
        int e = sc.nextInt() ;
        int[][] edges = new int[e][3] ;

        for(int i=0;i<e;i++){
            for(int j=0;j<3;j++){
                edges[i][j] = sc.nextInt() ;
            }
        }

        int[] ans = sortestPath(v,e,edges) ;

        for(int ele : ans){
            System.out.print(ele+" ");
        }
    }


    public static int[] sortestPath(int v, int e, int[][] edges) {

        List<List<int[]>>adj = new ArrayList<>() ;

        for(int i=0;i<v;i++){
            adj.add(new ArrayList<>()) ;
        }
        int[] indegree = new int[v] ;

        for(int[] edge : edges){
            int from = edge[0] ;
            int to = edge[1] ;
            int weight = edge[2] ;

            adj.get(from).add(new int[]{to,weight}) ;
            indegree[to]++ ;
        }
        Queue<Integer> q = new ArrayDeque<>() ;

        for(int i=0;i<v;i++){
            if(indegree[i]==0) q.add(i) ;
        }

        List<Integer>topo = new ArrayList<>() ;

        while(!q.isEmpty()){
            int node = q.poll() ;
            topo.add(node) ;

            for(int[] edge : adj.get(node)){
                int nextNode = edge[0] ;
                indegree[nextNode]-- ;

                // We will push the all the neighbours who has not a dependency .
                if(indegree[nextNode]==0){
                    q.offer(nextNode) ;
                }
            }
        }

        int INF = 100000000 ;
        int[] dist = new int[v] ;
        Arrays.fill(dist,INF) ;

        dist[0] = 0 ;

        for(int node : topo){

            // Unreachable nodes .
            if(dist[node]==INF)
                continue ;

            for(int[] edge : adj.get(node)){
                int nextNode = edge[0] ;
                int weight = edge[1] ;

                if(weight + dist[node] < dist[nextNode]){
                    dist[nextNode] = weight + dist[node] ;
                }
            }
        }

        for(int i=0;i<v;i++){
            if(dist[i] == INF) dist[i] = -1 ;
        }

        return dist ;

    }
}
