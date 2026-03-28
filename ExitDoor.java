import greenfoot.*;

public class ExitDoor extends Actor {

    public void act() {
        if (Greenfoot.mouseClicked(this)) {

            Greenfoot.setWorld(new FinalWorld());
        }
    }
}
