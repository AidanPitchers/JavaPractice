package Static;

public class Friend {
    String name;
    static int numofFriends;
    Friend(String name){
        this.name = name;
        numofFriends++;
    }
    static void ShowFriend(){
        System.out.println("numofFriends = " + numofFriends);
    }
}
