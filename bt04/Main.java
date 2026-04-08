package bt04;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Nhập tên sản phẩm (hoặc 'exit' để thoát):");
            String name = sc.nextLine();
            if (name.equals("exit")) {
                break;
            }
            System.out.println("Nhập giá tiền:");
            double price = Double.parseDouble(sc.nextLine());
            products.add(new Product(name, price));
        }
        ProductProcessor processor = new ProductProcessorImpl();
        System.out.println("Kiểm tra sản phẩm có giá trị cao hơn 100:");
        if (!processor.hasExpensiveProduct(products)) {
            System.out.println("Không có sản phẩm đắt tiền");
        }
        List<Product> expensiveP = products.stream()
                .filter(p -> p.getPrice() > 100)
                .toList();
        expensiveP.forEach(System.out::println);
        double total = processor.calculateTotalValue(products);
        System.out.printf("Tổng giá trị toàn bộ sản phẩm: %.2f\n", total);
        ProductProcessor.printProductList(products);
    }
}
