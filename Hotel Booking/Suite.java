public class Suite extends Room{

    private boolean hasJacuzzi;

    public Suite(int roomNumber, int pricePerNight, boolean hasJacuzzi) {
        super(roomNumber, pricePerNight);
        this.hasJacuzzi = hasJacuzzi;
    }

    public boolean isHasJacuzzi() {
        return hasJacuzzi;
    }

    public void setHasJacuzzi(boolean hasJacuzzi) {
        this.hasJacuzzi = hasJacuzzi;
    }

     @Override
    public String toString(){
        return String.format("Suite | %s, Jacuzzi Status: %s", super.toString(), hasJacuzzi?"Available":"Not Available");
    }
}
