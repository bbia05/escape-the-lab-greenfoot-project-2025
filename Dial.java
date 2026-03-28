import greenfoot.*;

public class Dial extends Actor {
    private String[] dialValues = {"H", "O", "Na", "Cl"};
    private int dialIndex = 0;
    private int dialNumber;

    public Dial(int dialNumber) {
        this.dialNumber = dialNumber;
        updateImage();
    }

    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            dialIndex = (dialIndex + 1) % dialValues.length;
            updateImage();
            ((ChemicalLockWorld) getWorld()).updateDial(dialNumber, 1);
        }
    }

    private void updateImage() {
        setImage(new GreenfootImage(dialValues[dialIndex], 30, Color.WHITE, Color.BLACK));
    }
}
