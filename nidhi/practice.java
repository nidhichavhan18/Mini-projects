public class practice {

    // Constructor definition
    public practice(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // Object properties
    String make;
    String model;
    int year;

    // Correct main method signature
    public static void main(String[] args) {
        // Creating an object of Car using the constructor
        practice myCar = new practice("Toyota", "Corolla", 2020);
        
        // Printing the attributes of the object
        System.out.println("Car Make: " + myCar.make);   // Output: Toyota
        System.out.println("Car Model: " + myCar.model); // Output: Corolla
        System.out.println("Car Year: " + myCar.year);   // Output: 2020
    }
}