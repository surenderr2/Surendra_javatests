abstract class shape {
    abstract void draw();
    void displayInfo(){
        System.out.println("This is a shape");
    }
}
class circle extends shape{

    @Override
    void draw() {
        System.out.println("drawing a circle using radius");
    }
    
}
public class abstraction{
    public static void main(String[] args) {     
    shape mycircle = new circle();
    mycircle.displayInfo();
    mycircle.draw();
    }
}