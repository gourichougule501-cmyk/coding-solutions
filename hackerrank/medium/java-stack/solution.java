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




