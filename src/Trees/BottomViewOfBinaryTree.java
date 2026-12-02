package Trees;

import java.util.*;

//Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;

    }
}

class Pair{
    Node first ;
    int second ;
    Pair(Node first,int second){
        this.first = first ;
        this.second = second ;
    }
}
public class BottomViewOfBinaryTree {

//        public ArrayList<Integer> bottomView(Node root) {
//            // code here
//            ArrayList<Integer> ans = new ArrayList<>() ;
//            if(root==null) return ans ;
//
//            TreeMap<Integer,Integer> map = new TreeMap<>() ;
//            Queue<Pair> q = new ArrayDeque<>() ;
//
//            q.add(new Pair(root,0)) ;
//
//            while(!q.isEmpty()){
//                Pair p = q.poll() ;
//                int index = p.second ;
//                Node current = p.first ;
//
//                map.put(index,current.data) ;
//
//                if(current.left !=null){
//                    q.add(new Pair(current.left,index-1)) ;
//                }
//                if(current.right !=null){
//                    q.add(new Pair(current.right,index+1)) ;
//                }
//            }
//
//            for(int ele : map.values()){
//                ans.add(ele) ;
//            }
//
//            return ans ;
//
//        }
}
