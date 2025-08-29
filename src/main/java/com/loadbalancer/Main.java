package com.loadbalancer;
import com.loadbalancer.core.HealthChecker;
import com.loadbalancer.core.LoadBalancer;
import com.loadbalancer.model.Server;
import com.loadbalancer.strategy.LeastConnectionsStrategy;
import com.loadbalancer.strategy.LoadBalancerStrategy;
import com.loadbalancer.strategy.RandomStrategy;
import com.loadbalancer.strategy.RoundRobinStrategy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Demo class to simulate load balancing.
 */
public class Main {
    public static void main(String[] args) {
        //Step 1: Create Servers
        Server s1 = new Server("S1");
        Server s2 = new Server("S2");
        Server s3 = new Server("S3");
        Server s4 = new Server("S4");

        List<Server> servers = Arrays.asList(s1,s2,s3,s4);

        // Step 2: Choose a load balancing strategy
         LoadBalancerStrategy strategy = new RoundRobinStrategy();
        //LoadBalancerStrategy strategy = new LeastConnectionsStrategy();
        //LoadBalancerStrategy strategy = new RandomStrategy();

        // Start health checker thread
        Thread healthThread = new Thread(new HealthChecker(servers));
        healthThread.setDaemon(true); // background thread
        healthThread.start();

        LoadBalancer lb = new LoadBalancer(servers,strategy);

        // Step 4: Simulate requests
        for (int i = 1; i <= 10; i++) {
            String req = "Req "+i;
            Thread client = new Thread(()->lb.handleRequest(req));  //Parallel execution of requests to simulate multithreading env
            client.start();

            try{
                Thread.sleep(300);  //stagger requests
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}