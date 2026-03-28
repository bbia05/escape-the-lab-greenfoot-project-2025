import greenfoot.*;
public class PurpleTrail extends Actor
{
    public PurpleTrail() 
    {
        setImage(new GreenfootImage(25, 25)); 
        getImage().setColor(Color.MAGENTA); 
        getImage().fillOval(0, 0, 25, 25);
    }
}