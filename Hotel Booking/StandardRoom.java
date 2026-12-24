public class StandardRoom extends Room {

    private String bedType;

    public StandardRoom(int roomNumber, int pricePerNight, String bedType) {
        super(roomNumber, pricePerNight);
        this.bedType = bedType;
    }

    public String getBedType() {
        return bedType;
    }

    public void setBedType(String bedType) {
        this.bedType = bedType;
    }

    @Override
    public String toString(){
        return String.format("Standard | %s, Bed type: %s", super.toString(), bedType);
    }


}
