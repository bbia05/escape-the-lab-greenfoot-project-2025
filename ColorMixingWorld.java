import greenfoot.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
public class ColorMixingWorld extends World 
{
    private ArrayList<String> currentMix = new ArrayList<>();
    private int mixesCompleted = 0;
    private final int totalMixturesNeeded = 3;
    private ArrayList<String> completedMixes = new ArrayList<>();
    private boolean isMixerSolved;
    private boolean hasInteracted = false;
    private boolean isPlaying = true;
    private boolean isPuzzleSolved;
    private boolean isWirePuzzleSolved;
    private boolean isButtonSolved;
    private boolean isChemicalLockSolved;
    public ColorMixingWorld(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved) 
    
    {    
        super(600, 450, 1); 
        if (isMixerSolved) 
        {
            isPlaying = false;
            Greenfoot.ask("You've already solved this puzzle!");
        }
        this.isMixerSolved = isMixerSolved;
        BackButton backButton = new BackButton(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved);
        addObject(backButton, 25, 25); 
        if (!isMixerSolved) 
        {
            addObject(new red(), 135, 313);
            addObject(new yellow(), 80, 315);
            addObject(new blue(), 29, 312);
            addObject(new glass(), 385, 266);
            addObject(new CheckButton(), 570, 360);
            addObject(new reset(), 570, 405); 
        }
    }
    public boolean getMixerSolved() 
    {
        return isMixerSolved;
    }
    public void addColor(String color) 
    {
        if (isPlaying && currentMix.size() < 4) 
        {
            currentMix.add(color);
            Collections.sort(currentMix);
            updateMixer();
            hasInteracted = true;
        }
    }
    private void updateMixer() 
    {
        glass mixer = (glass) getObjects(glass.class).get(0);
        mixer.updateImage(currentMix);
    }
    public void resetMix() 
    {
        if (isPlaying) 
        {
            currentMix.clear();
            updateMixer();
        }
    }
    public void checkCompletion() 
    {   
        if (!hasInteracted || !isPlaying) 
        {
            return;
        }
        ArrayList<String> sortedMix = new ArrayList<>(currentMix);
        Collections.sort(sortedMix);
        if (sortedMix.isEmpty()) 
        {
            Greenfoot.ask("You haven't added anything yet!");
            return;
        }
        ArrayList<String> target1 = new ArrayList<>(Arrays.asList("blue", "red"));
        ArrayList<String> target2 = new ArrayList<>(Arrays.asList("blue", "blue", "red"));
        ArrayList<String> target3 = new ArrayList<>(Arrays.asList("blue", "red", "red", "yellow"));
        String mixString = String.join("+", sortedMix);
        Collections.sort(sortedMix);
        if (completedMixes.contains(mixString)) 
        {
            Greenfoot.ask("You already completed this mix!");
            return;
        }   
        if (sortedMix.equals(target1) || sortedMix.equals(target2) || sortedMix.equals(target3)) 
        {
            completedMixes.add(mixString);
            mixesCompleted++;
            Greenfoot.ask("Correct mix! " + mixesCompleted + "/3 completed.");
            if (mixesCompleted == totalMixturesNeeded) 
            {
                isMixerSolved = true;
                isPlaying = false;
                Greenfoot.ask("Congratulations! You've completed the puzzle.");
            
            }
        } 
        else 
        {
            Greenfoot.ask("Wrong mix! Try again.");
        }
        resetMix();
    }
}
