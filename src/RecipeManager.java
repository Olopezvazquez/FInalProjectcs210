import java.io.*;
import java.util.*;

public class RecipeManager
{
    //Hash Table
    private Map<String, Recipe> recipes = new HashMap<>();

    // Load one recipe file by path
    public void loadRecipeFromFile(String filePath)
    {

        try (BufferedReader br = new BufferedReader(new FileReader(filePath)))
        {
            List<String> lines = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null)
            {
                lines.add(line);
            }

            if (lines.size() < 5)
            {
                System.out.println("File format incorrect or incomplete: " + filePath);
                return;
            }

            String name = lines.get(0).trim();


            String caloriesLine = lines.get(1).trim();
            String[] parts = caloriesLine.split(":");
            int calories = Integer.parseInt(parts[1].trim());


            Map<String, String> ingredients = new LinkedHashMap<>();
            int i = 2;
            while (i < lines.size() && !lines.get(i).trim().equalsIgnoreCase("Instructions:"))
            {
                String ingredientLine = lines.get(i).trim();
                if (!ingredientLine.isEmpty()) {

                    String[] ingredientParts = ingredientLine.split(":", 2);
                    if (ingredientParts.length == 2)
                    {
                        String ingredientName = ingredientParts[0].trim();
                        String quantity = ingredientParts[1].trim();


                        ingredients.put(ingredientName, quantity);
                    }
                }
                i++;
            }

            i++;


            List<String> instructions = new ArrayList<>();
            while (i < lines.size())
            {
                String instructionLine = lines.get(i).trim();
                if (!instructionLine.isEmpty())
                {
                    instructions.add(instructionLine);
                }
                i++;
            }

            Recipe recipe = new Recipe(name, calories, ingredients, instructions);
            recipes.put(name.toLowerCase(), recipe);


        }
        catch (IOException e)
        {
            System.out.println("Error reading file: " + filePath);
        }
        catch (NumberFormatException e)
        {
            System.out.println("Error : " + filePath);
        }
    }

    // Load all .txt recipe files from a folder path
    public void loadAllRecipes(String folderPath)
    {
        File folder = new File(folderPath);
        if (!folder.exists() || !folder.isDirectory())
        {
            System.out.println("Folder not found: " + folderPath);
            return;
        }

        File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".txt"));
        if (files == null || files.length == 0)
        {
            System.out.println("No recipe files found in folder: " + folderPath);
            return;
        }

        for (File file : files)
        {
            loadRecipeFromFile(file.getPath());
        }
    }


    public Recipe getRecipe(String name)
    {
        return recipes.get(name.toLowerCase());
    }

    // to display the names of the recepes
    public void displayAllRecipes() {
        if (recipes.isEmpty()) {
            System.out.println("No recipes loaded.");
            return;
        }

        System.out.println("Available recipes:");
        for (Recipe recipe : recipes.values()) {
            System.out.println("- " + recipe.getName());
        }
    }
}