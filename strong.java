import java.util.Scanner;

public class strong {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.close();

        int sum = strongmethod(num); // store returned value
        method2(sum, num);           // pass both sum and num
    }

    public static int strongmethod(int num){
        int n = num;
        int sum = 0;

        while(n != 0){
            int last = n % 10;
            int fact = 1;

            for(int i = 1; i <= last; i++){
                fact = fact * i;
            }

            sum += fact;
            n = n / 10;
        }
        return sum;
    }

    public static void method2(int sum, int num){
        if(sum == num){
            System.out.println(num + " is a strong number");
        } else {
            System.out.println(num + " is not a strong number");
        }
    }
}


        

    

