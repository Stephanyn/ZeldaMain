package byow.Core;

import byow.TileEngine.TERenderer;
import byow.TileEngine.TETile;
import edu.princeton.cs.algs4.StdDraw;
import java.awt.*;


public class Engine {
    private Avatar zelda;
    private String player;
    private String seed;
    TERenderer ter = new TERenderer();
    /* Feel free to change the width and height. */
    public static final int WIDTH = 70;
    public static final int HEIGHT = 40;
    // private StringBuilder builder;
    private TETile[][] world = new TETile[WIDTH][HEIGHT];
    private boolean menu;

    public Engine(){
        world = null;
        seed = "";
        player = "";
        menu = false;
        ter = new TERenderer();
        ter.initialize(WIDTH,HEIGHT);
        TETile[][] finalWorldFrame = new TETile[WIDTH][HEIGHT];
    }

    private void displayMenu() {
        System.out.println("==== MENU ====");
        System.out.println("N - New Game");
        System.out.println("L - Load Game");
        System.out.println("Q - Quit");
        menu = true;
    }

    /**
     * Method used for exploring a fresh world. This method should handle all inputs,
     * including inputs from the main menu.
     */
    public void interactWithKeyboard() {
    }

    /**
     * Method used for autograding and testing your code. The input string will be a series
     * of characters (for example, "n123sswwdasdassadwas", "n123sss:q", "lwww". The engine should
     * behave exactly as if the user typed these characters into the engine using
     * interactWithKeyboard.
     * <p>
     * Recall that strings ending in ":q" should cause the game to quite save. For example,
     * if we do interactWithInputString("n123sss:q"), we expect the game to run the first
     * 7 commands (n123sss) and then quit and save. If we then do
     * interactWithInputString("l"), we should be back in the exact same state.
     * <p>
     * In other words, running both of these:
     * - interactWithInputString("n123sss:q")
     * - interactWithInputString("lww")
     * <p>
     * should yield the exact same world state as:
     * - interactWithInputString("n123sssww")
     *
     * @param input the input string to feed to your program
     * @return the 2D TETile[][] representing the state of the world
     */
    public TETile[][] interactWithInputString(String input) {
        // TODO: Fill out this method so that it run the engine using the\

        TETile[][] finalWorldFrame = new TETile[WIDTH][HEIGHT];
        seed = "";
        finalWorldFrame = null;
        input.chars()
                .map(Character::toUpperCase)
                .forEach(this::processKey);
        return finalWorldFrame;
    }

    private void processKey(int key) {
        switch (key) {
            case 'N':
                newWorld();
                break;
            case 'S':
                finalizeSeed();
                break;
            default:
                if (Character.isDigit(key)) {
                    seed += (char) key;
                    System.out.printf("Seed entered so far: %s%n", seed);
                }
                break;
        }
    }

    private void newWorld() {
        seed = "";
        System.out.println("Enter a random seed for world generation:");
        menu = false;
    }

    private void loadWorld() {
        System.out.println("Loading world...");
        menu = false;
    }

    private void finalizeSeed() {
        if (seed.isEmpty()) {
            System.out.println("Seed not entered");
        } else {
            long seedVal = Long.parseLong(seed);
            if (seedVal < 0 || seedVal > 9223372036854775807L) {
                System.out.println("Invalid seed entered");
            } else {
                world = new TETile[0][];
                System.out.println("World generated successfully");
            }
        }
        seed = "";


    }
    public void main(String[] args) {
        TERenderer ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);

        ter.renderFrame(interactWithInputString("k"));
    }
}




// passed in as an argument, and return a 2D tile representation of the
        // world that would have been drawn if the same inputs had been given
        // to interactWithKeyboard().
        //
        // See proj3.byow.InputDemo for a demo of how you can make a nice clean interface
        // that works for many different input types.\

        //  StringInputDevice sDevice = new StringInputDevice(input);
        // builder = new StringBuilder();
        //char c = sDevice.getNextKey();
        //while(sDevice.possibleNextInput() && c!='n' || c!='N'){
        //  c = sDevice.getNextKey();
        ///}
        //if(c != 'n' || c != 'N'){
        //  throw new IllegalArgumentException();
        //}
        //builder.append('n');
        //c = sDevice.getNextKey();
        //StringBuilder stringB = new StringBuilder();
        //while(sDevice.possibleNextInput() && c!='s' || c!='S'){
        //  stringB.append(c);
        //c = sDevice.getNextKey();
        ///}
        //if(c!='s' || c!='S'){
        //  throw new IllegalArgumentException();
        //}


        //}
//}

