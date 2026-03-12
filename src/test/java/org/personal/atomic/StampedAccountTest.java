package org.personal.atomic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StampedAccountTest {

    @Test
    public void givenMultiThread_whenStampedAcccount_thenSetBalance() throws InterruptedException {
        StampedAccount stampedAccount = new StampedAccount();

        Thread t = new Thread(() -> {
            try {
                Thread.sleep(50); // let t2 run first
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            while(!stampedAccount.deposit(100)) {
                Thread.yield();    // retry until successful
            }
        });

        Thread t2 = new Thread(() -> {
            while(!stampedAccount.withdraw(100)) {
                Thread.yield();    // retry until successful
            }
        });

        t.start();
        t2.start();

        t2.join(20_000);
        t.join(20_000);

        assertFalse(t.isAlive(), "Thread t is still running");
        assertFalse(t2.isAlive(), "Thread t2 is still running");

        assertEquals(100, stampedAccount.getBalance());
        assertTrue(stampedAccount.getStamp() > 0);


    }
}
