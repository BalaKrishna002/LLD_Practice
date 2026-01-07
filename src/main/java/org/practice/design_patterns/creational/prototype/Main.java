package org.practice.design_patterns.creational.prototype;

public class Main {
    public static void main(String[] args) {
        Student student = new Student(12, 10, "Ram");
        System.out.println(student.toString());
        Student studentClone = (Student) student.clone();
        System.out.println("clone:"+studentClone.toString());
    }
}
