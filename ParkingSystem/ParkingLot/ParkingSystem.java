import java.util.*;
public class ParkingSystem {

    public static void main(String[] arg ){
        Scanner sc=new Scanner(System.in);
        System.out.println("#####PARKING SYSTEM#####");

        System.out.println("1.SearchBy user_id\n2.Park vehichl\n3.Takevehicle\n4.Check Availablity\n5.Search by Slot_id\n6.exit");


        Service ser=new Service();
        ser.aloteSlote(50);

        while(true){
            System.err.println("Enter your choice:");
            int choice=sc.nextInt();
            switch (choice){
                case 1: ser.searchByUser();
                        break;
                case 2: ser.parkVehichle();
                        break;
                case 3: ser.takeVehichle();
                        break;
                case 4: ser.availableslotes();
                        break;
                case 5: ser.searchBySlot();
                        break;
                case 6: System.exit(0);
            }
        }


       
    }
    
    
}