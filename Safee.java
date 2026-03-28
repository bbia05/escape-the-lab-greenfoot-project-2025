import greenfoot.*;
public class Safee extends Actor
{
    private boolean isMixerSolved;
    private boolean isPuzzleSolved;
    private boolean isWirePuzzleSolved;
    private boolean isButtonSolved;
    private boolean isChemicalLockSolved;
    public Safee(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved) 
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
            Greenfoot.setWorld(new ChemicalLockWorld(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved));
        }
    }
}
