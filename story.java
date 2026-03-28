import greenfoot.*; 
public class story extends Actor
{
    public void act()
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            Greenfoot.setWorld(new ruless());
        }
    }
}
