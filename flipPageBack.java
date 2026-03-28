import greenfoot.*;
public class flipPageBack extends Actor
{
    public void act()
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            Greenfoot.setWorld(new start());
        }
    }
}
