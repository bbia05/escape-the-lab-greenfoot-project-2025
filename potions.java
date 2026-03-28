import greenfoot.*;
public class potions extends Actor
{
    private boolean isPuzzleSolved;
    private boolean isMixerSolved;
    private boolean isWirePuzzleSolved;
    private boolean isChemicalLockSolved;
    private boolean isButtonSolved;
    public potions(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved) 
    {
        this.isPuzzleSolved = isPuzzleSolved;
        this.isMixerSolved = isMixerSolved;
        this.isChemicalLockSolved = isChemicalLockSolved;
        this.isWirePuzzleSolved = isWirePuzzleSolved;
        this.isButtonSolved = isButtonSolved;
    }
    public void act() 
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            Greenfoot.setWorld(new ColorMixingWorld(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved));
        }
    }
}
