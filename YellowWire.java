import greenfoot.*;
import java.util.List;
public class YellowWire extends Actor
{
    private boolean dragging = false;
    private int offsetX, offsetY;
    public void act() 
    {
        if (Greenfoot.mousePressed(this)) 
        {
            dragging = true;
            offsetX = getX() - Greenfoot.getMouseInfo().getX();
            offsetY = getY() - Greenfoot.getMouseInfo().getY();
        }
        if (Greenfoot.mouseDragged(this) && dragging) {
            int newX = Greenfoot.getMouseInfo().getX() + offsetX;
            int newY = Greenfoot.getMouseInfo().getY() + offsetY;
            setLocation(newX, newY);
            YellowTrail trail = new YellowTrail();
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
        if (getX() >= 522 && getX() <= 582 && getY() >= 330 && getY() <= 380) 
        {
            setLocation(547, 343);
        }
        else 
        {
            clearTrail();
            setLocation(37, 85);
        }
    }
    private void clearTrail() 
    {
        List<YellowTrail> trails = getWorld().getObjects(YellowTrail.class);
        for (YellowTrail trail : trails) 
        {
            getWorld().removeObject(trail);
        }
    }
}
