package common;

public class Metrics {
    public long dfsVisits = 0;
    public long edgesSeen = 0;
    public long pushes = 0;
    public long pops = 0;
    public long relaxations = 0;
    public long nsTime = 0;

    public void reset() {
        dfsVisits = edgesSeen = pushes = pops = relaxations = nsTime = 0;
    }
}
