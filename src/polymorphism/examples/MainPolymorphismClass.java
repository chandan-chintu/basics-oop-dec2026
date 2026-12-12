package polymorphism.examples;

public class MainPolymorphismClass {
    public static void main(String[] args) {
        // method overloading example

        PerformSum ps = new PerformSum();
        ps.sum(2,3);
        ps.sum(4,5,6);
        ps.sum(3.45f,6);
        ps.sum(4.56,6);
        ps.sum(4.56f,7.89f);
        ps.sum(2.34,2.45);
        ps.sum(1.23,4.53f);
    }
}
