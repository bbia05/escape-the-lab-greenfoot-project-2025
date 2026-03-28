import greenfoot.*;
import java.util.List;
public class RedWire extends Actor
{
    private boolean dragging = false;
    private int offsetX, offsetY;
    public void act() 
    {
        if (Greenfoot.mousePressed(this)) {
            dragging = true;
            offsetX = getX() - Greenfoot.getMouseInfo().getX();
            offsetY = getY() - Greenfoot.getMouseInfo().getY();
        }
        if (Greenfoot.mouseDragged(this) && dragging) 
        {
            int newX = Greenfoot.getMouseInfo().getX() + offsetX;
            int newY = Greenfoot.getMouseInfo().getY() + offsetY;
            setLocation(newX, newY);
            RedTrail trail = new RedTrail();
            getWorld().addObject(trail, newX, newY);
        }
        if (Greenfoot.mouseClicked(this)) 
        {
            dragging = false;
            checkIfPlacedCorrectly();
        }
    }
    public void checkIfPlacedCorrectly() 
    {
        if (getX() >= 522 && getX() <= 582 && getY() >= 60 && getY() <= 130) 
        {
            setLocation(547, 95);
        }
        else 
        {   
            clearTrail();
            setLocation(40, 335);
        }
    }
    private void clearTrail() 
    {
        List<RedTrail> trails = getWorld().getObjects(RedTrail.class);
        for (RedTrail trail : trails) 
        {
            getWorld().removeObject(trail);
        }
    }
}