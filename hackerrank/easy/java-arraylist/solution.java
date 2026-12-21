import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        int n = sc.nextInt();
        for(int i =0; i<n ;i++){
            int m = sc.nextInt();
            ArrayList<Integer> list = new ArrayList<>();
            for(int j=0;j<m;j++){
                list.add(sc.nextInt());
            }
            arr.add(list);
            }
       int q = sc.nextInt();
       for(int k=0;k<q;k++){
        int x = sc.nextInt();
        int y = sc.nextInt();
       
       try{
        int num =arr.get(x-1).get(y-1);
        System.out.println(num);
       }
       catch(Exception e){
        System.out.println("ERROR!");
       }    
        
    }
    sc.close();
}
}
