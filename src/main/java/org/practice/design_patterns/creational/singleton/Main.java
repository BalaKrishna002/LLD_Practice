package org.practice.design_patterns.creational.singleton;

public class Main {
    public static void main(String[] args) {
        EagerDBConnection eagerDBConnection = EagerDBConnection.getInstance();
//        LazyDBConnection lazyDBConnection1 = LazyDBConnection.getInstance();
        LazyDBConnection lazyDBConnection2 = LazyDBConnection.getInstanceSynchronization();
    }
}
