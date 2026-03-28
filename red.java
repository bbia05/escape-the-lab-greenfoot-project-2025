import greenfoot.*;
public class red extends Actor 
{
    public void act() 
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            ((ColorMixingWorld) getWorld()).addColor("red");
        }
    }
}
