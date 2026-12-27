package pawpal;

import com.mongodb.client.MongoDatabase;
import pawpal.model.Role;
import pawpal.model.User;
import pawpal.services.UserService;


public class App {
    public static void main(String[] args) {
        MongoDatabase db = MongoDBConnection.getDatabase();
        String collectionName = "users";
        //Drop kolekcije user
        db.getCollection(collectionName).drop();

        UserService userService = new UserService();
        String user1= "John";
        String user2= "Jane";
        String password1= "pass";
        String password2= "pass1";
        userService.register(user1, password1, "John", "Doe", Role.MANAGER, true);
        userService.register(user2, password2, "Jane", "Smith", Role.VETERINARIAN, false);

        System.out.println("Prijava John/pass -> " + userService.login(user1, password1));
        System.out.println("Prijava Jane/pass1 -> " + userService.login(user2, password2));

        System.out.println("Svi korisnici u bazi:");
        for (User u : userService.getAllUsers()) {
            System.out.println(" " + u);
        }
        MongoDBConnection.closeConnection();


    }

}
