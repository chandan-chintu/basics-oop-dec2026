package inheritance.examples;

public class AirVehicle extends Vehicle {

    public void travelsOnAir(){
        super.color = "Green";
        System.out.println("These travels on Air");
        System.out.println("color is : "+super.color);
    }

    @Override // this tells that we are overriding parent class implementation in child class and it is optional
    public void start() {
        super.start();
        System.out.println("Air vehicle started");
    }

    @Override
    public void stop() {
        System.out.println("Air vehicle stopped");
    }

    @Override
    public void fuel() {
        System.out.println("Air vehicle fueled");
    }
}
