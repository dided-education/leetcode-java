package medium._1352_Product_of_the_Last_K_Numbers;

import annotations.Medium;

import java.util.ArrayList;

@Medium
class ProductOfNumbers {

    private ArrayList<Integer> prefixProduct = new ArrayList<>();
    private int size = 0;

    public ProductOfNumbers() {
        prefixProduct.add(1);
        size = 0;
    }

    public void add(int num) {
        if (num == 0) {
            prefixProduct = new ArrayList<>();
            prefixProduct.add(1);
            size = 0;
        } else {
            prefixProduct.add(prefixProduct.get(size) * num);
            size++;
        }
    }

    public int getProduct(int k) {
        if (k > size) return 0;

        return prefixProduct.get(size) / prefixProduct.get(size - k);
    }
}
