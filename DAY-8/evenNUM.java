/**
 * evenNUM - (n to 1)
 */
// public class evenNUM {

//     static int start = 1;
//     static void even(int n){
//         if(start<=n){
//             if(n % 2 == 0){
//                 System.out.println(n);
//         }
//         even(n - 1);
//     }
// }

//     public static void main(String[] args) {
//         even(10);
//     }
// }

//1 to n
public class evenNUM {

    static int start = 1;
    static void even(int n){
        if(start<=n){
            even(n - 1);
            if(n % 2 == 0){
                System.out.println(n);
        }
    }
}

    public static void main(String[] args) {
        even(10);
    }
}


