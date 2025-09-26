package byow.Core;

import byow.TileEngine.TETile;
import byow.TileEngine.Tileset;

import java.util.*;

public class Rooms {
    private static final int WIDTH = 70;
    private static final int HEIGHT = 40;
    private static final int maxRooms = 10;
    public Random position = new Random();
    public Random W = new Random();
    public Random H = new Random();
    private int startX;
    private int startY;
    private int ranW;
    private int ranH;

    public  Point delpoint;
    public static ArrayList<Point> points = new ArrayList<Point>();

    public Rooms() {
        startX = position.nextInt(70);
        startY = position.nextInt(40);
        ranW = W.nextInt(5, 10);
        ranH = H.nextInt(5, 10);
    }

    public void createRoom(TETile[][] world) {
        if (startX + ranW < WIDTH && startY + ranH < HEIGHT) {
            Pair bottomleftpoint = new Pair(startX - 3, startY - 3);
            Pair toprightrightpoint = new Pair(startX + ranW - 3, startY + ranH - 3);
            Point p = new Point(bottomleftpoint, toprightrightpoint);
            delpoint = p;
            points.add(p);

            for (int xPos = startX; xPos < startX + ranW; xPos++) {
                for (int yPos = startY; yPos < startY + ranH; yPos++) {
                    world[xPos][yPos] = Tileset.WALL;
                }
            }

            for (int xPos = startX + 1; xPos < startX + ranW - 1; xPos++) {
                for (int yPos = startY + 1; yPos < startY + ranH - 1; yPos++) {
                    world[xPos][yPos] = Tileset.FLOOR;
                }
            }
        }

    }
    public Boolean checkOverlap(ArrayList<Point> arr){
        for (int i = 0; i < arr.size()- 1; i++) {
            for(int j = i + 1; j < arr.size(); j++) {
                Point firstpoint = arr.get(i);
                Point other = arr.get(j);
                Boolean b = firstpoint.Overlaps(other);
                if (b) {
                    return true;
                }
            }
        }
        return false;
    }
    public int getsizeofpoint(){
        return points.size();
    }
    public void connectrooms(TETile[][] world) {
        Pair ftop = null;
        Pair otop = null;
        if (points.size() <= 1) {
           return;
        }
        for (int i = 0; i < points.size() - 1; i++) {
            for(int j = i; j < points.size(); j++) {
                Point firstpoint = points.get(i);
                Point other = points.get(j);
                ftop = firstpoint.getTop();
                otop = other.getTop();
            }
        }
        int ftopX = ftop.getFirst();
        int otopX = otop.getFirst();
        int ftopY = ftop.getSecond();
        int otopY = otop.getSecond();
        int X = Math.max(ftopX, otopX);
        int minX = Math.min(ftopX,otopX);
        int Y = Math.max(ftopY, otopY);
        int minY = Math.min(ftopY, otopY);

        for (int i = minX; i <= X; i++) {
            world[i][ftopY] = Tileset.FLOOR;
            hallwayWallsX(world, minX, X, ftopY);
                }
        for (int i = minX; i <= X; i++){
            world[i][otopY] = Tileset.FLOOR;
            hallwayWallsX(world, minX, X, otopY);
        }
        for(int s = minY; s <= Y; s++){
            world[ftopX][s] = Tileset.FLOOR;
            hallwayWallsY(world, minY, Y, ftopX);
        }
        for(int k = minY; k <= Y; k++){
            world[otopX][k] = Tileset.FLOOR;
            hallwayWallsY(world, minY, Y, otopX);
        }

    }

    public void hallwayWallsX(TETile[][] world, int Xmin, int Xmax, int p){
       for(int i = Xmin; i <= Xmax; i++){
           if(world[i][p + 1].character() != Tileset.FLOOR.character()){
               world[i][p + 1] = Tileset.WALL;
           }
       }
       for(int i = Xmin; i <= Xmax; i++){
           if(world[i][p - 1].character() != Tileset.FLOOR.character()){
               world[i][p - 1] = Tileset.WALL;
           }
       }
    }
    public void hallwayWallsY(TETile[][] world, int yMin, int yMax, int p){
        for(int i = yMin - 1; i <= yMax + 1; i++){
            if(world[p - 1][i].character() != Tileset.FLOOR.character()){
                world[p - 1][i] = Tileset.WALL;
            }
        }
        for (int i = yMin - 1; i <= yMax + 1; i++){
            if(world[p + 1][i].character() != Tileset.FLOOR.character()){
                world[p + 1][i] = Tileset.WALL;
            }
        }
    }
    }



