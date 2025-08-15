import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

public class Main {


    public static void main(String[] args)
    {
        Scanner scnr = new Scanner(System.in);

        //Hash Table (used in RecipeManager to map recipe names to Recipe objects)-----------1 done
        RecipeManager recipeManager = new RecipeManager();
        recipeManager.loadAllRecipes("recipes");
        //---------
        UserManager userManager = new UserManager();

        while (true)
        {
            User currentUser = null;

            while (currentUser == null)
            {
                System.out.println("\nWelcome to your Meal Planner!");
                System.out.println("1) Log in");
                System.out.println("2) Register");
                System.out.println("3) Exit App");

                String option = scnr.nextLine();

                if (option.equals("1"))
                {
                    System.out.print("Username: ");
                    String username = scnr.nextLine();
                    System.out.print("Password: ");
                    String password = scnr.nextLine();

                    currentUser = userManager.login(username, password);
                    if (currentUser == null)
                    {
                        System.out.println("Invalid credentials.");
                    }
                    else
                    {
                        System.out.println("Welcome back, " + username + "!");
                    }

                }
                else if (option.equals("2")) {
                    System.out.print("Choose a username: ");
                    String username = scnr.nextLine();
                    System.out.print("Choose a password: ");
                    String password = scnr.nextLine();

                    if (userManager.register(username, password)) {
                        System.out.println("Registration successful. Please log in.");
                    } else {
                        System.out.println("Username already exists.");
                    }
                }
                    else if (option.equals("3"))
                    {
                        System.out.println("Goodbye");
                        return;      //To finish the program -----------

                }
                else
                {
                    System.out.println("Invalid option.");
                }
            }

            //---------

            //List (used in MealPlanner to store a list of meals per day) ----------------2 done
            MealPlanner mealPlanner = currentUser.getMealPlanner();
            //Stack (rewind functionality)
            RewindController rewinder = new RewindController();
            //Hash Table (used in GroceryList to store ingredient------- 2 done
            GroceryList groceryList = new GroceryList();


            Map<String, Runnable> commands = new HashMap<>();

            // 1) Browse all recipes
            commands.put("1", () -> recipeManager.displayAllRecipes());

            // 2) Add a dish to meal plan
            commands.put("2", () -> {
                System.out.print("Enter day of the week (e.g., Monday): ");
                String day = scnr.nextLine();

                System.out.print("Enter recipe name to add: ");
                String recipeName = scnr.nextLine();

                Recipe recipe = recipeManager.getRecipe(recipeName);
                if (recipe != null) {
                    mealPlanner.addMeal(day, recipe);
                    rewinder.addAction(new RewindController.RewindAction(day, recipe));

                    for (Map.Entry<String, String> entry : recipe.getIngredients().entrySet()) {
                        groceryList.addIngredient(entry.getKey(), 1);
                    }
                } else {
                    System.out.println("Recipe not found.");
                }
            });

            // 3) View meal plan
            commands.put("3", () -> mealPlanner.showWeekPlan());

            // 4) View grocery list
            commands.put("4", () -> groceryList.displayList());

            // 5) rewind to last action
            commands.put("5", () -> {
                RewindController.RewindAction lastAction = rewinder.undo();
                if (lastAction != null) {
                    mealPlanner.removeMeal(lastAction.day, lastAction.recipe);
                    for (Map.Entry<String, String> entry : lastAction.recipe.getIngredients().entrySet()) {
                        groceryList.addIngredient(entry.getKey(), -1); // subtract 1 unit
                    }
                }
            });

            // 7) View full recipe instructions
            commands.put("7", () -> {
                System.out.print("Enter recipe name to view: ");
                String viewRecipeName = scnr.nextLine();
                // Search
                Recipe viewRecipe = recipeManager.getRecipe(viewRecipeName);
                if (viewRecipe != null) {
                    viewRecipe.displayRecipe();
                } else {
                    System.out.println("Recipe not found.");
                }
            });

            //Menu prompts
            while (true) {
                System.out.println("\nHey there! Pick something to work on (choose a number from the options below):");
                System.out.println("1) Browse all saved recipes");
                System.out.println("2) Add a dish to your weekly plan");
                System.out.println("3) Check your current meal schedule");
                System.out.println("4) Look at your grocery items");
                System.out.println("5) Revert your last change");
                System.out.println("6) Log out");
                System.out.println("7) Show full instructions for a recipe");

                String input = scnr.nextLine();

                if (input.equals("6"))
                {
                    System.out.println("You’ve been logged out. Goodbye!");
                    break;
                }

                Runnable command = commands.get(input);
                if (command != null)
                {
                    command.run();
                } else {
                    System.out.println("Invalid option. Try again.");
                    //-------

                    //-----
                }
            }
        }
    }
}
