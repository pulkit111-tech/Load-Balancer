package com.loadbalancer.core;
import com.loadbalancer.model.Server;

import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


/**
 * Periodically checks each backend node and updates ServerNode.setHealthy().

 * We keep the check lightweight: call a simulated /health by asking node.isActive()
 * or by running a quick ping method. Since backends are simulated, we will simulate a small
 * "ping" decision based on a heuristic: if activeConnections too high, mark unhealthy temporarily.

 * In the real HTTP version (v4) we'll do an actual HTTP GET to node.url()/health and set based on response.
 */
public class HealthChecker{
    private final ScheduledExecutorService scheduler;
    int checkIntervalMs;
    public HealthChecker(int checkInterval){
        this.checkIntervalMs = checkInterval;
        scheduler = Executors.newSingleThreadScheduledExecutor(r->new Thread(r,"health-checker"));
    }

    //Start periodic health checks
    public void start(List<Server> servers){
        scheduler.scheduleAtFixedRate(()->{
            for(Server server: servers){
                boolean up = quickCheck(server);
                server.setAlive(up);
            }
        },0,checkIntervalMs,TimeUnit.MILLISECONDS);
    }

    /*
     * Basic quick-check strategy for simulated backends:
     * - If node currently has huge active connections, mark unhealthy (simulates overloaded).
     * - Otherwise, probabilistically mark unhealthy rarely to simulate flakiness.
     *
     * Replace with real HTTP ping in later versions.
     */
    private boolean quickCheck(Server server){
        if(server.getActiveConnections()>=20)return false;

        int r = (int)(Math.random()*100);
        return r!=0;
    }

    public void stop(){
        scheduler.shutdown();
    }

}
