import java.util.Scanner;

public class with4 {
      static void factorial(int x){
        
        int fact=1;
        for(int i=1;i<=x;i++){
            fact=fact*i;

        }
        System.out.println(fact);
    }
     
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        sc.close();
        factorial(num);

        
    }
}
