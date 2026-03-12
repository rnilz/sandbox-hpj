package org.personal.atomic;

import java.util.concurrent.atomic.AtomicStampedReference;

public class StampedAccount {
    AtomicStampedReference<Integer> account = new AtomicStampedReference<>(100,0);

    public boolean withdraw(int amount) {
        int[] stampHolder = new int[1];
        Integer currentBalance = account.get(stampHolder);
        int currentStamp = stampHolder[0];

        if (currentBalance >= amount) {
            Integer newBalance = currentBalance - amount;
            return account.compareAndSet(currentBalance, newBalance, currentStamp, currentStamp + 1);
        } else {
            return false; // Insufficient funds
        }
    }

    public boolean deposit(int amount) {
        int[] stampHolder = new int[1];
        Integer currentBalance = account.get(stampHolder);
        int currentStamp = stampHolder[0];

        Integer newBalance = currentBalance + amount;
        return account.compareAndSet(currentBalance, newBalance, currentStamp, currentStamp + 1);
    }

    public Integer getBalance() {
        return account.getReference();
    }

    public Integer getStamp() {
        return account.getStamp();
    }

}
