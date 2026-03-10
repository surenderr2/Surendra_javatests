
public class ThrowAndThrows{
    

public void checkAge(int age){
    if (age < 18){
        throw new ArithmeticException("Access Denied - you muchbe at least 18");
    }
    else{
        System.out.println("Access granted!");
    }
}   
public static void main(String[] args) {
    ThrowAndThrows Demo = new ThrowAndThrows();
        try{
            Demo.checkAge(19);
        }catch (ArithmeticException e)
        {
            System.out.println("Caught an error:" + e.getMessage());
        }
}       
}


