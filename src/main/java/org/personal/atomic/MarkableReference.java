package org.personal.atomic;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicMarkableReference;

public class MarkableReference {
    public static void main(String[]  args) {

        Employee employee = new Employee(123, "John Doe");
        boolean initialMark = false;

        AtomicMarkableReference<Employee> employeeNode = new AtomicMarkableReference<>(employee, initialMark);

        // Simulate multiple threads trying to update the reference and mark
        Thread thread1 = new Thread(() -> {

            boolean updated = employeeNode.compareAndSet(employee, new Employee(123, "Jane Doe the 2nd"), false, true);
            if (updated) {
                System.out.println("Thread 1: Marked employee as active and updated name.");
            } else {
                System.out.println("Thread 1: Failed to update employee.");
            }

        });

        Thread thread2 = new Thread(() -> {

            try {
                Thread.sleep(20); // Ensure this thread runs after thread1
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            boolean updated = employeeNode.compareAndSet(employee, new Employee(123, "Jane Doe the 3rd"), false, true);
            if (updated) {
                System.out.println("Thread 2: Marked employee as active and updated name.");
            } else {
                System.out.println("Thread 2: Failed to update employee.");
            }

        });

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Employee currentEmployee = employeeNode.getReference();
        boolean currentMark = employeeNode.isMarked();
        System.out.println("Final Employee: " + currentEmployee);
        System.out.println("Is Active Mark: " + currentMark);
    }

    static class Employee {
        String name;
        int id;

        Employee(int id, String name) {
            this.name = name;
            this.id = id;
        }

        @Override
        public String toString() {
            return "Employee{" +
                    "name='" + name + '\'' +
                    ", id=" + id +
                    '}';
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Employee employee = (Employee) o;
            return id == employee.id && Objects.equals(name, employee.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, id);
        }
    }
}

