import greenfoot.*;
import java.util.List;
public class BlueWire extends Actor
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
            BlueTrail trail = new BlueTrail();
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
        if (getX() >= 512 && getX() <= 592 && getY() >= 186 && getY() <= 246) 
        {
            setLocation(552, 216); 
        }
        else 
        {
            clearTrail();
            setLocation(37, 212); 
        }
    }
    private void clearTrail() 
    {
        List<BlueTrail> trails = getWorld().getObjects(BlueTrail.class);
        for (BlueTrail trail : trails) 
        {
            getWorld().removeObject(trail);
        }
    }
}
