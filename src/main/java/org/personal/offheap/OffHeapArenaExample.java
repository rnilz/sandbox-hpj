package org.personal.offheap;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

public class OffHeapArenaExample {
    public static void main(String[] args) {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(ValueLayout.JAVA_INT, 1024);

            // Store an integer value
            segment.set(ValueLayout.JAVA_INT, 0, 456);
            segment.set(ValueLayout.JAVA_CHAR, 4, 'B');

            int value1 = segment.get(ValueLayout.JAVA_INT, 0);
            char value2 = segment.get(ValueLayout.JAVA_CHAR, 4);

            System.out.println("Value 1: " + value1);
            System.out.println("Value 2: " + value2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
