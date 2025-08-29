package com.loadbalancer.strategy;

import com.loadbalancer.model.Server;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Random Algorithm:
 * Selects a random server for every request.
 */
public class RandomStrategy implements LoadBalancerStrategy{
    @Override
    public Server selectServer(List<Server> servers){
        int idx = ThreadLocalRandom.current().nextInt(servers.size());
        return servers.get(idx);
    }
}
