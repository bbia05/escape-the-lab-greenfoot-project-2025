import greenfoot.*;
public class Book extends Actor 
{
    private boolean isPuzzleSolved;
    private boolean isMixerSolved;
    private boolean isWirePuzzleSolved;
    private boolean isButtonSolved;
    private boolean isChemicalLockSolved;
    public Book(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved)
    {
        this.isPuzzleSolved = isPuzzleSolved;
        this.isMixerSolved = isMixerSolved;
        this.isButtonSolved = isButtonSolved;
        this.isChemicalLockSolved = isChemicalLockSolved;
        this.isWirePuzzleSolved = isWirePuzzleSolved;
    }
    public void act() 
    {
        if (Greenfoot.mouseClicked(this)) 
        {
            Greenfoot.setWorld(new BookWorld(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved));
        }
    }
}
