import java.util.*;

public class Stack_reverse {
    // static String reverse(String text) {
    //     Stack<Character> s = new Stack<>();

    //     for(char c : text.toCharArray()) {
    //         s.push(c);  
    //     }

    //     StringBuilder ans = new StringBuilder();

    //     while(!s.isEmpty()) {
    //         ans.append(s.pop()); 
    //     }

    //     return ans.toString();
    // }

    // public static void main(String[] args) {
    //     System.out.println(reverse("hello"));
    

    //another method
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5};
        Deque<Integer> st = new ArrayDeque<>();
        for(int num : nums){
            st.push(num);;
        }
        StringBuilder s = new StringBuilder();
        while(!st.isEmpty()){
            s.append(st.pop());
            if(st.isEmpty()){
                s.append(" ");
            }
        }
        System.out.println(s.toString());
    }
}