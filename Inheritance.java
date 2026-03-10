    class Animal {
        void eat(){
            System.out.println("This animal eats food");
        }
    }
    class bird extends Animal{
    void fly(){
        System.out.println("This bird class extends Animal");
    }
    }
    //the main class
    public class Inheritance {
        public static void main(String[] args) {
    // create an object of the subclass
        bird myparrot = new bird();
            myparrot.fly();

        }
    
        
    }
     
    
        
    
        
            
        
    

