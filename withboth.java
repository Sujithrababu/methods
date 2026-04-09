import java.util.Scanner;
public class withboth{
    static int factorial(int x){
        int fact=1;
        for(int i=1;i<=x;i++){
            fact=fact*i;

        }
        return fact;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        sc.close();
        int result=factorial(num);
        System.out.println(result);   
     }
}