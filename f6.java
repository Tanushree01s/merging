class Car {
    String color;
    String model;

    Car(String color, String model) {
        this.color = color;
        this.model = model;
    }

    void displayDetails() {
        System.out.println("Car Model: " + model + ", Color: " + color);
    }
}