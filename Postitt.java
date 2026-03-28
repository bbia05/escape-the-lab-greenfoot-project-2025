import greenfoot.*;
public class Postitt extends Actor
{
    private boolean isMixerSolved;
    private boolean isPuzzleSolved;
    private boolean isWirePuzzleSolved;
    private boolean isButtonSolved;
    private boolean isChemicalLockSolved;
    public Postitt(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved)
    {
        this.isPuzzleSolved = isPuzzleSolved;
        this.isChemicalLockSolved = isChemicalLockSolved;
        this.isMixerSolved = isMixerSolved;
        this.isWirePuzzleSolved = isWirePuzzleSolved;
        this.isButtonSolved = isButtonSolved;
    }
    public void act() 
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            Greenfoot.setWorld(new PostItWorld(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved));
        }
    }
}
