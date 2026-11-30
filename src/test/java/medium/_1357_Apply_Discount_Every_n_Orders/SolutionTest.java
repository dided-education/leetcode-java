package medium._1357_Apply_Discount_Every_n_Orders;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SolutionTest {

    @Test
    void test() {
        Cashier cashier = new Cashier(3, 50, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{100, 200, 300, 400, 300, 200, 100});

        Assertions.assertEquals(
                500.0,
                cashier.getBill(new int[]{1, 2}, new int[]{1, 2}),
                1e-5);
        Assertions.assertEquals(
                4000.0,
                cashier.getBill(new int[]{3, 7}, new int[]{10, 10}),
                1e-5);
        Assertions.assertEquals(
                800.0,
                cashier.getBill(new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{1, 1, 1, 1, 1, 1, 1}),
                1e-5);
        Assertions.assertEquals(
                4000.0,
                cashier.getBill(new int[]{4}, new int[]{10}),
                1e-5);
        Assertions.assertEquals(
                4000.0,
                cashier.getBill(new int[]{7, 3}, new int[]{10, 10}),
                1e-5);
        Assertions.assertEquals(
                7350.0,
                cashier.getBill(new int[]{7, 5, 3, 1, 6, 4, 2}, new int[]{10, 10, 10, 9, 9, 9, 7}),
                1e-5);
    }
}
