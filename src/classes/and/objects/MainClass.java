package classes.and.objects;

public class MainClass {
    public static void main(String[] args) {
        System.out.println("Hello all, welcome to Spring1 module!");

        Student student1 = new Student();
        System.out.println("student1 before assigning the values is : "+student1);

        //assigning values
        student1.id = 101;
        student1.name = "Ajay K";
        student1.email = "ajay@gmail.com";
        student1.grade = "8th grade";
        student1.dob = "12/12/2013";
        System.out.println("student1 after assigning the values is : "+student1);

        // parameterized constructor
        Student student2 = new Student(102,"Vijay","12/12/2013","vijay@gmail.com","8th grade");
        System.out.println("student2 is : "+student2);

        //static examples
        Demo d1 = new Demo();
        System.out.println("aaa is : "+d1.aaa);
        System.out.println("bbb is : "+Demo.bbb);
        Demo.demo2();
        d1.demo1();

        //final example
        int abc=300;
        final int pqr =600;

        System.out.println("abc and pqr is  :"+abc+"----"+pqr);

        //pqr=900;// cannot change as it is final variable and it is fixed
        abc=400;

        final String DELIVERED ="Delivered";

        // once order completed
        String orderStatus = DELIVERED;


    }
}
