import greenfoot.*;
import java.util.Arrays;

public class ChemicalLockWorld extends World {
    private String[] dialValues = {"H", "O", "Na", "Cl"};
    private int dial1Index = 0;
    private int dial2Index = 0;
    private boolean isMixerSolved;
    private boolean isPuzzleSolved;
    private boolean isWirePuzzleSolved;
    private boolean isButtonSolved;
    private boolean isChemicalLockSolved;
    public ChemicalLockWorld(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved) {
        super(600, 582, 1);
        this.isPuzzleSolved = isPuzzleSolved;
        this.isMixerSolved = isMixerSolved;
        this.isWirePuzzleSolved = isWirePuzzleSolved;
        this.isChemicalLockSolved = isChemicalLockSolved;
        this.isButtonSolved = isButtonSolved;
        addObject(new BackButton(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 127, 83);
        if(isChemicalLockSolved)
        {  
        Greenfoot.ask("You have already solved this puzzle");
        return;
        }
        if(!isChemicalLockSolved)
        {
        addObject(new Dial(1), 233, 159);
        addObject(new Dial(2), 360, 159);
        addObject(new LockMechanism(), 300, 239);
        }
    }
    public void updateDial(int dialNumber, int direction) {
        if (dialNumber == 1) {
            dial1Index = (dial1Index + direction + dialValues.length) % dialValues.length;
        } else if (dialNumber == 2) {
            dial2Index = (dial2Index + direction + dialValues.length) % dialValues.length;
        }
    }
    public void checkCombination() {
        if (dialValues[dial1Index].equals("Na") && dialValues[dial2Index].equals("Cl")) {
            isChemicalLockSolved = true;
            Greenfoot.ask("Correct! The safe is unlocked.");
        } else {
            Greenfoot.ask("Incorrect combination. Try again.");
        }
    }
    public boolean getChemicalLockSolved() {
        return isChemicalLockSolved;
    }
}
