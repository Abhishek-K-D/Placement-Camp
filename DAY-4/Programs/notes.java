import java.util.Scanner;

public class notes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // System.out.println("$500 notes ->" + n/500); n = n%500;
        // System.out.println("$200 notes ->" + n/200); n = n%200;
        // System.out.println("$100 notes ->" + n/100); n = n%100;
        // System.out.println("$50 notes ->" + n/50); n = n%50;
        // System.out.println("$20 notes ->" + n/25); n = n%25;
        // System.out.println("$10 notes ->" + n/10); n = n%10;
        // System.out.println("$5 notes ->" + n/5); n = n%5;
        // System.out.println("$2 notes ->" + n/2); n = n%2;
        // System.out.println("$1 notes ->" + n/1); n = n%1;

        // int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        // int total = 1250;

        // for(int denomination : denominations){
        //     System.out.println("Number of $" + denomination + " notes -->" + total / denomination);
        //     total%=denomination;
        // }

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        int total = 0;

        for (int denomination : denominations) {
            System.out.print("Number of $" + denomination + " notes -> ");
            int count = sc.nextInt();
            total += denomination * count;
        }

        System.out.println("Total amount -> $" + total);

        
        sc.close();
    }
}