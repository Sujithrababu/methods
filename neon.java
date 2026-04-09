import java.util.Scanner;
public class neon {
    static void sum(int num){
        
        int sum=0;
        int temp=num;
        int n=num*num;
        while(n!=0){
            int last=n%10;
            sum+=last;
            n=n/10;
        }
        
        
        if(temp==sum){
               System.out.println("neon");
        }
        else{
            System.out.println("not neon"); 
        }
}
   public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        sc.close();
        sum(num);
   }


}