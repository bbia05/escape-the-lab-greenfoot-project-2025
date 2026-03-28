import greenfoot.*;
public class blue extends Actor 
{
    public void act() 
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            ((ColorMixingWorld) getWorld()).addColor("blue");
        }
    }
}
