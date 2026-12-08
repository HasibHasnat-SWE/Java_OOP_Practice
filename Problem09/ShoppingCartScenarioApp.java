import java.util.ArrayList;
import java.util.List;

class Product {
    private int id;
    private String productName;
    private double pricePerUnit;

    public Product() {
    }

    public Product(int id, String productName, double pricePerUnit) {
        this.id = id;
        this.productName = productName;
        this.pricePerUnit = pricePerUnit;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }

    public void setPricePerUnit(double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }

    @Override
    public String toString() {
        return productName + " (ID: " + id + ", $" + pricePerUnit + ")";
    }
}

class ShoppingCart {
    private int cartId;
    private int userId;
    private List<Product> productList;

    public ShoppingCart() {
        this.productList = new ArrayList<>();
    }

    public ShoppingCart(int cartId, int userId) {
        this.cartId = cartId;
        this.userId = userId;
        this.productList = new ArrayList<>();
    }

    public ShoppingCart(int cartId, int userId, List<Product> productList) {
        this.cartId = cartId;
        this.userId = userId;
        this.productList = (productList != null) ? new ArrayList<>(productList) : new ArrayList<>();
    }

    public void createCart(int cartId, int userId, List<Product> initialProducts) {
        this.cartId = cartId;
        this.userId = userId;
        this.productList = (initialProducts != null) ? new ArrayList<>(initialProducts) : new ArrayList<>();
        System.out.println("Created ShoppingCart #" + this.cartId + " for User #" + this.userId
                + " with " + this.productList.size() + " product(s).");
    }

    public void addProduct(Product product) {
        if (product != null) {
            this.productList.add(product);
        }
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = (productList != null) ? new ArrayList<>(productList) : new ArrayList<>();
    }
}

class Customer {
    private int userId;
    private String name;
    private String phoneNo;
    private List<ShoppingCart> carts;

    public Customer() {
        this.carts = new ArrayList<>();
    }

    public Customer(int userId, String name, String phoneNo) {
        this.userId = userId;
        this.name = name;
        this.phoneNo = phoneNo;
        this.carts = new ArrayList<>();
    }

    public void registerUser(List<Customer> registeredUsers) {
        if (registeredUsers != null && !registeredUsers.contains(this)) {
            registeredUsers.add(this);
        }
        System.out.println("Registered customer: " + this.name + " (User ID: " + this.userId
                + ", Phone: " + this.phoneNo + ")");
    }

    public void addCart(ShoppingCart cart) {
        if (cart != null) {
            cart.setUserId(this.userId);
            this.carts.add(cart);
        }
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public List<ShoppingCart> getCarts() {
        return carts;
    }

    public void setCarts(List<ShoppingCart> carts) {
        this.carts = (carts != null) ? new ArrayList<>(carts) : new ArrayList<>();
    }
}

class Payment {
    private int paymentId;
    private double totalAmount;
    private String status;

    public Payment() {
        this.status = "PENDING";
    }

    public Payment(int paymentId) {
        this.paymentId = paymentId;
        this.totalAmount = 0.0;
        this.status = "PENDING";
    }

    public double calculatePrice(ShoppingCart cart) {
        double sum = 0.0;
        if (cart != null && cart.getProductList() != null) {
            for (Product product : cart.getProductList()) {
                sum += product.getPricePerUnit();
            }
        }
        this.totalAmount = sum;
        System.out.println("Payment #" + this.paymentId + " calculated totalAmount: $" + this.totalAmount);
        return this.totalAmount;
    }

    public boolean makePayment() {
        if (this.totalAmount <= 0) {
            this.status = "FAILED";
            System.out.println("Payment #" + this.paymentId + " failed: invalid total amount.");
            return false;
        }
        this.status = "PAID";
        System.out.println("Payment #" + this.paymentId + " completed ($" + this.totalAmount
                + ") -> Status: " + this.status);
        return true;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

public class ShoppingCartScenarioApp {

    public static void main(String[] args) {
        List<Customer> customers = new ArrayList<>();

        Customer customer = new Customer(101, "Karim", "01711000000");
        customer.registerUser(customers);

        Product p1 = new Product(1, "Wireless Mouse", 25.0);
        Product p2 = new Product(2, "Mechanical Keyboard", 75.0);

        ShoppingCart cart = new ShoppingCart();
        cart.createCart(5001, customer.getUserId(), List.of(p1, p2));
        customer.addCart(cart);

        Payment payment = new Payment(9001);
        payment.calculatePrice(cart);
        payment.makePayment();
    }
}