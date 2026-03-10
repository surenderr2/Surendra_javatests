import java.io.IOException;
import java.io.FileNotFoundException;
public class thorws{
public void myMethod() 
        throws IOException, FileNotFoundException {
            System.out.println("reading file not found");
        }
        public static void main(String[] args) {
        //creating an instance
        thorws demo = new thorws();
        try{
            demo.myMethod();
        }
            catch(IOException e){
                System.out.println("an error occured:" + e.getMessage());
            }
        }
    }