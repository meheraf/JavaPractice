import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private final List<Room> rooms = new ArrayList<>();


    public List<Room> getRooms() {
        return rooms;
    }

    public void addRoom(Room room){
        boolean roomStatus = rooms.stream()
                    .anyMatch(r -> r.getRoomNumber() == room.getRoomNumber());
        if(room == null){
            throw new IllegalArgumentException("Room data can not be empty");
        }
        if (roomStatus) {
            throw new IllegalArgumentException("Room: "+room.getRoomNumber()+" already exists");
        }
        rooms.add(room);
    }

    public Room findRoom(int roomNumber){
        return rooms.stream()
                    .filter(r -> r.getRoomNumber()==roomNumber)
                    .findFirst()
                    .orElseThrow(()-> new IllegalArgumentException("No room found for ID: "+roomNumber));
    }

    public void bookRoom(int roomNumber){
        Room bookRoom = findRoom(roomNumber);

        if(bookRoom.isOccupied()){
            throw new IllegalArgumentException("Room: "+ roomNumber +" can not be booked");
        }
        bookRoom.setOccupied(true);
    }

    public void checkOut(int roomNumber){
        Room checkoutRoom = findRoom(roomNumber);
        if (!checkoutRoom.isOccupied()){
            throw new IllegalArgumentException("Room: "+ roomNumber +" is not booked to be checkedout");
        }
        checkoutRoom.setOccupied(false);
    }

    // public void displayRooms(){

    // }
    

}
