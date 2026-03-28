import greenfoot.*; 
public class Label extends Actor 
{
    private GreenfootImage textImage; 
    private int fontSize; 
    private Color textColor; 
    public Label(String text, int fontSize) 
    {
        this.fontSize = fontSize;
        this.textColor = Color.BLACK; 
        updateText(text); 
    }
    public void updateText(String text) 
    {
        textImage = new GreenfootImage(text, fontSize, textColor, new Color(0, 0, 0, 0)); 
        setImage(textImage); 
    }
    public void setTextColor(Color color) 
    {
        this.textColor = color; 
    }
}
