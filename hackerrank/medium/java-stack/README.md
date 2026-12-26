# Java Stack

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

In computer science, a stack or LIFO (last in, first out) is an abstract data type that serves as a collection of elements, with two principal operations: push, which adds an element to the collection, and pop, which removes the last element that was added.(Wikipedia)


A string containing only parentheses is balanced if the following is true:
1. if it is an empty string
2. if A and B are correct, AB is correct,
3. if A is correct, (A) and {A} and [A] are also correct.


Examples of some correctly balanced strings are: "{}()",  "[{()}]",  "({()})" <br>

Examples of some unbalanced strings are: "{}(",  "({)}",  "[[",  "}{" etc.<br>

 
Given a string, determine if it is balanced or not. 




**Input Format**

There will be multiple lines in the input file, each having a single non-empty string. You should read input till end-of-file.

The part of the code that handles input operation is already provided in the editor.

**Output Format**

For each case, print 'true' if the string is balanced, 'false' otherwise.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-26T10:50:26.369Z  

```java
import java.util.*;
class Solution{
	
	public static void main(String []argh)
	{
		Scanner sc = new Scanner(System.in);
		
		while (sc.hasNext()) {
			String input=sc.next();
            //Complete the code
            Stack<Character> st = new Stack<>();
            boolean ok = true;

            for(int i = 0; i < input.length(); i++) {
                char c = input.charAt(i);

                if(c == '(' || c == '{' || c == '[') {
                    st.push(c);
                }
                else {
                    if(st.isEmpty()) {
                        ok = false;
                        break;
                    }

                    char t = st.pop();

                    if((c == ')' && t != '(') ||
                       (c == '}' && t != '{') ||
                       (c == ']' && t != '[')) {
                        ok = false;
                        break;
                    }
                }
            }

            System.out.println(ok && st.isEmpty());
        }

        sc.close();
    }
}





```

---

[View on HackerRank](https://www.hackerrank.com/challenges/java-stack/problem)