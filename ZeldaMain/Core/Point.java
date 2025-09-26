package byow.Core;

import java.util.HashSet;

public class Point {

    Pair bottom;
    Pair top;

    Point(Pair bottom, Pair top){
        this.bottom = bottom;
        this.top = top;
    }

    public Pair getBottom(){
        return bottom;
    }
    public Pair getTop() {
        return top;
    }
    public boolean Overlaps(Point this, Point other){
        Pair one_bottom = this.getBottom();
        Pair one_top = this.getTop();
        Pair other_bottom = other.getBottom();
        Pair other_top = other.getTop();
        if (one_top.getSecond() < other_bottom.getSecond() || one_bottom.getSecond() > other_top.getSecond()) {
            return false;
        }
        if (one_top.getFirst() < other_bottom.getFirst() || one_bottom.getFirst() > other_top.getFirst()){
            return false;
        }
        return true;
    }
}
