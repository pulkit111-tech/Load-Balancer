package com.loadbalancer.strategy;
import com.loadbalancer.model.Server;

import java.util.List;

/**
 * Strategy interface for load balancing.
 * Different algorithms implement this interface.
 */
public interface LoadBalancerStrategy {
    //Abstract function to select server from the list that is coming from loadBalancer <-- main
    Server selectServer(List<Server> servers);
}
