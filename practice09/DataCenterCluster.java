package semester1.practice09;
import java.util.Arrays;

public class DataCenterCluster {
    private final String clusterLocation;
    private final ServerNode[] nodes;
    private int nodeCount;

    public DataCenterCluster(String clusterLocation, int maxNodes) {
        this.clusterLocation = clusterLocation;
        this.nodes = new ServerNode[maxNodes];
        this.nodeCount = 0;
    }

    public void addNode(ServerNode node) {
        if (node != null && nodeCount < nodes.length) nodes[nodeCount++] = node;
    }

    public boolean deployContainer(int requiredRamGb) {
        for (int i = 0; i < nodeCount; i++) {
            if (nodes[i].isOnline() && nodes[i].getFreeRamGb() >= requiredRamGb) {
                nodes[i].allocateRam(requiredRamGb);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Cluster[" + clusterLocation + ", nodes=" + Arrays.toString(Arrays.copyOf(nodes, nodeCount)) + "]";
    }
}
