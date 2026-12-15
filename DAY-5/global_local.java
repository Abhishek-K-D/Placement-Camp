/**
 * global_local
 */
public class global_local {

    String name;
    int age;
    String branch;
    public static void main(String[] args) {
        global_local s1 = new global_local();
        s1.name = "A";
        s1.age = 20;
        s1.branch = "Larp";
        System.out.println("Name: "+ s1.name);
        System.out.println("Age: "+ s1.age);
        System.out.println("Branch: "+ s1.branch);
        
    }
}