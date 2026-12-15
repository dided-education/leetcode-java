package easy._1114_Print_in_Order;

import java.util.concurrent.atomic.AtomicBoolean;

public class Foo2 {
    private AtomicBoolean firstJobDone = new AtomicBoolean(false);
    private AtomicBoolean secondJobDone = new AtomicBoolean(false);

    public Foo2() {}

    public void first(Runnable printFirst) throws InterruptedException {

        // printFirst.run() outputs "first". Do not change or remove this line.
        printFirst.run();
        firstJobDone.set(true);
    }

    public void second(Runnable printSecond) throws InterruptedException {

        // printSecond.run() outputs "second". Do not change or remove this line.
        while (!firstJobDone.get()) {
        }

        printSecond.run();
        secondJobDone.set(true);
    }

    public void third(Runnable printThird) throws InterruptedException {

        // printThird.run() outputs "third". Do not change or remove this line.
        while (!secondJobDone.get()) {
        }

        printThird.run();
    }
}
