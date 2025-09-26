package byow.Core;

import byow.TileEngine.TETile;

public class Avatar {
    private Point position;
    private TETile world;
    public Avatar(Point position, TETile world){
        this.position = position;
        this.world = world;
    }
}
