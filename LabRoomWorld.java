import greenfoot.*;
import java.util.List;
public class LabRoomWorld extends World {
    private boolean isMixerSolved;
    private boolean isPuzzleSolved;
    private boolean isWirePuzzleSolved;
    private boolean isButtonSolved;
    private boolean isChemicalLockSolved;
    public static boolean returningFromLab = false;
    private int solvedCount = 0;
    private hint hint;
    private int hintStep = 0;
    private GreenfootImage[] hintCircles;
    public LabRoomWorld(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved) {
        super(800, 457, 1);
        this.isPuzzleSolved = isPuzzleSolved;
        this.isMixerSolved = isMixerSolved;
        this.isWirePuzzleSolved = isWirePuzzleSolved;
        this.isChemicalLockSolved = isChemicalLockSolved;
        this.isButtonSolved = isButtonSolved;
        returningFromLab = true;
        prepare();
        checkSolvedStatus();
    }

    private void prepare() {
        addObject(new potions(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 378, 265);
        addObject(new drawer(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 203, 236);
        addObject(new electrical(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 580, 270);
        addObject(new Book(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 455, 305);
        addObject(new Postit(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 446, 157);
        addObject(new Postitt(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 434, 435);
        addObject(new Postittt(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 308, 129);
        addObject(new buttons(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 405, 200);
        addObject(new Safee(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 515, 198);
        addObject(new hint(), 777, 26);
    
    }
    public void setChemicalLockSolved(boolean state) {
        this.isChemicalLockSolved = state;
        checkSolvedStatus();
    }
    public boolean getChemicalLockSolved() {
        return isChemicalLockSolved;
    }
    public void setMixerSolved(boolean state) {
        this.isMixerSolved = state;
        checkSolvedStatus();
    }
    public boolean getMixerSolved() {
        return isMixerSolved;
    }
    public void setWirePuzzleSolved(boolean state) {
        this.isWirePuzzleSolved = state;
        checkSolvedStatus();
    }
    public boolean getWirePuzzleSolved() {
        return isWirePuzzleSolved;
    }
    public void setPuzzleSolved(boolean state) {
        this.isPuzzleSolved = state;
        checkSolvedStatus();
    }
    public boolean getPuzzleSolved() {
        return isPuzzleSolved;
    }
    public void setButtonSolved(boolean state) {
        this.isButtonSolved = state;
        checkSolvedStatus();
    }
    public boolean getButtonSolved() {
        return isButtonSolved;
    }
    private void checkSolvedStatus() 
    {
        solvedCount = 0;
        if (isPuzzleSolved) solvedCount++;
        if (isMixerSolved) solvedCount++;
        if (isWirePuzzleSolved) solvedCount++;
        if (isChemicalLockSolved) solvedCount++;
        if (isButtonSolved) solvedCount++;
        if (solvedCount == 5 && getObjects(ExitDoor.class).isEmpty()) {
            addObject(new ExitDoor(), 700, 229);
        }
    }
}