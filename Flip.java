import greenfoot.*;
public class Flip extends Actor
{
    public void act()
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            Greenfoot.setWorld(new ruless());
        }
    }
}
