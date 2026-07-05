class User{
    int user_id;
    String name;
    String ph;
    String email;
    String status;
    User(int user_id,String name,String ph,String email,String status){
        this.user_id=user_id;
        this.name=name;
        this.ph=ph;
        this.email=email;
        this.status=status;
    }

    public String getName(){
        return this.name;


    }
    public boolean isParked(){
      
        return this.status.equals("parked");
        
    }

}