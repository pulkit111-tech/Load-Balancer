package com.loadbalancer.core;

import com.loadbalancer.model.Server;
import com.loadbalancer.strategy.LoadBalancerStrategy;

import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;



/**
 * Load Balancer class that delegates server selection
 * to whichever strategy is required.
 */
public class LoadBalancer {
    private final List<Server> servers = new CopyOnWriteArrayList<>();
    private volatile LoadBalancerStrategy strategy;
    private final ExecutorService pool;

    public LoadBalancer(LoadBalancerStrategy strategy, int workerThreads){
        this.strategy = strategy;
        this.pool = Executors.newFixedThreadPool(workerThreads);
    }

    public void addServer(Server server){
        servers.add(server);
    }
    public void removeServer(Server server){
        servers.remove(server);
    }
    public List<Server> getServers(){
        return servers;
    }
    public void setStrategy(LoadBalancerStrategy strategy){
        this.strategy = strategy;
    }

    /**
     * Handles an incoming request asynchronously.
     * <p>
     * - picks a healthy server using the strategy
     * - increments server.activeConnections before calling handleRequest()
     * - decrements active after serving the request (in finally block)
     * - if no healthy node exists, throws RejectedExecutionException
     */


    public Future<String> handleAsync(String request) throws InterruptedException {
           return pool.submit(() -> {
            Server server = strategy.selectServer(servers);
            if(server==null){
                throw new RejectedExecutionException("All the servers are down");
            }
            server.inc();
            try{
                return server.handleRequest(request);
            }finally {
                server.dec();
            }
        });
    }

    public void shutDown(){
        pool.shutdown();
    }
}
