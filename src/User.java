import java.io.Serializable;

public class User implements Serializable
{
    private String username;
    private String password;
    private MealPlanner mealplanner;

    public User(String username, String password)
    {
        this.username= username;
        this.password= password;
        this.mealplanner= new MealPlanner();
    }

    //getters
    public String getUsername()
    {
        return username;
    }

    public String getPassword()
    {
        return password;
    }

    public MealPlanner getMealPlanner()
    {
        return mealplanner;
    }
}
