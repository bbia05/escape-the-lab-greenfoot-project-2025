import greenfoot.*;

public class BackButton extends Actor 
{
    private boolean isPuzzleSolved;
    private boolean isMixerSolved;
    private boolean isWirePuzzleSolved;
    private boolean isChemicalLockSolved;
    private boolean isButtonSolved;
    
    public BackButton(boolean isPuzzleSolved, boolean isMixerSolved, boolean isWirePuzzleSolved, boolean isChemicalLockSolved, boolean isButtonSolved) {
        this.isPuzzleSolved = isPuzzleSolved;
        this.isChemicalLockSolved = isChemicalLockSolved;
        this.isMixerSolved = isMixerSolved;
        this.isWirePuzzleSolved = isWirePuzzleSolved;
        this.isButtonSolved = isButtonSolved;
    }

    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            World world = getWorld();
            
            if (world instanceof ColorMixingWorld) {
                isMixerSolved = ((ColorMixingWorld) world).getMixerSolved();
            } else if (world instanceof WireWorld) {
                isWirePuzzleSolved = ((WireWorld) world).getWirePuzzleSolved();
            } else if (world instanceof DrawerWorld) {
                isPuzzleSolved = ((DrawerWorld) world).getPuzzleSolved();
            } else if (world instanceof ChemicalLockWorld) {
                isChemicalLockSolved = ((ChemicalLockWorld) world).getChemicalLockSolved();
            } else if (world instanceof ButtonSequenceWorld) {
                isButtonSolved = ((ButtonSequenceWorld) world).getButtonSolved();
            }

            Greenfoot.setWorld(new LabRoomWorld(isPuzzleSolved, isMixerSolved, isWirePuzzleSolved, isChemicalLockSolved, isButtonSolved));
        }
    }
}