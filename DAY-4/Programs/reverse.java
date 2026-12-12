/**
 * reverse
 */
public class reverse{

    public static void main(String[] args) {
        String s = "hello";
        // String res = "";
        // for(int i = s.length() - 1 ; i >= 0 ; i--){
        //     res += s.charAt(i);
        // }
        // System.out.println(res);

        char[] c = s.toCharArray();
        int i = 0 , j = c.length -1;
        while(i<j){
            char temp = c[i];
            c[i++] = c[j];
            c[j--] = temp;
        }
        System.out.println(String.valueOf(c));
    }
}