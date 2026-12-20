package Static;
import java.util.Arrays;
public class Static {
    public static void main() {
        /*
        Static = makes a variable or method belong to a class rather than to any specific object
        mostly used for utility methods or shared resources
         */
        Friend friend1 = new Friend("Aidan");
        Friend friend2 = new Friend("John");
        Friend friend3 = new Friend("Steve");

        System.out.println("friend1.friend = " + Friend.numofFriends);
        Friend.ShowFriend();

    }
}
