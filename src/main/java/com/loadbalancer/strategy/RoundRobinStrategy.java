package com.loadbalancer.strategy;
import com.loadbalancer.model.Server;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Round Robin Algorithm:
 * Distributes requests sequentially across servers.
 */
public class RoundRobinStrategy implements LoadBalancerStrategy{
    private final AtomicInteger index = new AtomicInteger(0);

    @Override
    public Server selectServer(List<Server> servers){
        int pos = Math.floorMod(index.getAndIncrement(),servers.size());  //rounding to the next server
        return servers.get(pos);
    }
}
