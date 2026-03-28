import greenfoot.*;
public class PlayAgain extends Actor
{
    public void act()
    {
         if (Greenfoot.mouseClicked(this)) 
        {
            Greenfoot.setWorld(new start());
        }
    }
}
