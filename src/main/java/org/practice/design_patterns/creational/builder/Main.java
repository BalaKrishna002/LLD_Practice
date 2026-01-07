package org.practice.design_patterns.creational.builder;

public class Main {
    public static void main(String[] args) {
        Person p1 = new Person.Builder("Bala", "Krishna", "abc@gmail.com").build();
        System.out.println(p1);
        Person p2 = new Person.Builder("Ram", "Laxman", "ram@gmail.com")
                .setPhoneNumber("1234567890")
                .setAddress("1234 Street").build();
        System.out.println(p2);
    }
}
