public class String_Builder {
    public static void main(String[] args) {
        StringBuilder s1 = new StringBuilder("Java");
        StringBuilder s2 = new StringBuilder("Java");

        System.out.println(s2.append(s1));
        System.out.println(s1.insert(0, "a"));
        System.out.println(s2.delete(0, 2));
        System.out.println(s1.deleteCharAt(1));
        System.out.println(s1.replace(0, 4, "j"));
        System.out.println(s2.reverse());
        s2.setCharAt(0, 'T');
        System.out.println(s2);
        System.out.println(s2.charAt(0));
        System.out.println(s2.length());
        System.out.println(s2.capacity());
        s2.ensureCapacity(100);
        System.out.println(s2.capacity());
        System.out.println(s2.repeat(s1, 10));
        s2.setLength(5);
        System.out.println(s2);
    }
}
