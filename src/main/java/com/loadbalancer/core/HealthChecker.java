package com.loadbalancer.core;
import com.loadbalancer.model.Server;

import java.util.List;
import java.util.Random;

public class HealthChecker implements Runnable{
    private List<Server> servers;
    private Random random = new Random();

    public HealthChecker(List<Server> servers){
        this.servers = servers;
    }

    @Override
    public void run(){
        while(true){
            for(Server server: servers){
                // Randomly simulate server health (70% chance alive)
                boolean alive = random.nextInt(10)<7;
                server.setAlive(alive);
                System.out.println("[Health Checker] "+ server.getName() + " is "+(alive?"Up":"Down"));
            }
            try{
                Thread.sleep(3000); //health check every 3 seconds.
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
