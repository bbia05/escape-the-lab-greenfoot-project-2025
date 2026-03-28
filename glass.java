import greenfoot.*;  
import java.util.ArrayList;
public class glass extends Actor
{
    public void updateImage(ArrayList<String> mix) 
    {
        if (mix.isEmpty()) 
        {
            setImage("glass.png"); 
        } 
        else 
        {
            String mixImage = String.join("_", mix) + ".png";
            setImage(mixImage);
        }
    }
}


