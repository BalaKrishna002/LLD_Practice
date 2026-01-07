package org.practice.design_patterns.creational.singleton;

/**
 * This is not recommended as it always creates the instance even if we are not using
 **/
public class EagerDBConnection {
    private static final EagerDBConnection dbConnection = new EagerDBConnection();

    public EagerDBConnection(){
    }

    public static EagerDBConnection getInstance(){
        return dbConnection;
    }
}
