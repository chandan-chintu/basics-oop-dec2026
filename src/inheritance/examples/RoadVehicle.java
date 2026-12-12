package inheritance.examples;

public class RoadVehicle extends Vehicle{

    public void travelsOnRoad(){
        System.out.println("These travels on Road");
    }

    @Override // this tells that we are overriding parent class implementation in child class and it is optional
    public void start() {
        System.out.println("Road vehicle started");
    }

    @Override
    public void stop() {
        System.out.println("Road vehicle stopped");
    }

    @Override
    public void fuel() {
        System.out.println("Road vehicle fueled");
    }
}
