import java.util.*;
import java.io.Serializable;

public class MealPlanner implements Serializable
{
    public void removeMeal(String day, Recipe recipe)
    {
        if (weekPlan.containsKey(day))
        {
            weekPlan.get(day).remove(recipe);
            System.out.println("Removed " + recipe.getName() + " from " + day);
        }
    }
    private Map<String, List<Recipe>> weekPlan = new HashMap<>();
    private final String[] daysOrder = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

    public MealPlanner()
    {
        for (String day : daysOrder)
        {
            weekPlan.put(day, new ArrayList<>());
        }
    }

    public void addMeal(String day, Recipe recipe)
    {
        if (weekPlan.containsKey(day))
        {
            weekPlan.get(day).add(recipe);
            System.out.println(recipe.getName() + " added to " + day);
        } else
        {
            System.out.println("Invalid day: " + day);
        }
    }
    public void showWeekPlan()
    {
        for (String day : daysOrder)
        {  // DaysOrder was used to preserve order M, T, w, Th...
            System.out.println("\n" + day + ":");
            for (Recipe recipe : weekPlan.get(day))
            {
                System.out.println(" - " + recipe.getName());
            }
        }
    }
}