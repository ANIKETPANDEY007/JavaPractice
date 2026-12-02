package Maths;
import java.util.ArrayList;
import java.util.Scanner ;
public class Prime_number {
    public static void main(String[] args) {
        // In this question we try to get all the prime factors of a number .
        Scanner sc = new Scanner(System.in) ;
        int n = sc.nextInt() ;
        ArrayList<Integer> arr = new ArrayList<>() ;
        for (int i = 2; i*i <= n ; i++) {
            if(n%i==0){
                arr.add(i) ;
                while(n%i==0){
                    n = n/i ;
                }
            }
        }
        if(n!=1) arr.add(n) ;
        System.out.println(arr);
    }
}
