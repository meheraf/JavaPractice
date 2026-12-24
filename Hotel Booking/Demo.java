import java.util.List;
import java.util.stream.Collectors;

public class Demo {

    public static void main(String[] args) {
        
        Hotel hotel = new Hotel();
        //adding several standard rooms and suites
        hotel.addRoom(new StandardRoom(1, 10, "Single"));
        hotel.addRoom(new StandardRoom(2, 15, "Double"));

        hotel.addRoom(new Suite(3, 30, true));
        hotel.addRoom(new Suite(4, 20, false));
        hotel.addRoom(new Suite(5, 30, true));

        hotel.bookRoom(2);

        hotel.bookRoom(3);

        try {
            hotel.bookRoom(2);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: "+e.getMessage());
        }

        hotel.checkOut(3);
        
        for(Room r : hotel.getRooms()){
            System.out.println(r);
        }

        List<Suite> avalableSuitesWithJacuzzi = hotel.getRooms().stream()
                    .filter(r -> r instanceof Suite)
                    .map(r -> (Suite) r)
                    .filter(r -> !r.isOccupied())
                    .filter(r -> r.isHasJacuzzi())
                    .collect(Collectors.toList());

        avalableSuitesWithJacuzzi.forEach(System.out::println);

        List<Room> allRoomUnder20USD = hotel.getRooms().stream()
                    .filter(r -> r.getPricePerNight() <= 20)
                    // .map(r -> r)
                    .collect(Collectors.toList());
        allRoomUnder20USD.forEach(System.out::println);
    }
    

}
