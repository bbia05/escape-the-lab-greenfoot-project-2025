import greenfoot.*;

public class hint extends Actor {
    private int hintStep = 0;
    private int[][] hintLocations = {
        {455, 305}, {446, 157}, {434, 435}, {308, 129}, {378, 265}, {203, 236}, {580, 270}, {515, 198}, {405, 200}};
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            showNextHint();
        }
    }

    private void showNextHint() {
        if (hintStep < hintLocations.length) {
            HintMarker hintMarker = new HintMarker();
            getWorld().addObject(hintMarker, hintLocations[hintStep][0], hintLocations[hintStep][1]);

            hintStep++;
        }
    }
}
