import greenfoot.*;
public class flipPage extends Actor
{
   
    public void act()
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            Greenfoot.setWorld(new rules());
        }

    }
    public flipPage()
    {
        getImage().mirrorHorizontally();
    }
}
