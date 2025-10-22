import java.lang.IndexOutOfBoundsException;
import java.lang.IllegalArgumentException;
import java.util.*;

/**
 * Pathfinder uses A* search to find a near optimal path
 * between two locations with given terrain.
 */
public class Pathfinder {
    private Terrain terrain;
    private Coord start, end;
    private float heuristicWeight;
    private boolean pathFound;
    private float pathCost;
    private int searchSize;
    private List<Coord> pathSolution;
    private Set<Coord> searched;

    /**
     * PFNode will be the key for MinPQ
     */
    private class PFNode implements Comparable<PFNode> {
        Coord loc;
        PFNode from;
        float gCost;
        float fCost;

        public PFNode(Coord loc, PFNode fromNode) {
            this.loc = loc;
            this.from = fromNode;

            if (fromNode == null) {
                this.gCost = 0;
            } else {
                // computeTravelCost may throw if loc/fromNode.loc out of bounds, but callers ensure bounds
                this.gCost = fromNode.gCost + terrain.computeTravelCost(fromNode.loc, loc);
            }

            // Defensive: if end is not set yet, don't call computeDistance on null
            if (end == null) {
                this.fCost = this.gCost; // fallback until end is set
            } else {
                float h = terrain.computeDistance(loc, end);
                this.fCost = this.gCost + heuristicWeight * h;
            }
        }


        public float getCost(float heuristic) {
            return gCost + heuristic * terrain.computeDistance(loc, end);
        }

        public Iterable<PFNode> neighbors() {
            List<PFNode> result = new ArrayList<>();
            int i = loc.getI();
            int j = loc.getJ();

            int[][] directions = {
                    {-1, 0}, // up
                    {1, 0},  // down
                    {0, -1}, // left
                    {0, 1}   // right
            };

            for (int[] d : directions) {
                int ni = i + d[0];
                int nj = j + d[1];

                if (ni >= 0 && nj >= 0 && ni < terrain.getN() && nj < terrain.getN()) {
                    Coord n = new Coord(ni, nj);
                    result.add(new PFNode(n, this));
                }
            }
            return result;
        }

        public int compareTo(PFNode that) {
            return Float.compare(this.fCost, that.fCost);
        }
    }

    public Pathfinder(Terrain terrain) {
        this.terrain = terrain;
        this.heuristicWeight = 1;
        this.pathFound = false;
        this.pathSolution = new ArrayList<>();
        this.searched = new HashSet<>();
    }

    public void setPathStart(Coord loc) {
        this.start = loc;
    }

    public Coord getPathStart() {
        return start;
    }

    public void setPathEnd(Coord loc) {
        this.end = loc;
    }

    public Coord getPathEnd() {
        return end;
    }

    public void setHeuristic(float v) {
        this.heuristicWeight = v;
    }

    public float getHeuristic() {
        return heuristicWeight;
    }

    public void resetPath() {
        pathFound = false;
        pathSolution.clear();
        searched.clear();
        pathCost = 0;
        searchSize = 0;
    }

    public void computePath() {
            resetPath();
            if (start == null || end == null) {
                System.out.println("Start or end not set, returning.");
                return;
            }

            System.out.println(">>> start and end are okay");

            int N = terrain.getN();
            boolean[][] visited = new boolean[N][N]; // <-- track visited positions
            PriorityQueue<PFNode> open = new PriorityQueue<>();
            Map<Coord, Float> costSoFar = new HashMap<>();

            PFNode startNode = new PFNode(start, null);
            startNode.gCost = 0;
            startNode.fCost = terrain.computeDistance(start, end);
            open.add(startNode);
            costSoFar.put(start, 0f);

            while (!open.isEmpty()) {
                PFNode current = open.poll();
                int ci = current.loc.getI();
                int cj = current.loc.getJ();

                if (visited[ci][cj]) continue;  // skip if already visited
                visited[ci][cj] = true;         // mark as visited
                searched.add(current.loc);
                searchSize++;


                if (current.loc.equals(end)) {
                    pathFound = true;
                    reconstructPath(current);
                    pathCost = terrain.computeTravelCost(pathSolution);
                    System.out.println(">>> Path found!");
                    return;
                }

                // explore 4-directional neighbors
                int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
                for (int[] d : dirs) {
                    int ni = ci + d[0];
                    int nj = cj + d[1];

                    if (ni < 0 || nj < 0 || ni >= N || nj >= N) continue;
                    if (visited[ni][nj]) continue; // skip if neighbor already visited

                    Coord next = new Coord(ni, nj);
                    float newCost = costSoFar.get(current.loc) + terrain.computeTravelCost(current.loc, next);

                    if (!costSoFar.containsKey(next) || newCost < costSoFar.get(next)) {
                        costSoFar.put(next, newCost);
                        float priority = newCost + heuristicWeight * terrain.computeDistance(next, end);
                        PFNode neighbor = new PFNode(next, current);
                        neighbor.gCost = newCost;
                        neighbor.fCost = priority;
                        open.add(neighbor);
                    }
                }
            }

            System.out.println(">>> No path found");
            pathFound = false;

    }

    private void reconstructPath(PFNode node) {
        LinkedList<Coord> path = new LinkedList<>();
        while (node != null) {
            path.addFirst(node.loc);
            node = node.from;
        }
        pathSolution = path;
    }

    public boolean foundPath() {
        return pathFound;
    }

    public float getPathCost() {
        return pathCost;
    }

    public int getSearchSize() {
        return searchSize;
    }

    public Iterable<Coord> getPathSolution() {
        return pathSolution;
    }

    public boolean wasSearched(Coord loc) {
        return searched.contains(loc);
    }
}
