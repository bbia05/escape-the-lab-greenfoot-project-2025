import greenfoot.*;

public class LockMechanism extends Actor {
    public LockMechanism() {
        setImage(new GreenfootImage("Check", 30, Color.WHITE, Color.BLACK));
    }
    
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            ((ChemicalLockWorld) getWorld()).checkCombination();
        }
    }
}
