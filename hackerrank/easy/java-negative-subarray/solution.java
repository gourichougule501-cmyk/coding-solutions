import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        int[] arr=new int[n];
        //int i =0;
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        
            /*if(arr[i]<0){
                count++;
            }*/
            }
        
        for(int j = 0;j<n;j++){
            //int total = arr[j];
            int total = 0;
            for(int k=j;k<n;k++){
                total = total + arr[k];
                if(total<0){
                    count++;
                }
                
            }
        }
      System.out.println(count);  
    }
    //System.out.println(count);  
}
