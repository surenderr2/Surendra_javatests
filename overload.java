public class overload {
    static int add(int a,int b){
        return a+b;
    }
    static int add(int a,int b, int c){
        return a+b+c;
    }
    static double add(double a,double b){
        return a+b;
    }
    public static void main(String[] args) {
        System.out.println("Sum of 2 ints:"+ add(5, 10));
        System.out.println("Sumn of int:"+add(5,10,15));
        System.out.println("Sum of double:"+add(5.5,10.6));
    }
}
