import greenfoot.*;
public class startbutton extends Actor
{
    public void act()
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            Greenfoot.setWorld(new LabRoomWorld(false, false, false, false, false));
        }
    }
}
