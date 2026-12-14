package semester1.practice12;

import java.util.Objects;

public class ServerNode implements Comparable<ServerNode> {
    private final String hostName;
    private final int pingMs;
    private final double cpuLoad;

    public ServerNode(String hostName, int pingMs, double cpuLoad) {
        this.hostName = hostName;
        this.pingMs = pingMs;
        this.cpuLoad = cpuLoad;
    }

    public String getHostName() {
        return hostName;
    }

    public int getPingMs() {
        return pingMs;
    }

    public double getCpuLoad() {
        return cpuLoad;
    }

    @Override
    public int compareTo(ServerNode other) {
        int cmp = Integer.compare(this.pingMs, other.pingMs);
        if (cmp != 0) return cmp;
        return this.hostName.compareTo(other.hostName);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ServerNode other)) return false;
        return pingMs == other.pingMs && Objects.equals(hostName, other.hostName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hostName, pingMs);
    }

    @Override
    public String toString() {
        return hostName + " (ping=" + pingMs + "ms, cpu=" + cpuLoad + "%)";
    }
}
