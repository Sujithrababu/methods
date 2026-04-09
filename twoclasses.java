
class Factorial{
    int b=20;
void fact(int num){
    int product=1;
    for(int i=1;i<=num;i++){
        product*=i;
        
    }
    System.out.println(product);
}
}



public class twoclasses {
    public static void main(String[] args){
        int a=5;
        Factorial F1=new Factorial();
        F1.fact(a);
        System.out.println(F1.b);
     }

    
}
