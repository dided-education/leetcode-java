package medium._1357_Apply_Discount_Every_n_Orders;

import annotations.Medium;

import java.util.HashMap;
import java.util.Map;

@Medium
public class Cashier {

    private int n;
    private int discount;
    private Map<Integer, Integer> productPrices;
    private int currentNumber;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.productPrices = new HashMap<>();

        for (int i = 0; i < products.length; ++i) {
            productPrices.put(products[i], prices[i]);
        }

        this.currentNumber = 0;
    }

    public double getBill(int[] product, int[] amount) {
        currentNumber++;
        double bill = 0;
        for (int i = 0; i < product.length; ++i) {
            bill += productPrices.get(product[i]) * amount[i];
        }

        if (currentNumber % n == 0) {
            bill = bill * (100 - discount) / 100;
        }

        return bill;
    }
}
