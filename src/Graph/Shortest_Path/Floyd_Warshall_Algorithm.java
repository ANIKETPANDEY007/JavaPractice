package Graph.Shortest_Path;

import java.util.*;

// We are using a mtrix here .

public class Floyd_Warshall_Algorithm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        int[][] matrix = new int[v][v] ;

        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        int INF = 100000000 ;

        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                if(matrix[i][j]==-1) matrix[i][j] = INF;
            }
        }

        for(int k=0;k<v;k++){
            for(int i=0;i<v;i++){
                for(int j=0;j<v;j++){
                    matrix[i][j] = Math.min(matrix[i][j],matrix[i][k] + matrix[k][j]) ;
                }
            }
        }

        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                if(matrix[i][j]==-1) matrix[i][j] = -1 ;
            }
        }
        System.out.println();

        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

    }
}
