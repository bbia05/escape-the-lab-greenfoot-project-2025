import greenfoot.*;

public class SecondCheckButton extends Actor {
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            ButtonSequenceWorld world = (ButtonSequenceWorld) getWorld();
            world.checkPattern();          }
    }
}
