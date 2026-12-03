# Tag Content Extractor

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a $6*6$ 2D array. An hourglass in an array is a portion shaped like this:

    a b c
      d
    e f g

For example, if we create an hourglass using the number 1 within an array full of zeros, it may look like this:

    1 1 1 0 0 0
    0 1 0 0 0 0
    1 1 1 0 0 0
    0 0 0 0 0 0
    0 0 0 0 0 0
    0 0 0 0 0 0

Actually, there are many hourglasses in the array above. The three leftmost hourglasses are the following:

    1 1 1     1 1 0     1 0 0
      1         0         0
    1 1 1     1 1 0     1 0 0

The sum of an hourglass is the sum of all the numbers within it. The sum for the hourglasses above are 7, 4, and 2, respectively.

In this problem you have to *print the largest sum among all the hourglasses* in the array.

**Input Format**

There will be exactly $6$ lines, each containing $6$ integers seperated by spaces. Each integer will be between $-9$ and $9$ inclusive.

**Constraints**

 

**Output Format**

Print the answer to this problem on a single line.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T13:41:09.876Z  

```java
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution{
	public static void main(String[] args){
		
		Scanner in = new Scanner(System.in);
		int testCases = Integer.parseInt(in.nextLine());
		while(testCases>0){
			String line = in.nextLine();
            //"<(.+)>([^<]+)</\\1>"
            //"<([a-zA-Z0-9]+)>([^<>]+)</\\1>"
		    String pattern ="<(.+)>([^<]+)</\\1>" ;
            Pattern p = Pattern.compile(pattern);
            Matcher m = p.matcher(line);
            boolean found = false;
            while(m.find()){
                System.out.println(m.group(2));
                    found = true;}
            if(!found){
                System.out.println("None");
        
            }
            testCases--;
		
        }
	}
}




```

---

[View on HackerRank](https://www.hackerrank.com/challenges/java-2d-array/problem)