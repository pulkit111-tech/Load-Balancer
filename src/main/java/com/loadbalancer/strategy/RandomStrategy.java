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
        return servers.stream().filter(Server::isAlive).
                skip(ThreadLocalRandom.current().nextInt(
                        (int)servers.stream().filter(Server::isAlive).count())).findFirst().
                orElseThrow(()->new RuntimeException("All the servers are dead"));

    }
}
