package entities;

public class user {
    private String name;
    private String userId;
    public user(String name, String userId){
        this.name = name;
        this.userId = userId;
        this.printUserName();
    }

    private void printUserName(){
        System.out.print("User Name: " + this.name + " ;");
        System.out.println(" User ID: " + this.userId );
    }
}
