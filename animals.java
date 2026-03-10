class animal {
    void speak(){
        System.out.println("The animal makes sound");
    }
}
class Dog extends animal{
    @Override
    void speak(){
        System.out.println("the dog barks: woof!");
    }
}
public class animals{
public static void main(String[] args) {
    animal myAnimal = new animal();
    animal myDog = new Dog();

    myAnimal.speak();
    myDog.speak();
}
}

