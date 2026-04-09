import java.util.Scanner;
public class diamond {
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    sc.close();
    pattern(num);
}

 static void pattern(int n){
    for(int i=(n-1)*-1;i<n;i++){
        int val;
        if(i<0)
            val=i*-1;
        else
            val=i;
        for(int j=1;j<=val;j++){
            System.out.print(" ");
        }
        for(int k=1;k<=2*(n-val)-1;k++){
            System.out.print("*");
        }
    System.out.println();

 }
    
   

}
}
