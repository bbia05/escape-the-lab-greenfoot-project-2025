import greenfoot.*;
import java.util.List;
public class WireWorld extends World
{
    private boolean isMixerSolved;
    private boolean isPuzzleSolved;
    private boolean isWirePuzzleSolved;
    private boolean isButtonSolved;
    private boolean isChemicalLockSolved;
    public WireWorld(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved) 
    {
        super(600, 526, 1);
        this.isWirePuzzleSolved = isWirePuzzleSolved;
        addObject(new BackButton(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 21, 27);
        if (!LabRoomWorld.returningFromLab) 
        {  
            isWirePuzzleSolved = false; 
        }
        addObject(new RedWire(), 40, 335);
        addObject(new BlueWire(), 37, 212);
        addObject(new YellowWire(), 37, 85);
        addObject(new PurpleWire(), 39, 457);
        if (isWirePuzzleSolved) 
        {  
            showSolvedState();
        }
    }
    public void act() 
    {
        if (!isWirePuzzleSolved)  
        {
            checkAllWires();
        }
    }
    public void checkAllWires() 
    {
        if (isWireCorrect(getObjects(RedWire.class).get(0), 547, 95) && isWireCorrect(getObjects(BlueWire.class).get(0), 547, 216) && isWireCorrect(getObjects(YellowWire.class).get(0), 547, 343) && isWireCorrect(getObjects(PurpleWire.class).get(0), 547, 465)) 
        {
            isWirePuzzleSolved = true;
            showSolvedState();
        }
    }
    public boolean getWirePuzzleSolved() 
    {
        return isWirePuzzleSolved;
    }
    public boolean isWireCorrect(Actor wire, int targetX, int targetY) 
    {
        return wire.getX() >= targetX - 10 && wire.getX() <= targetX + 10 && wire.getY() >= targetY - 10 && wire.getY() <= targetY + 10;
    }
    private void showSolvedState() 
    {
        setBackground("solved_background.png");
        showText("Puzzle Solved!", getWidth() / 2, getHeight() / 2);
        clearAllTrails();
    }
    private void clearAllTrails() 
    {
        removeObjects(getObjects(BlueTrail.class));
        removeObjects(getObjects(RedTrail.class));
        removeObjects(getObjects(YellowTrail.class));
        removeObjects(getObjects(PurpleTrail.class));
    }
}