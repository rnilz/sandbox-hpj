package org.personal.offheap;

import sun.misc.Unsafe;

import java.lang.reflect.Field;

public class UnsafeMemoryAllocation {

    public static Unsafe getUnsafe() throws NoSuchFieldException, IllegalAccessException {
        Field f = Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        return (Unsafe)f.get(null);

    }

    public static void main(String[] args) throws Exception {
        Unsafe unsafe = getUnsafe();

        long bytesToAllocate = 1024;
        long memoryAddress = unsafe.allocateMemory(bytesToAllocate);

        unsafe.putInt(memoryAddress,12345);

        int value = unsafe.getInt(memoryAddress);
        System.out.println("Value: " + value);

        unsafe.freeMemory(memoryAddress);

    }

}
