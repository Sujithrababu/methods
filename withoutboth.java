import java.util.Scanner;
public class withoutboth{
        static void factorial(){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        sc.close();
        int fact=1;
        for(int i=1;i<=num;i++){
            fact=fact*i;

        }
        System.out.println(fact);
    }

    public static void main(String[] args){
        
        factorial();
          
     }
}