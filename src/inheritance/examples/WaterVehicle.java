package inheritance.examples;

public class WaterVehicle extends Vehicle{

    public void travelsOnWater(){
        System.out.println("These travels on Water");
    }

    @Override // this tells that we are overriding parent class implementation in child class and it is optional
    public void start() {
        System.out.println("Water vehicle started");
    }

    @Override
    public void stop() {
        System.out.println("Water vehicle stopped");
    }

    @Override
    public void fuel() {
        System.out.println("Water vehicle fueled");
    }
}
