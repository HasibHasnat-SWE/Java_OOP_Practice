class Restaurant {
    protected String name;
    protected double taxRate; // e.g., 0.10 for 10%

    public Restaurant(String name) {
        this.name = name;
        this.taxRate = 0.10;
    }

    protected Restaurant(String name, double taxRate) {
        this.name = name;
        this.taxRate = taxRate;
    }

    public double calculateTotalBill(double foodPrice) {
        double tax = foodPrice * this.taxRate;
        return foodPrice + tax;
    }

    public int estimateDeliveryTime() {
        return 40;
    }

    public void displayOrderSummary(double foodPrice) {
        System.out.println(this.name
                + " | Food Price: " + foodPrice
                + " | Tax Rate: " + (this.taxRate * 100) + "%"
                + " | Total Bill: " + calculateTotalBill(foodPrice)
                + " | Est. Delivery: " + estimateDeliveryTime() + " mins");
    }
}

class FastFoodRestaurant extends Restaurant {

    public FastFoodRestaurant(String name) {
        super(name, 0.15); // 15% fast-food tax
    }

    @Override
    public int estimateDeliveryTime() {
        return 20;
    }
}

class FineDiningRestaurant extends Restaurant {

    public FineDiningRestaurant(String name) {
        super(name, 0.10); // standard 10% tax
    }

    @Override
    public int estimateDeliveryTime() {
        return 60;
    }
}

public class FoodOrderingApp {

    public static void main(String[] args) {
        Restaurant standardRest = new Restaurant("Bistro Central");
        Restaurant fastFood = new FastFoodRestaurant("Burger Express");
        Restaurant fineDining = new FineDiningRestaurant("Le Jardin");

        double sampleFoodPrice = 500.0;

        standardRest.displayOrderSummary(sampleFoodPrice);
        fastFood.displayOrderSummary(sampleFoodPrice);
        fineDining.displayOrderSummary(sampleFoodPrice);
    }
}
