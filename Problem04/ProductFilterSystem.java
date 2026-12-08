public class ProductFilterSystem {

    // 1. Filter by category
    public void filterProducts(String category) {
        System.out.println("Searching for products in category: \"" + category + "\"");
    }

    // 2. Filter by price range
    public void filterProducts(double minPrice, double maxPrice) {
        System.out.println("Searching for products priced between $" + minPrice + " and $" + maxPrice);
    }

    // 3. Filter by brand (wrapped in BrandFilter to avoid signature clash with category)
    public void filterProducts(BrandFilter brandFilter) {
        System.out.println("Searching for products by brand: \"" + brandFilter.brand() + "\"");
    }

    // 4. Filter by category and price range
    public void filterProducts(String category, double minPrice, double maxPrice) {
        System.out.println("Searching for products in category: \"" + category +
                "\" priced between $" + minPrice + " and $" + maxPrice);
    }

    // 5. Filter by category, price range, and brand
    public void filterProducts(String category, double minPrice, double maxPrice, String brand) {
        System.out.println("Searching for products in category: \"" + category +
                "\", brand: \"" + brand + "\", priced between $" + minPrice + " and $" + maxPrice);
    }

    // Helper record to distinguish a brand search from a category search
    public record BrandFilter(String brand) {}

    public static void main(String[] args) {
        ProductFilterSystem filterSystem = new ProductFilterSystem();

        filterSystem.filterProducts("electronics");
        filterSystem.filterProducts(100.0, 500.0);
        filterSystem.filterProducts(new BrandFilter("Nike"));
        filterSystem.filterProducts("fashion", 50.0, 200.0);
        filterSystem.filterProducts("electronics", 100.0, 500.0, "Apple");
    }
}