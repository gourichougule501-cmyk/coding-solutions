import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;



public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int count = 0;

        String n = bufferedReader.readLine();
        int m = Integer.parseInt(n);
        /*if(m==1){
            System.out.println("not prime");
        }*/
        if(m<=100){
        for(int i =1;i<=11;i++){
        if(m%i == 0){
           count = count+1; 
        }}
        /*if(count == 1){
            System.out.println("not prime");
        }*/
        if(count ==2||count >=2){
            System.out.println("not prime");
        }
        else{
            System.out.println("prime");
        }

        bufferedReader.close();}
    
}
}
