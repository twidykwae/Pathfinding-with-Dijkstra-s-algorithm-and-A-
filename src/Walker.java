import java.util.Iterator;

/**
 * Walker takes an Iterable of Coords and simulates an individual
 * walking along the path over the given Terrain
 */
public class Walker {

    private Terrain terrain;
    private Iterator<Coord> pathIter;
    private Coord current;
    private boolean done;
    public Walker(Terrain terrain, Iterable<Coord> path) {
        this.terrain = terrain;
        this.pathIter = path.iterator();
        if (pathIter.hasNext())
            current = pathIter.next();
        done = false;
    }

    public Coord getLocation() {
        return current;
    }

    public boolean doneWalking() {
        return done;
    }

    public void advance(float byTime) {
        if (done) return;

        if (byTime <= 0) return;

        if (pathIter.hasNext()){
            current = pathIter.next();
        }else{
            done = true;
        }
    }

}
