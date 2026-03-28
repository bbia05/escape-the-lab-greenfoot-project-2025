import greenfoot.*; 
public class reset extends Actor 
{
    public void act()
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            ((ColorMixingWorld) getWorld()).resetMix();
        }
    }
}

