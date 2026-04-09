import java.util.Scanner;
public class spy {
    

    static void spynum(int num){
          int n=num;
          int sum=0;
          int product=1;
          while(n!=0){
            int last=n%10;
            sum+=last;
            product*=last;
            n=n/10;
          }
        
        if(sum==product){
            System.out.println("The number " +num+ " is spy number");
        }
        else{
            System.out.println("The number "+num+ " is not spy number");
        }
    }

    public static void main(String[] args){
          Scanner sc=new Scanner(System.in);
          int num=sc.nextInt();
          sc.close();
          spynum(num);
    }
    
}
