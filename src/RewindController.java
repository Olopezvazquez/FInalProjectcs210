import java.util.*;

public class RewindController
{
    //Stack
    private Stack<RewindAction> undoStack = new Stack<>();
    private Stack<RewindAction> redoStack = new Stack<>();

    public void addAction(RewindAction action)
    {
        undoStack.push(action);
        redoStack.clear();
    }

    public RewindAction undo()
    {
        if (!undoStack.isEmpty())
        {
            RewindAction lastAction = undoStack.pop();
            redoStack.push(lastAction);
            return lastAction;
        }
        else
        {
            System.out.println("Nothing to undo");
            return null;
        }
    }

    public static class RewindAction
    {
        public String day;
        public Recipe recipe;

        public RewindAction(String day, Recipe recipe)
        {
            this.day = day;
            this.recipe = recipe;
        }
    }
}