class student {
    private int age;
    public int getAge() {
        return age;
    }
    public void setAge(int newAge){
        if (newAge>0){
            age = newAge;
        }
        else{
            System.out.println("please enter a valid age");
        }
    }
}
public class encapsulation {

    public static void main(String[] args) {
        student s1= new student();
        s1.setAge(20);
        System.out.println("student age:" + s1.getAge());

    }
}

