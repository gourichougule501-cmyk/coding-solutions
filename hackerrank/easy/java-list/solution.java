import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        //int[] L = new int[N];
        ArrayList<Integer> L = new ArrayList<>();
        /*int x = sc.nextInt();
        int y = sc.nextInt(); */
        for(int i=0;i<N;i++){
            L.add(sc.nextInt());
        }
        String[] Q = {"Insert" , "Delete"};
        int t = sc.nextInt();
        //int x = sc.nextInt();
        //int y = sc.nextInt();
        for(int j =0 ; j<t ; j++){
            String q = sc.next();
        if(q.equals(Q[0])){
            int x = sc.nextInt();
            int y = sc.nextInt();
            L.add(x,y);}
        else if(q.equals(Q[1])){ 
            int x = sc.nextInt();   
            L.remove(x);
        }
         //System.out.print(L);
    }
    for(int i = 0; i < L.size(); i++) {
    System.out.print(L.get(i) + " ");
}
    //System.out.print(L);
}
}
