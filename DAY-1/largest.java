public class largest {
    public static void main(String[]args){
        int[] num = {-1,-9,0,-5,2};
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i = 0 ; i < num.length ; i++){
            if(largest < num[i]){
                largest = num[i];
            }
            if(smallest > num[i]){
                smallest = num[i];
            }
        }
        System.out.println(largest);
        System.out.println(smallest);
    }
    
}