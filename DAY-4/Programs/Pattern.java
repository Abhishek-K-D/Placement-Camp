public class Pattern {
    public static void main(String[] args) {
        for(int i = 1 ; i <= 4 ; i++){
            for(int j = 1 ; j <= 4 ; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
        System.out.println();
        for(int i = 1 ; i <= 4 ; i++){
            for(int j = 1 ; j <= 4 ; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        System.out.println();
        for(int i = 0; i <= 3 ; i++){ 
            for(int j = 0 ; j <= 3 ; j++){
                System.out.print((char)(i + 97)+" ");
            }
            System.out.println();
        }
        System.out.println();
        for(int i = 0 ; i <= 3 ; i++){
            for(int j = 0 ; j <= 3 ; j++){
                System.out.print((char)(j+97)+ " ");
            }
            System.out.println();
        }
        System.out.println();
        for(int i = 0 ; i <= 3 ; i++){
            for(int j = 0 ; j <= 3 ; j++){
                System.out.print((char)(i+65) + " ");
            }
            System.out.println();
        }
        System.out.println();
        for(int i = 0 ; i <= 3 ; i++){
            for(int j = 0 ; j <= 3 ; j++){
                System.out.print((char)(j+65)+" ");
            }
            System.out.println();
        }
        System.out.println();
        
        for(int i = 4 ; i >= 0 ; i--){
            for(int j = 1 ; j <= i ; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
        for(int i = 4 ; i >= 0 ; i--){
            for(int j = i ; j >= 1 ; j--){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        
    }
}
