import greenfoot.*;
public class yellow extends Actor 
{
    public void act() 
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            ((ColorMixingWorld) getWorld()).addColor("yellow");
        }
    }
}
