package com.loadbalancer;
import com.loadbalancer.core.HealthChecker;
import com.loadbalancer.core.LoadBalancer;
import com.loadbalancer.model.Server;
import com.loadbalancer.strategy.LeastConnectionsStrategy;
import com.loadbalancer.strategy.LoadBalancerStrategy;
import com.loadbalancer.strategy.RandomStrategy;
import com.loadbalancer.strategy.RoundRobinStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

/*
 * Demo runner for v2 + v3.
 *
 * - Starts a LB with multiple simulated nodes
 * - Starts HealthChecker that flips node.healthy flags periodically
 * - Fires many concurrent requests to demonstrate multithreading + failover
 *//**
 * Demo class to simulate load balancing.
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        int workerThreads = 8;
        int healthCheckIntervalMs = 2000;

        // Step 2: Choose a load balancing strategy
//        LoadBalancer lb = new LoadBalancer(new RoundRobinStrategy(),workerThreads);
        LoadBalancer lb = new LoadBalancer(new RandomStrategy(),workerThreads);

        // Add simulated backend nodes
        lb.addServer(new Server("127.0.0.1", 8001));
        lb.addServer(new Server("127.0.0.1", 8002));
        lb.addServer(new Server("127.0.0.1", 8003));

        // Start health checker thread
        HealthChecker healthThread = new HealthChecker(healthCheckIntervalMs);
        healthThread.start(lb.getServers());

        System.out.println("Started LB with 3 simulated backends. Using Round Robin strategy.");
        System.out.println("Press Ctrl+C to stop, or let demo finish.");

        // Fire a first wave of requests
        List<Future<String>> futures = new ArrayList<>();
        for (int i = 1; i <= 2000; i++) {
            futures.add(lb.handleAsync("/hello?req=" + i));
            Thread.sleep(5);
            if(futures.size()>=i){
                System.out.println("Async future response " + futures.get(i-1));
            }
        }

        // Print results for the first wave
        for (Future<String> f : futures) {
            try {
                System.out.println("resp -> " + f.get());
            } catch (Exception ex) {
                System.err.println("resp FAILED -> " + ex.getMessage());
            }
        }

//         Switch strategy to least-connections and send another wave
        System.out.println("\nSwitching to LeastConnectionsStrategy and sending another wave...\n");
        lb.setStrategy(new LeastConnectionsStrategy());

        futures.clear();
        for (int i = 1; i <= 300; i++) {
            futures.add(lb.handleAsync("/hello?phase=2&req=" + i));
            Thread.sleep(5);
        }

        //Print results for the second wave
        for (Future<String> f : futures) {
            try {
                System.out.println("resp -> " + f.get());
            } catch (Exception ex) {
                System.err.println("resp FAILED -> " + ex.getMessage());
            }
        }

        // Show simple metrics
        System.out.println("\nPer-node status/metrics:");
        for (Server n : lb.getServers()) {
            System.out.println("  " + n.metrics());
        }

        // Cleanup
        lb.shutDown();
        healthThread.stop();
        System.out.println("Demo finished.");
    }
}