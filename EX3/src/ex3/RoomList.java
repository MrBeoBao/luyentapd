package ex3;

import java.util.ArrayList;

public class RoomList {

    ArrayList<Room> list = new ArrayList<>();

    public void add(Room r) {
        list.add(r);

    }

    public boolean updateRoomById(String id) {
        for (Room r : list) {
            if (r.getId().equals(id)) {
                r.updateRoom();
                return true;
            }

        }
        return false;
    }

    public boolean deleteRoomById(String id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) {
                list.remove(i);
                return true;
            }

        }
        return false;
    }
    public Room findRoomById(String id){
        for (Room r : list) {
            if (r.getId().equals(id)) {
                r.updateRoom();
                return r;
            }

        }
        return null;
    }
    
    public Room findMostExpensiveRoom(){
        Room max = list.get(0);
        for (Room r : list) {
            if (r.calculateCost() > max.calculateCost()) {
                max = r;
                
            }

        }
        return max;
        
    }
    public void displayAllRooms(){
        for(Room r : list){
            r.displayDetails();
            System.out.println("--------------------");
        }
    }
    
    public void countRooms(){
        int meeting = 0;
        int bed = 0;
        for(Room r : list){
            if(r instanceof BedRoom) bed++;
            else
            if(r instanceof MeetingRoom) meeting++;
        }
        System.out.println("Bedroom count: "  + bed);
        System.out.println("Meeting count: " + meeting);
    }
    
    
}
