import java.io.*;
import java.util.HashMap;
import java.util.Map;
public class UserManager
{
    private static final String File = "users.ser";
    private Map<String, User> users = new HashMap<>();
    public UserManager()
    {
        loadUsers();
    }

    public boolean register(String username, String password)
    {
        if (users.containsKey(username)) return false;
        users.put(username, new User(username, password));
        saveUsers();
        return true;
    }
    public User login(String username, String password)
    {
     User user= users.get(username);
     if(user != null && user.getPassword().equals(password))
     {
         return user;
     }
     return null;
    }
    private void saveUsers()
    {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(File)))
        {
            out.writeObject(users);
        }
        catch (IOException e)
        {
            throw new RuntimeException(e); // --------note... remove? or change? :)  -----------
        }

    }
    private void loadUsers() {
        File f = new File(File);
        if (!f.exists()) return;

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(File))) {
            users = (Map<String, User>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading users.");
        }
    }


}
