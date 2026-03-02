package CSE201_Assignment;

public abstract class User {
    private int id = 0;
    private String name;
    private int contact;

    User(String name, int contact){
        this.name = name;
        this.contact = contact;
    }

    public String  getName(){
        return name;
    }
    public int getContact(){
        return contact;
    }
    public int getId() {
        return id;
    }

    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
}
