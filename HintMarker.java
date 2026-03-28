import greenfoot.*;
public class HintMarker extends Actor {
    private int timer = 120; 
    public HintMarker() {
        setImage(new GreenfootImage("circle.png")); 
    }

    public void act() {
        timer--;
        if (timer <= 0) {
            getWorld().removeObject(this);
        }
    }
}
