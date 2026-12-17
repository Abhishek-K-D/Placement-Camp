public class LinearSearch {
    static int linear(int[] arr , int target , int i){
        if(i >= arr.length){
            return -1;
        }
        if(arr[i] == target){
            return i;
        }
        return linear(arr, target, i + 1);
    }
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 4};
        int target = 2;
        int i = 0;
        System.out.println(linear(arr , target , i));
    }
}
