package com.loadbalancer.model;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Represents a backend server where requests are forwarded.
 * For simplicity, server is just identified by name and tracks number of active connections.
 *  *@param request incoming request path or identifier
 *  *@return response string
 *  *@throws InterruptedException if thread interrupted while sleeping
 */
public class Server {
    private final String host;
    private final int port;

    private final AtomicInteger activeConnections = new AtomicInteger(0); //Atomic class is used for thread safety in case multiple threads are trying to access the server.
    private final AtomicInteger failedRequests = new AtomicInteger(0); //Atomic class is used for thread safety in case multiple threads are trying to access the server.
    private final AtomicInteger successRequests = new AtomicInteger(0); //Atomic class is used for thread safety in case multiple threads are trying to access the server.

    private boolean healthy = true;

    public Server(String host, int port){
        this.host = host;
        this.port = port;
    }

    public String id(){
        return host+":"+port;
    }

    public boolean isAlive(){
        return healthy;
    }

    public void setAlive(boolean status){
        this.healthy = status;
    }

    public int getActiveConnections(){
        return activeConnections.get();
    }

    public void inc(){
        activeConnections.incrementAndGet();
    }

    public void dec(){
        activeConnections.decrementAndGet();
    }

    /**
     * Simulates processing a request on the server.
     */
    public String handleRequest(String request) throws InterruptedException{
        // simulate behavior: sometimes fail, sometimes slow, mostly succeed
        int r = ThreadLocalRandom.current().nextInt();

        System.out.println(host + ":" + port + " -- Handling request: " + request);
        if(r<2){
            // simulate server-side error by sleeping and then throwing
            Thread.sleep(30);
            failedRequests.incrementAndGet();
            throw new RuntimeException("simulated backend error on " + id());
        }

        if(r<3){
            //Slow response to test timeouts in later versions and to test the load balancer under crafted latency
            Thread.sleep(300);
            successRequests.incrementAndGet();
        }else{
            Thread.sleep(ThreadLocalRandom.current().nextInt(10,120));
            successRequests.incrementAndGet();
        }
            //simulate processing
        return host + ":" + port + " -- Finished request: " + request;
    }

    public String metrics(){
        int totalRequests = failedRequests.get()+successRequests.get();
        return String.format("node=%s healthy=%s active=%d totalRequests=%d failed=%d success=%d", id(),Boolean.toString(healthy),this.getActiveConnections(),totalRequests,failedRequests.get(),successRequests.get());
    }
}
