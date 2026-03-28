import greenfoot.*;
public class YellowTrail extends Actor
{
    public YellowTrail() {
        setImage(new GreenfootImage(25, 25)); 
        getImage().setColor(Color.YELLOW); 
        getImage().fillOval(0, 0, 25, 25); 
    }
}
