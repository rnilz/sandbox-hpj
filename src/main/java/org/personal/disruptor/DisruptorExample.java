package org.personal.disruptor;

import com.lmax.disruptor.*;
import com.lmax.disruptor.dsl.Disruptor;
import com.lmax.disruptor.dsl.ProducerType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.ThreadFactory;

public class DisruptorExample {

    public static void main(String[] args) {
        ThreadFactory threadFactory = new ThreadFactory() {
            @Override
            public Thread newThread(Runnable r) {
                Thread t = new Thread(r);
                return t;
            }
        };

        WaitStrategy waitStrategy = new BusySpinWaitStrategy();
        Disruptor<ValueEvent> disruptor = new Disruptor<>(
                ValueEvent.EVENT_FACTORY,
                16,
                threadFactory,
                ProducerType.SINGLE,
                waitStrategy
        );

        SingleEvenPrintConsumer consumer = new SingleEvenPrintConsumer();
        disruptor.handleEventsWith(consumer.getEventHandler());

        RingBuffer<ValueEvent> ringBuffer = disruptor.start();

        for (int eventCount = 0; eventCount < 32; eventCount++) {
            long sequence = ringBuffer.next();
            try {
                ValueEvent event = ringBuffer.get(sequence);
                event.setValue(eventCount);
            } finally {
                ringBuffer.publish(sequence);
            }
        }

        disruptor.shutdown();
    }

    public static class SingleEvenPrintConsumer {

        public SingleEvenPrintConsumer() {}

        private static final Logger logger = LogManager.getLogger(SingleEvenPrintConsumer.class);

        public EventHandler<ValueEvent>[] getEventHandler() {
                EventHandler<ValueEvent> eventHandler =
                    (event, sequence, endOfBatch) -> {
                        Thread currentThread = Thread.currentThread();
                        String threadName = currentThread.getName();
                        print(event.getValue(), sequence, threadName);
                    };
                return new EventHandler[] { eventHandler};
        }


        private void print(int id, long sequence, String threadName) {
            System.out.println("id: " +id+", sequence: "+sequence+", threadName: "+threadName);
        }
    }

    public static class ValueEvent {
        private int value;

        public static final EventFactory EVENT_FACTORY = () -> new ValueEvent();

        public int getValue() {
            return value;
        }

        public void setValue(int value) {
            this.value = value;
        }
    }

}
