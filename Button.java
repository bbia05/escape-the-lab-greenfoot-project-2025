import greenfoot.*;

public class Button extends Actor {
    private int index;
    private boolean isPressed = false;
    private GreenfootImage unpressedImage = new GreenfootImage("button_unpressed.png");
    private GreenfootImage pressedImage = new GreenfootImage("button_pressed.png");

    public Button(int index) {
        this.index = index;
        setImage(unpressedImage);
    }

    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            isPressed = !isPressed; 
            setImage(isPressed ? pressedImage : unpressedImage);
            ButtonSequenceWorld world = (ButtonSequenceWorld) getWorld();
            world.setButtonState(index, isPressed); 
        }
    }
}
