package abstraction.examples;

public class MainAbstarctionClass {
    public static void main(String[] args) {

        //AbstractionDemo abstractionDemo = new AbstractionDemo();
        //we cannot create object for abstract classes, we have to create object for child classes and use them

        AbstractionChildClass abstractionChildClass = new AbstractionChildClass();
        abstractionChildClass.demo1();
        abstractionChildClass.demo2();
        abstractionChildClass.demo3();
        abstractionChildClass.demo4();
    }
}
