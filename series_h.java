import java.util.Scanner;
public class series_h{
    void series(int number){
        int temp;
        for(int i=1;i<=number; i++){
            if(i%5==0){
                temp = i*i*i;
            }else{
                temp=i*i;
            }System.out.print(temp + " ");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a num: " );
        int num = sc.nextInt();
       series_h obj = new series_h();
       obj.series(num);
    }
}
