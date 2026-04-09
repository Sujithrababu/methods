import java.util.Scanner;
public class harshard {
    static void sum(int num){
        
        int sum=0;
        int n=num;
        while(n!=0){
            int last=n%10;
            sum+=last;
            n=n/10;
        }
        
        int harshard=num%sum;
        if(harshard==0){
               System.out.println("Harshard");
        }
        else{
            System.out.println("not Harshard"); 
        }
}
   public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        sc.close();
        sum(num);
   }


}
