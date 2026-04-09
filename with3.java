import java.util.Scanner;

public class with3 {
      static int factorial(){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        sc.close();
        int fact=1;
        for(int i=1;i<=num;i++){
            fact=fact*i;

        }
        return fact;
    }
     
    public static void main(String[] args){
        int result=factorial();
        System.out.println(result);
    }
}
