package com.loadbalancer.strategy;
import java.util.List;
import com.loadbalancer.model.Server;

/**
 * Least Connections Algorithm:
 * Always selects the server with the fewest active connections.
 */
public class LeastConnectionsStrategy implements LoadBalancerStrategy {
    @Override
    public Server selectServer(List<Server> servers){
        return servers.stream().filter(Server::isAlive).
                min((s1,s2) -> Integer.compare
                        (s1.getActiveConnections(),s2.getActiveConnections())).
                orElseThrow(()->new RuntimeException("No servers available"));
    }
}
