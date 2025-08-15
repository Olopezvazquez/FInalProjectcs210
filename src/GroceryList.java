import java.util.*;
import java.io.Serializable;

public class GroceryList implements Serializable
{
    //Hash Table
    private Map<String, Integer> ingredients = new HashMap<>();

    public void addIngredient(String name, int quantity)
    {
        ingredients.put(name, ingredients.getOrDefault(name, 0) + quantity);
    }

    public void displayList()
    {
        System.out.println("\nGrocery List:");
        for (Map.Entry<String, Integer> entry : ingredients.entrySet())
        {
            System.out.println(" - " + entry.getKey());
            //System.out.println(" - " + entry.getKey() + ": " + entry.getValue()); this is not working as i am intending
        }
    }
}