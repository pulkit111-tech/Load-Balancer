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
        int n = servers.size();
        if(servers.isEmpty())return null;
        for(int k=0;k<n;k++){  //trying for every server if any one is active
            int pos = Math.floorMod(index.getAndIncrement(),n);  //rounding to the next server by taking the result of idx % server.size();
            if(servers.get(pos).isAlive())
                return servers.get(pos);
        }

        //if all nodes are unhealthy or no server is present
        return null;
    }
}
