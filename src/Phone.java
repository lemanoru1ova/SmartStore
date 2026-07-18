public class Phone extends Product {
    private int batteryCapacity;

    public Phone(String name, double price, int batteryCapacity) {
        super(name, price);
        this.batteryCapacity = batteryCapacity;
    }

    public Phone(String name, double price, int discountPercentage, int batteryCapacity) {
        super(name, price, discountPercentage);
        this.batteryCapacity = batteryCapacity;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Battery capacity: " + batteryCapacity + " mAh");
    }
}