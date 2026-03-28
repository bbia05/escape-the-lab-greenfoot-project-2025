import greenfoot.*;
public class BlueTrail extends Actor
{
    public BlueTrail() {
        setImage(new GreenfootImage(25, 25)); 
        getImage().setColor(Color.BLUE); 
        getImage().fillOval(0, 0, 25, 25); 
    }
}
