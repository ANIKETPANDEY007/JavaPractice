package Segment_Tree;

import java.util.Scanner;

public class RangeUpdateQuery_LazyPropagation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        System.out.println("Enter the size of the array :");
        int n = sc.nextInt();
        int[] nums = new int[n] ;
        System.out.println("Enter the elements of the array :- ");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println("Enter the size of the Update query :- ");
        int uq = sc.nextInt();
        System.out.println("Enter the size of the query :- ");
        int q = sc.nextInt();
        int[][] updateQueries = new int[uq][3] ;
        int[][] queries = new int[q][2] ;
        System.out.println("Enter the query for the sum :");
        for (int i = 0; i < q; i++) {
            queries[i][0] = sc.nextInt();
            queries[i][1] = sc.nextInt();
        }
        System.out.println("Enter the query(following the order start , end , val ) :");
        for (int i = 0; i < uq; i++) {
            updateQueries[i][0] = sc.nextInt();
            updateQueries[i][1] = sc.nextInt();
            updateQueries[i][2] = sc.nextInt();
        }
        int[] segmentTree = new int[4*n] ;
        int[] lazy = new int[4*n] ;

        buildSegmentTree(0,0,n-1,segmentTree,nums) ;
        for (int i = 0; i < q; i++) {
            int start = queries[i][0] ;
            int end = queries[i][1] ;
            int sum = query(start,end,0,0,n-1,segmentTree,lazy) ;
            System.out.println(sum + " ");
        }
        System.out.println();

        for (int i = 0; i < uq; i++) {
            int start = updateQueries[i][0] ;
            int end = updateQueries[i][1] ;
            int value = updateQueries[i][2] ;
            updateRange(start,end,0,0,n-1,value,segmentTree,lazy) ;
        }
        for (int i = 0; i < q; i++) {
            int start = queries[i][0] ;
            int end = queries[i][1] ;
            int sum = query(start,end,0,0,n-1,segmentTree,lazy) ;

            System.out.println(sum + " ");
        }

    }

    private static int query(int start, int end, int index, int left, int right, int[] segmentTree , int[] lazy) {
        if(lazy[index]!=0){
            segmentTree[index] += (right - left + 1)*lazy[index] ;

            if(left != right){
                lazy[2*index+1] += lazy[index] ;
                lazy[2*index+2] += lazy[index] ;
            }
            lazy[index] = 0 ;
        }
        if(left > end || right < start)
            return 0 ;
        else if(left >= start && right <= end)
            return segmentTree[index] ;

        int mid = left + (right - left)/2 ;

        return query(start , end , 2*index+1,left ,mid,segmentTree,lazy) + query(start,end,2*index+2,mid+1,right,segmentTree,lazy);
    }

    private static void updateRange(int start, int end, int index, int left, int right, int value, int[] segmentTree, int[] lazy) {
        if(lazy[index]!=0){
            segmentTree[index] += (right - left + 1)*lazy[index] ;
            if(left != right){
                lazy[2*index+1] += lazy[index];
                lazy[2*index+2] += lazy[index];
            }
            lazy[index] = 0 ;
        }
        if(right < start || left > end )
            return ;
        if(start <= left && end >= right){
            segmentTree[index] +=  (right - left + 1)*value ;

            if(left != right){
                lazy[2*index+1] += value ;
                lazy[2*index+2] += value ;
            }
            return;
        }
        int mid = left + (right - left )/2 ;

        updateRange(start,end,2*index+1,left,mid,value,segmentTree,lazy);
        updateRange(start,end,2*index+2,mid+1,right,value,segmentTree,lazy);

        segmentTree[index] = segmentTree[2*index+1] + segmentTree[2*index+2] ;
    }

    private static void buildSegmentTree(int index, int left, int right, int[] segmentTree , int[] nums) {
        if(left == right){
            segmentTree[index] = nums[left] ;
            return ;
        }
        int mid = left + (right - left )/2 ;
        buildSegmentTree(2*index+1,left,mid,segmentTree,nums);
        buildSegmentTree(2*index+2,mid+1,right,segmentTree,nums);
        segmentTree[index] = segmentTree[2*index+1] + segmentTree[2*index+2] ;
    }
}
