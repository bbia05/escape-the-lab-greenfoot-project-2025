import greenfoot.*;
public class PostItWorld extends World
{
    private boolean isMixerSolved;
    private boolean isPuzzleSolved;
    private boolean isWirePuzzleSolved;
    private boolean isButtonSolved;
    private boolean isChemicalLockSolved;
    public PostItWorld(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved) 
    {
        super(600,400,1);
         this.isPuzzleSolved = isPuzzleSolved;
        this.isMixerSolved = isMixerSolved;
        this.isChemicalLockSolved = isChemicalLockSolved;
        this.isButtonSolved = isButtonSolved;
        this.isWirePuzzleSolved = isWirePuzzleSolved;
        addObject(new BackButton(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 50, 50); 
    }
}
