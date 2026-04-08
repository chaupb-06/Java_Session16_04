package bt04;

import java.util.List;
import java.util.function.Predicate;

public interface ProductProcessor {
    public abstract double calculateTotalValue(List<Product> products);
    public static void printProductList(List<Product> products) {
        System.out.println("Danh sách sản phẩm:");
        products.forEach(System.out::println);
    }
    public default boolean hasExpensiveProduct(List<Product> products) {
        Predicate<Product> isExpensive = p -> p.getPrice() > 100;
        for (Product product : products) {
            if (isExpensive.test(product)) {
                return true;
            }
        }
        return false;
    }
}
