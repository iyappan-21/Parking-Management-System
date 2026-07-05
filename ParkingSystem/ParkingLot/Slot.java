public class Slot {
    int slot_id;
    String status;
    User user;
    
    Slot(int slot_id, String status){
        this.slot_id=slot_id;
        this.status=status;
    }

   boolean isAvailable(){
        return status.equals("available");
    }

    
}
