public class addremainingsum {
    public static void main(String[]args){
        int[] arr = {4, 7, 2, 9, 6};
        int sum = 0;
        int count = 0;
        for(int i = 0 ; i < arr.length  ; i++){
            sum+=arr[i];
            count++;
        }
        double average = (double) sum / count;
        System.out.println((int) sum);
        System.out.println(average);
    }
}