import java.util.List;
import java.util.Map;
import java.io.Serializable;

public class Recipe implements Serializable
{
    private String name;
    private Map<String, String> ingredients; // ingredient -> quantity
    private List<String> instructions;
    private int calories;

    public Recipe(String name, int calories, Map<String, String> ingredients, List<String> instructions)
    {
        this.name = name;
        this.calories = calories;
        this.ingredients = ingredients;
        this.instructions = instructions;
    }

    public String getName()
    {
        return name;
    }

    public Map<String, String> getIngredients()
    {
        return ingredients;
    }

    public List<String> getInstructions()
    {
        return instructions;
    }

    public int getCalories()
    {
        return calories;
    }

    public void displayRecipe()
    {
        System.out.println("\nRecipe: " + name);
        System.out.println("Calories: " + calories);
        System.out.println("Ingredients:");
        for (Map.Entry<String, String> entry : ingredients.entrySet())
        {
            System.out.println(" - " + entry.getKey() + ": " + entry.getValue());
        }
        System.out.println("Instructions:");
        for (String step : instructions)
        {
            System.out.println(" * " + step);
        }
    }
}