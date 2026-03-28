import greenfoot.*;
import java.util.List;
public class PurpleWire extends Actor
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
        if (Greenfoot.mouseDragged(this) && dragging) 
        {
            int newX = Greenfoot.getMouseInfo().getX() + offsetX;
            int newY = Greenfoot.getMouseInfo().getY() + offsetY;
            setLocation(newX, newY);
            PurpleTrail trail = new PurpleTrail(); 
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
        if (getX() >= 522 && getX() <= 582 && getY() >= 430 && getY() <= 480) 
        {
            setLocation(547, 465); 
        }
        else 
        {
            clearTrail();
            setLocation(39, 457); 
        }
    }
        private void clearTrail() 
    {
        List<PurpleTrail> trails = getWorld().getObjects(PurpleTrail.class);
        for (PurpleTrail trail : trails) 
        {
            getWorld().removeObject(trail);
        }
    }
}

