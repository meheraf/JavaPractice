public abstract class Room {
    private int roomNumber;
    private int pricePerNight;
    private boolean isOccupied;
    
    
    
    public Room(int roomNumber, int pricePerNight) {
        this.roomNumber = roomNumber;
        this.pricePerNight = pricePerNight;
        isOccupied = false;
    }
    public int getRoomNumber() {
        return roomNumber;
    }
    public int getPricePerNight() {
        return pricePerNight;
    }
    public void setPricePerNight(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
    public boolean isOccupied() {
        return isOccupied;
    }
    public void setOccupied(boolean isOccupied) {
        this.isOccupied = isOccupied;
    }

    @Override
    public String toString(){
        return String.format("Room No: %d, Price per night: %d, Availablity: %s",roomNumber,pricePerNight,isOccupied?"Booked":"Available");
    }

}
