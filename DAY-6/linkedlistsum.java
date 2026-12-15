public class linkedlistsum {
     static class main{
        int val;
        main next;
        main(int val){
            this.val = val;
        }
    }
    public static void main(String[] args) {
        main head = build(1,2,3,4,5,6,7,8,9,10);
        main curr = head;
        int sum = 0;
        int even = 0;
        int odd = 0;
        while(curr!=null){
            sum = sum + curr.val;
            if(curr.val%2==0){
                even = even + curr.val;
            }
            else{
                odd = odd+ curr.val;
            }
            curr = curr.next;
        }
        System.out.println("Summation of Node elements is : "+sum);
        System.out.println(even);
        System.out.println(odd);
    }
    static main build(int... values){
        main head = null, tail  = null;
        for(int value : values){
            main node = new main(value);
            if(head == null){
                head = node;
            }
            else{
                tail.next = node;
            }
            tail = node;
        }
        return head;
    }
    static void display(main head){
        if(head == null){
            System.out.println("empty");
            return;
        }
        main cur = head;
        do{
            System.out.print(cur.val+ " ");
            cur = cur.next;
        }while(cur!=null);
        System.out.println();
    }  
}