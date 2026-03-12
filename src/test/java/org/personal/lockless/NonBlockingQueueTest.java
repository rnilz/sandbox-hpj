package org.personal.lockless;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

public class NonBlockingQueueTest {
    private NonBlockingQueue<Integer> queue;

    @BeforeEach
    public void setUp() {
        queue = new NonBlockingQueue<>();
    }

    @Test
    void addAndGetSingleElementReturnsElement() {
        queue.add(10);
        assert(queue.get() == 10);
    }

    @Test
    void addMultipleElementsReturnsInOrder() {
        queue.add(1);
        queue.add(2);
        queue.add(3);
        assert(queue.get() == 1);
        assert(queue.get() == 2);
        assert(queue.get() == 3);
    }

    @Test
    void getOnEmptyQueueThrowsException() {
        try {
            queue.get();
            assert(false); // Should not reach here
        } catch (NoSuchElementException e) {
            assert(true); // Expected exception
        }
    }

    @Test
    void addNullThrowsException() {
        try {
            queue.add(null);
            assert(false); // Should not reach here
        } catch (NullPointerException e) {
            assert(true); // Expected exception
        }
    }

    @Test
    void addAndGetInterlevedOperationsBehavesCorrectly() {
        queue.add(5);
        assert(queue.get() == 5);
        queue.add(10);
        queue.add(15);
        assert(queue.get() == 10);
        queue.add(20);
        assert(queue.get() == 15);
        assert(queue.get() == 20);
    }



}
