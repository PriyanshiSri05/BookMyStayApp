import java.util.*;

public class RoomAllocationService {

    private Set<String> allocatedRoomIds;
    private Map<String, Set<String>> assignedRoomsByType;

    public RoomAllocationService() {
        allocatedRoomIds = new HashSet<>();
        assignedRoomsByType = new HashMap<>();
    }

    public void allocateRoom(Reservation reservation, RoomInventory inventory) {

        Map<String, Integer> availability = inventory.getRoomAvailability();
        String roomType = reservation.getRoomType();

        if (!availability.containsKey(roomType) || availability.get(roomType) <= 0) {
            System.out.println("No rooms available for " + roomType);
            return;
        }

        String roomId = generateRoomId(roomType);

        allocatedRoomIds.add(roomId);

        assignedRoomsByType
                .computeIfAbsent(roomType, k -> new HashSet<>())
                .add(roomId);

        inventory.updateAvailability(roomType, availability.get(roomType) - 1);

        System.out.println("Reservation Confirmed:");
        System.out.println("Guest: " + reservation.getGuestName());
        System.out.println("Room Type: " + roomType);
        System.out.println("Assigned Room ID: " + roomId);
        System.out.println();
    }

    private String generateRoomId(String roomType) {

        int id = allocatedRoomIds.size() + 1;
        String prefix = roomType.substring(0, 2).toUpperCase();

        String roomId = prefix + "-" + id;

        while (allocatedRoomIds.contains(roomId)) {
            id++;
            roomId = prefix + "-" + id;
        }

        return roomId;
    }
}