//jacob.murray@malad.us
//For Software Development 1 assignment 3.3
//This program creates a Car class that uses the Comparable interface to sort some cars
import java.util.ArrayList;
import java.util.Collections;
class Car implements Comparable<Car> {
    private String make;
    private int id;
    public Car(String make, int id) {
        this.make = make;
        this.id =  id;
    }
    @Override
    public int compareTo(Car other) {
        return Integer.compare(this.id, other.id);
    }

    public static void main (String[] args) {
        ArrayList<Car> carList = new ArrayList<>();
        carList.add(new Car( "Ford", 4));
        carList.add(new Car("Toyota", 2));
        carList.add(new Car("Honda", 7));
        carList.add(new Car("Chevrolet", 1));
        carList.add(new Car("Nissan", 5));
        carList.add(new Car("Mazda", 3));
        carList.add(new Car("Hyundai", 6));
        carList.add(new Car("Porsche", 8));
        carList.add(new Car("BMW", 10));
        carList.add(new Car("Mercedes", 9));
        System.out.println("Before sorting:");
        for (Car car : carList) {
            System.out.println(car.make + " " + car.id);
        }
        Collections.sort(carList);
        System.out.println("After sorting:");
        for (Car car : carList) {
            System.out.println(car.make + " " + car.id);
        }
    }
    
}