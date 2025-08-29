package com.loadbalancer.strategy;
import com.loadbalancer.model.Server;

import java.util.List;

/**
 * Strategy interface for load balancing.
 * Different algorithms implement this interface.
 */
public interface LoadBalancerStrategy {
    //Fucnction
    Server selectServer(List<Server> servers);
}
