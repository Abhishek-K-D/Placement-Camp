/**
 * palindrome
 */
public class palindrome {

    public static void main(String[]args){
        char[] s = "lol".toCharArray();
        String original = s.toString();
        int left = 0 , right = s.length -1;
        while(left < right){
            char temp = s[left];
            s[left++] = s[right];
            s[right--] = temp;
        }
        if(s.toString().equals(original)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }
    }
}