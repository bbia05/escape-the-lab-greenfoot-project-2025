import greenfoot.*;
public class CheckButton extends Actor
{
   public void act() 
   {
        if (Greenfoot.mouseClicked(this)) 
        {
            ((ColorMixingWorld) getWorld()).checkCompletion();
        }
    }
}
