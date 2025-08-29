package com.loadbalancer.core;

import com.loadbalancer.model.Server;
import com.loadbalancer.strategy.LoadBalancerStrategy;

import java.util.List;

/**
 * Load Balancer class that delegates server selection
 * to whichever strategy is required.
 */
public class LoadBalancer {
    private final List<Server> servers;
    private final LoadBalancerStrategy strategy;

    public LoadBalancer(List<Server> servers, LoadBalancerStrategy strategy){
        this.servers = servers;
        this.strategy = strategy;
    }

    /*
     * Accepts a request and routes it to a server based on the strategy.
     */

    public void handleRequest(String request) {
        synchronized (this) {  //ensure thread safety
            Server server = strategy.selectServer(servers);
            if(server!=null && server.getAlive()){
                server.handleRequest(request);
            } else {
                System.out.println("Request -- "+ request+ " can't be handled as the server " + server.getName() + " is down.");
            }
        }
    }
}
