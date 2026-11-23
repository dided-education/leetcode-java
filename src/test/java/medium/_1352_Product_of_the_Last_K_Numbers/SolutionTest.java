package medium._1352_Product_of_the_Last_K_Numbers;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SolutionTest {

    @Test
    void test() {
        ProductOfNumbers productOfNumbers = new ProductOfNumbers();
        productOfNumbers.add(3);        // [3]
        productOfNumbers.add(0);        // [3,0]
        productOfNumbers.add(2);        // [3,0,2]
        productOfNumbers.add(5);        // [3,0,2,5]
        productOfNumbers.add(4);        // [3,0,2,5,4]

        // return 20. The product of the last 2 numbers is 5 * 4 = 20
        Assertions.assertEquals(20, productOfNumbers.getProduct(2));
        // return 40. The product of the last 3 numbers is 2 * 5 * 4 = 40
        Assertions.assertEquals(40, productOfNumbers.getProduct(3));
        // return 0. The product of the last 4 numbers is 0 * 2 * 5 * 4 = 0
        Assertions.assertEquals(0, productOfNumbers.getProduct(4));

        productOfNumbers.add(8);        // [3,0,2,5,4,8]
        // return 32. The product of the last 2 numbers is 4 * 8 = 32
        Assertions.assertEquals(32, productOfNumbers.getProduct(2));
    }

}
