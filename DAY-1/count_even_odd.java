public class count_even_odd {

    public static void main(String[]args){
        int[] num = {-1,-9,0,-5,2};
        int even = 0;
        int odd = 0;
        // for(int i = 0 ; i< num.length ; i++){
        //     if(num[i] % 2 == 0){
        //         even++;
        //     }
        //     else{
        //         odd++;
        //     }
        // }
        for(int nums : num){
            if(nums % 2 == 0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("even elements: " + even); 
        System.out.println("odd elements: " + odd); 
    }
}