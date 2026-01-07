package org.practice.design_patterns.creational.singleton;

public class LazyDBConnection {
    private static LazyDBConnection dbConnection ;

    public LazyDBConnection(){

    }

    /** Issue when 2 Threads simultaneously tries to create the object, then 2 instances of objects will create
     * So we use synchronization lock*/
    public static LazyDBConnection getInstance(){
        if(dbConnection==null) {
            dbConnection = new LazyDBConnection();
        }
        return dbConnection;
    }

    /** This is mostly used in industry standard */
    public static LazyDBConnection getInstanceSynchronization(){
        if(dbConnection==null) {
            synchronized (LazyDBConnection.class){
                if(dbConnection==null){
                    dbConnection = new LazyDBConnection();
                }
            }
        }
        return dbConnection;
    }
}
