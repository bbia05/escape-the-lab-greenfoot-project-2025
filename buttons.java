import greenfoot.*; 
public class buttons extends Actor
{
   private boolean isPuzzleSolved;
    private boolean isMixerSolved;
    private boolean isWirePuzzleSolved;
    private boolean isChemicalLockSolved;
    private boolean isButtonSolved;
    public buttons(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved ,boolean isButtonSolved) 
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
           Greenfoot.setWorld(new ButtonSequenceWorld(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved));
        }
    }
}
