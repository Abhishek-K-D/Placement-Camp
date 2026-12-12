/**
 * String
 */
public class string {

    public static void main(String[] args) {
        // String s1 = new String("java");
        // StringBuilder s2 = new StringBuilder("Python");
        // StringBuffer s3 = new StringBuffer("SQL");
        // System.out.println(s1);
        // System.out.println(s2);
        // System.out.println(s3);

        // String s = String.join("-", "red" , "blue" , "green");
        // System.out.println(s);

        // int number = 123;
        // String s = String.valueOf(number);
        // System.out.println(s);

        // String s = "Hi";
        // System.out.println(s.repeat(3));

        // String s = "Hello";
        // char[] c = s.toCharArray();
        // System.out.println(c);

        // String s = " ";
        // System.out.println(s.isBlank());
        // System.out.println(s.isEmpty());

        // String s1 = "java";
        // String s2 = " Program";
        // String s3 = s1.concat(s2);
        // System.out.println(s3);

        // String s1 = "Hello A";
        // String[] s2 = s1.split(" ");
        // char[] c = s1.toCharArray();
        // System.out.println(Arrays.toString(s2));
        // System.out.println(Arrays.toString(c));

        // String s = "a1b2c3";
        // System.out.println(s.replaceAll("[0-9]", "-"));
        // System.out.println(s.replaceAll("[a-z]", "-"));
        // System.out.println(s.replace("b", "d"));

        // String s = "         A B     C  D     ";
        // System.out.println(s.strip());
        // System.out.println(s.trim());

        // String s1 = "java";
        // String s2 = "java";
        // System.out.println(s2.compareTo(s1));
        
        String s1 = "java";
        String s2 = "JaVa";
        System.out.println(s1.equals(s2));
        System.out.println(s1.equalsIgnoreCase(s2));

        System.out.println(s1.substring(0 , 2));

        System.out.println(s1.contains("a"));

        System.out.println(s1.indexOf("v"));

        System.out.println(s1.lastIndexOf("a"));

    }
}