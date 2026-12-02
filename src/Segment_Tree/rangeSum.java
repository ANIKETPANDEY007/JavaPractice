package Segment_Tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class rangeSum {
    public static void buildTree(int index , int left , int right , int[] segmentTree , int[] nums){
        if(left == right){
            segmentTree[index] = nums[left] ;
            return;
        }
        int mid = left + (right - left )/2 ;
        // Left Branch .
        buildTree(2*index+1,left , mid , segmentTree , nums);
        // Right Branch
        buildTree(2*index+2,mid+1,right,segmentTree,nums);
        segmentTree[index] = segmentTree[2*index+1]+segmentTree[2*index+2] ;
    }
    // It will Update the particular Index . Not the range .
    public static void updateSegTree(int index , int value ,int idx , int left , int right ,int[] segmentTree){
        if(left == right ){
            segmentTree[idx] = value ;
            return ;
        }
        int mid = left + (right - left)/2 ;
        if(index <= mid) // Left Child
            updateSegTree(index,value ,2*idx+1 ,left,mid,segmentTree);
        else
            updateSegTree(index,value,2*idx+2,mid+1,right,segmentTree);
    }

    private static int query(int start, int end, int index, int left, int right, int[] segmentTree) {
        if(left > end || right < start)
            return 0 ;
        else if(left >= start && right <= end)
            return segmentTree[index] ;

        int mid = left + (right - left)/2 ;

        return query(start , end , 2*index+1,left ,mid,segmentTree) + query(start,end,2*index+2,mid+1,right,segmentTree);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;
        System.out.println("Enter the size of the nums :- ");
        int n = sc.nextInt() ;
        System.out.println("Enter the array :-");
        int[] nums = new int[n] ;
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        System.out.println("Enter the size of the query :- ");
        int q = sc.nextInt() ;
        int[][] query = new int[q][2] ;
        System.out.println("Enter the query :- ");
        for (int i = 0; i < q; i++) {
            for(int j=0;j<2;j++){
                query[i][j] = sc.nextInt() ;
            }
        }

        int[] segmentTree = new int[4*n] ;

        buildTree(0,0,n-1,segmentTree,nums);

        // We have build the segment Tree  , now we have to query between the ranges to find the sum .
        System.out.print("[ ");
        for(int[] l : query){
            int start = l[0] - 1; // If the given queries are 1 based indexing .
            int end = l[1] - 1;
            int sum = query(start,end,0,0,n-1,segmentTree) ;
            System.out.print(sum + " ");
        }
        System.out.print("]");
    }


}
