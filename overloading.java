public class overloading {
    static void add(int a,int b){
        int c=a+b;
        System.out.println(c);
    }
    static void add(int a,int b,int c){
        int sum=a+b+c;
        System.out.println(sum);
    }
    public static void main(String[] args){
        add(2,3);
        add(1,2,3);
    }
}
