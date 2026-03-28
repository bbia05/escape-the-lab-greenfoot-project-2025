import greenfoot.*;

public class ButtonSequenceWorld extends World {
    private boolean isPuzzleSolved;
    private boolean isMixerSolved;
    private boolean isWirePuzzleSolved;
    private boolean isChemicalLockSolved;
    private boolean isButtonSolved;
    private boolean[] buttonStates = new boolean[9]; 
    private boolean[] correctPattern = {true, true, true, false, true, false, true, true, true};

    public ButtonSequenceWorld(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved) {
        super(450, 450, 1);
        this.isPuzzleSolved = isPuzzleSolved;
        this.isMixerSolved = isMixerSolved;
        this.isWirePuzzleSolved = isWirePuzzleSolved;
        this.isChemicalLockSolved = isChemicalLockSolved;
        this.isButtonSolved = isButtonSolved;

        if (isButtonSolved) {
            Greenfoot.ask("You have already solved this puzzle.");
            addObject(new BackButton(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 25, 25);
            return;
        }

        prepare();
    }

    private void prepare() {
        addObject(new BackButton(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved), 25, 25);

    
        if (isButtonSolved) return;

        for (int i = 0; i < 9; i++) {
            int x = 100 + (i % 3) * 150;
            int y = 100 + (i / 3) * 150;
            addObject(new Button(i), x, y);
        }

        addObject(new SecondCheckButton(), 25, 65);
    }

    public boolean getButtonSolved() {
        return isButtonSolved;
    }
    
    public void setButtonState(int buttonIndex, boolean state) {
        if (isButtonSolved) return;   
        buttonStates[buttonIndex] = state;
    }

    public void checkPattern() {
        if (isButtonSolved) {
            Greenfoot.ask("This puzzle has already been solved.");
            return;
        }

        boolean correct = true;
        for (int i = 0; i < 9; i++) {
            if (buttonStates[i] != correctPattern[i]) {
                correct = false;
                break;
            }
        }

        if (correct) {
            isButtonSolved = true;
            Greenfoot.ask("Correct pattern! The puzzle is solved.");
   
        } else {
            Greenfoot.ask("Incorrect pattern! Try again.");
        }
    }
}
