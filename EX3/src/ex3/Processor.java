
package ex3;

import java.util.Scanner;

public class Processor {
    public static void main(String[] args) {
        
        RoomList list = new RoomList();
        Scanner s = new Scanner(System.in);
        while(true){
            System.out.println("1. Add a new meeting room");
            System.out.println("2. Add a new bedroom");
            System.out.println("3. Update room by ID");
            System.out.println("4. Delete room by ID");
            System.out.println("5. Find room by ID");
            System.out.println("6. Display all rooms");
            System.out.println("7. Find the most expensive room");
            System.out.println("8. Count total meeting rooms and bedrooms");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");
            int choice = s.nextInt();
            s.nextLine();
            switch(choice){
                case 1:
                    MeetingRoom mr = new MeetingRoom();
                    mr.addRoom();
                    list.add(mr);
                    break;
                case 2:
                    BedRoom br = new BedRoom();
                    br.addRoom();
                    list.add(br);
                    break;
                case 3:
                    System.out.print("Enter id: ");
                    String id = s.nextLine();
                    if(list.updateRoomById(id)){
                        System.out.println("Updated");
                    }else {
                        System.out.println("Not found");
                    }
                    break;
                case 4:
                    System.out.print("Enter id: ");
                    String id2 = s.nextLine();
                    if(list.deleteRoomById(id2)){
                        System.out.println("Deleted");
                    }else {
                        System.out.println("Not found");
                    }
                    break;
                case 5:
                    System.out.print("Enter id: ");
                    String id3 = s.nextLine();
                    Room r = list.findRoomById(id3);
                    if(r != null){
                        r.displayDetails();
                    }
                    else {
                        System.out.println("Not found");
                    }
                    break;
                case 6:
                    list.displayAllRooms();
                    break;
                case 7:
                    Room r2 = list.findMostExpensiveRoom();
                    if(r2 != null){
                        r2.displayDetails();
                    }
                    else {
                        System.out.println("Not found");
                    }
                    break;
                case 8:
                    list.countRooms();
                    break;
                case 9:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Error");
            }
        }
    }
}
