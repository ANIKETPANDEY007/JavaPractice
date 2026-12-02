package Graph.Shortest_Path;

import java.util.*;

public class UndirectedGraphWithUnitWeight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int v = sc.nextInt() ;
        int e = sc.nextInt() ;
        int[][] edges = new int[e][2] ;

        for(int i=0;i<e;i++){
            for(int j=0;j<2;j++){
                edges[i][j] = sc.nextInt() ;
            }
        }

        int[] ans = shortestPath(v,e,edges) ;

        for(int ele : ans){
            System.out.print(ele+" ");
        }
    }


    public static int[] shortestPath(int v , int M , int[][] edges) {
        List<List<Integer>>adj = new ArrayList<>() ;

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>()) ;
        }

        for(int i=0;i<M;i++){
            int from = edges[i][0] ;
            int to = edges[i][1] ;
            adj.get(from).add(to) ;
            adj.get(to).add(from) ;
        }

        Queue<Integer>q = new ArrayDeque<>() ;
        int[] dist = new int[v] ;
        Arrays.fill(dist, -1) ;

        dist[0] = 0 ;
        q.add(0) ;

        while(!q.isEmpty()){
            int node = q.poll() ;

            for(int nextNode : adj.get(node)) {
                if (dist[nextNode] == -1) {
                    dist[nextNode] = 1 + dist[node];
                    q.add(nextNode) ;
                }
            }
        }
        return dist ;
    }
}
