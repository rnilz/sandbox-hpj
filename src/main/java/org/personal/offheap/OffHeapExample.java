package org.personal.offheap;

import sun.misc.Unsafe;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
//import sun.nio.ch.DirectBuffer;

public class OffHeapExample {

    public static void main(String[] args) {

        ByteBuffer bb = ByteBuffer.allocate(1024);

        bb.putInt(0, 123);
        bb.putChar(4, 'A');

        int value1 = bb.getInt(0);
        char value2 = bb.getChar(4);

        System.out.println("Value 1: "+value1);
        System.out.println("Value 2: "+value2);

        //long address = ((DirectBuffer) bb).address();

        //Unsafe unsafe = Unsafe.getUnsafe();
        //unsafe.freeMemory(address);
    }

    public static Unsafe getUnsafeInstance() throws Exception {
        Field f = Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        return (Unsafe) f.get(null);
    }
}
