package com.loadbalancer.model;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Represents a backend server where requests are forwarded.
 * For simplicity, server is just identified by name and tracks number of active connections.
 */
public class Server {
    private final String name;
    private final AtomicInteger activeConnections = new AtomicInteger(0);
    private boolean isAlive = true;
    public Server(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public boolean getAlive(){
        return isAlive;
    }

    public void setAlive(boolean alive){
        this.isAlive = alive;
    }

    public int getActiveConnections(){
        return activeConnections.get();
    }

    /**
     * Simulates processing a request on the server.
     */
    public void handleRequest(String request){
        activeConnections.incrementAndGet();
        try{
            System.out.println('[' + name + ']' + "Handling request for " + request);
            //simulate processing
            Thread.sleep(1000);
            System.out.println("[" + name + "] Finished request: " + request);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }finally{
            activeConnections.decrementAndGet();
        }
    }
}
