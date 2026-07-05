import java.util.*;
class Service {
    static ArrayList<User> users=new ArrayList<>();
    static ArrayList<Slot> slots=new ArrayList<>();
    Scanner sc=new Scanner(System.in);



    void addUser(){
        System.out.print("Enter user id:");
        int user_id=sc.nextInt();
        System.out.print("Enter user name:");
        String name=sc.next();
        System.out.print("Enter user ph:");
        String ph=sc.next();
        System.out.print("Enter user email:");
        String email=sc.next();
        users.add(new User(user_id,name,ph,email,"not parked"));
    }
    
    
    boolean isUser(int id){
        for(User u:users){
            if(u.user_id==id){
                
                return true;
            }
        }
        return false;

    }
    
    User getUser(int id){
        for(User u:users){
            if(u.user_id==id){
                return u;
                

            }
        }
        return null;
        
    }

    

    Slot getSlot(int id){
        for(Slot s:slots){
            if(s.slot_id==id){
                return s;
            }
        }
        return null;


    
    }

    void parkVehichle(){
        System.out.print("Enter the user id");
        int id=sc.nextInt();
        if(!(isUser(id))){
            System.out.println("User not found");
            addUser();
        }
        User u=getUser(id);
        if(u.isParked()){
            System.out.println("User already parked");
        }
        else{
            System.err.println("=====Available slots===");
            availableslotes();
            System.out.println("========================");
            System.out.print("Select one slote from the available slots:");
            int slot_id=sc.nextInt();
            Slot s=getSlot(slot_id);
            if(s!=null && s.isAvailable()){
                s.status="not available";
                s.user=u;
                u.status="parked";
                System.out.println("Vehichle parked in slot id:"+s.slot_id);
            }
            else{
                System.out.println("Invalid slot id or slot not available");
            }
        }

    }
    void aloteSlote(int n){
        for(int i=100;i<100+n;i++){
            slots.add(new Slot(i,"available"));
        }
    }

    void availableslotes(){
        for(Slot s:slots){
            if(s.isAvailable()){
                System.out.println("Slot id:"+s.slot_id);
            }
        }
    }

    void takeVehichle(){
        System.err.println("Enter user_id:");
        int user_id=sc.nextInt();
        System.err.println("Enter slot_id:");
        int slot_id=sc.nextInt();
        
        for (Slot slot: slots) {
            if(slot.slot_id==slot_id ){
                User user=slot.user;
                if(user_id==user.user_id){
                    slot.user=null;
                    slot.status="available";
                    user.status="not parked";
                    System.out.println("Vehichle taken from slot id:"+slot.slot_id);
                    
                }
                

                
            }
            
        }
    }

    void searchBySlot(){
        System.out.print("Enter slot id");
        int slot_id=sc.nextInt();
        Slot s=getSlot(slot_id);
        if(s!=null){
            if(s.isAvailable()){
                System.out.println("Slot id:"+s.slot_id+" Status:"+s.status);
            }
            else{
                User u=s.user;
                System.out.println("Slot id:"+s.slot_id+" Status:"+s.status+" User id:"+u.user_id+" Name:"+u.name+" Ph:"+u.ph+" Email:"+u.email);
            }
        }
        else{
            System.out.println("Invalid slot id");
        }
    }

    void searchByUser(){
        System.out.print("Enter user id");
        int user_id=sc.nextInt();
        User u=getUser(user_id);
        if(u!=null){
            if(u.isParked()){
                for(Slot s:slots){
                    if(s.user==u){
                        System.out.println("User id:"+u.user_id+" Name:"+u.name+" Ph:"+u.ph+" Email:"+u.email+" Status:"+u.status+" Slot id:"+s.slot_id);
                    }
                }
            }
            else{
                System.out.println("User id:"+u.user_id+" Name:"+u.name+" Ph:"+u.ph+" Email:"+u.email+" Status:"+u.status);
            }
        }
        else{
            System.out.println("Invalid user id");
        }
    }


}

    
    

    





    
