package byow.Core;

import byow.TileEngine.TERenderer;
import byow.TileEngine.TETile;
import byow.TileEngine.Tileset;
import java.util.*;



public class ZeldaMain {
    private static final int WIDTH = 70;
    private static final int HEIGHT = 40;
    private static TETile[][] world;
    private static final int maxRooms = 10;

    public static void Room() {
        world = new TETile[WIDTH][HEIGHT];
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                world[x][y] = Tileset.NOTHING;
            }
        }

        TERenderer ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);
        int overlapCount = 0;
        Rooms r = new Rooms();
        ArrayList<ArrayList<Point>> pArray = new ArrayList<>();
        while (pArray.size() < maxRooms) {
            r = new Rooms();
            r.createRoom(world);
            if (overlapCount != 5) {
                if (r.checkOverlap(r.points)) {
                    overlapCount++;
                    continue;
                } else {
                    pArray.add(r.points);
                }
            }else{
                break;
            }
            r.connectrooms(world);
            ter.renderFrame(world);
            System.out.print(r.points.size());
        }
        System.out.println(pArray.size());
        //if(pArray.size() <= 4){

           // r = new Rooms();
          //  r.points.clear();
           // reset(world);
        //}
    }
    public static void reset(TETile[][] world){
        Room();
        TERenderer ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);
        int overlapCount = 0;
        Rooms r = new Rooms();
        ArrayList<ArrayList<Point>> pArray = new ArrayList<>();
        while (r.points.size() < maxRooms) {
            r = new Rooms();
            r.createRoom(world);
            if (overlapCount != 20) {
                if (r.checkOverlap(r.points)) {
                    overlapCount++;
                    continue;
                } else {
                    pArray.add(r.points);
                }
            }else{
                reset(world);
            }
            r.connectrooms(world);
            ter.renderFrame(world);
            System.out.print(r.points.size());
        }

    }
}









