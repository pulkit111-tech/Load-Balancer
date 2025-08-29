# Load Balancer in Core Java

## 📌 Project Overview
This project is a **custom Load Balancer implementation in Core Java** designed to demonstrate backend system design concepts like **request distribution strategies, server management, and failover handling**.


---
## 🚀 Features
- Implements **3 Load Balancing Strategies**:
    1. **Round Robin** – Each server is selected in a circular order.
    2. **Random Selection** – Requests are distributed randomly among servers.
    3. **Least Connections** – Server with the fewest active connections gets the request (efficient for uneven workloads).

- **Server Simulation** – Each server tracks its active connections and request handling.
- **Thread-Safe Design** – Uses synchronization to avoid concurrency issues.
- **Easy Extensibility** – Adding new strategies is simple via the `LoadBalancerStrategy` interface.


- **Multithreading Support** – multiple requests handled in parallel.

- **Health Checker** – skips unhealthy servers.

- **Atomic Counters** – for safe concurrent connection tracking.


---

## 🛠️ Tech Stack
- **Language**: Java 17.0.6
- **Build Tool**: Gradle (can also run without Gradle/Maven, just plain Java files)
- **IDE**: IntelliJ IDEA (recommended)

---

▶️ Run Instructions

Clone the repository:

- Step 1: git clone https://github.com/pulkit111-tech/Load-Balancer.git

- Step 2: Open in IntelliJ IDEA.

- Step 3: Run Main.java.

📌 Example Output
[S1] Handling request for Req 10
[S1] Finished request: Req 10
Request -- Req 9 can't be handled as the server S2 is down.
[S3]Handling request for Req 8
[Health Checker] S1 is Up
[Health Checker] S2 is Up
...

🔮 Future Enhancements

- **Weighted Round Robin**

- **Priority Queue optimization for Least Connections**

- **REST API interface**