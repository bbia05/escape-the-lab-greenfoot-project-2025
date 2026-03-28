import greenfoot.*;
public class DrawerWorld extends World {
    private String enteredCode = ""; 
    private String correctCode = "5297"; 
    private Label codeDisplay;
    private boolean isMixerSolved;
    private boolean isPuzzleSolved;
    private boolean isWirePuzzleSolved;
    private boolean isButtonSolved;
    private boolean isChemicalLockSolved;
    public DrawerWorld(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved) {
        super(600, 340, 1);
        this.isPuzzleSolved = isPuzzleSolved;
        this.isMixerSolved = isMixerSolved;
        this.isWirePuzzleSolved = isWirePuzzleSolved;
        this.isChemicalLockSolved = isChemicalLockSolved;
        if (isPuzzleSolved) 
        {
            setBackground("access_granted.png");
        }
        else 
        {
            prepare();
        }
        BackButton backButton = new BackButton(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved);
        addObject(backButton, 185, 39);
    }
    public boolean getPuzzleSolved() {
        return isPuzzleSolved;
    }
    private void prepare() {
        codeDisplay = new Label("", 30);
        addObject(codeDisplay, 290, 105);
    }
    public void act() {
        if (!isPuzzleSolved) {
            handleInput();
        }
    }
    private void handleInput() 
    {
        for (int i = 0; i <= 9; i++) 
        {
            if (Greenfoot.isKeyDown(Integer.toString(i))) 
            {
                enteredCode += i; 
                codeDisplay.updateText(enteredCode);
                Greenfoot.delay(10);
            }
        }
        if (Greenfoot.isKeyDown("enter")) 
        {
            if (enteredCode.equals(correctCode)) 
            {
                isPuzzleSolved = true; 
                showSuccess();
            } 
            else 
            {
                enteredCode = "";
                codeDisplay.updateText(enteredCode);
                Greenfoot.playSound("error.mp3");
                setBackground("acces_denied.png");
                Greenfoot.delay(50);
                setBackground("code.png"); 
            }
            Greenfoot.delay(10);
        }
        if (Greenfoot.isKeyDown("backspace") && !enteredCode.isEmpty()) 
        {
            enteredCode = enteredCode.substring(0, enteredCode.length() - 1);
            codeDisplay.updateText(enteredCode);
            Greenfoot.delay(10);
        }
    }
    private void showSuccess() 
    {
        setBackground("access_granted.png");
        Greenfoot.playSound("unlock.mp3");
        codeDisplay.updateText("");
    }
}
