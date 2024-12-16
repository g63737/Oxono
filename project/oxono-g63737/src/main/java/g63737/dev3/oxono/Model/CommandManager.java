package g63737.dev3.oxono.Model;

import g63737.dev3.oxono.Util.Command;

import java.util.Stack;

/**
 * Manages a history of commands to support undo and redo functionality.
 *
 * The {@link CommandManager} class is responsible for executing commands,
 * undoing the most recent command, and redoing a previously undone command.
 * It maintains two stacks: one for undo and one for redo. The class allows
 * sequential undo and redo operations, ensuring the proper order of command execution.
 */

public class CommandManager {

    private Stack<Command> undoStack;
    private Stack<Command> redoStack;

    /**
     * Constructs a new {@link CommandManager} with empty undo and redo stacks.
     */
    public CommandManager() {
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    /**
     * Executes the given command and stores it in the undo stack. Clears the redo stack.
     *
     * @param command The command to be executed.
     */
    public void doIt(Command command){
        this.undoStack.add(command);
        command.execute();
        this.redoStack.clear();

    }

    /**
     * Undoes the most recent command, if any, and moves it to the redo stack.
     */
    public void undo(){
        if (!this.undoStack.empty()){
            Command command = this.undoStack.pop();
            command.unexecute();
            this.redoStack.add(command);
        }
    }

    /**
     * Redoes the most recent undone command, if any, and moves it to the undo stack.
     */
    public void redo(){
        if(!this.redoStack.empty()){
            Command command = this.redoStack.pop();
            command.execute();
            this.undoStack.add(command);
        }
    }
    /**
     * Checks if there are any commands available to undo.
     *
     * @return true if there are commands in the undo stack, false otherwise.
     */
    public boolean canUndo(){
        return !undoStack.empty();
    }

    /**
     * Checks if there are any commands available to redo.
     *
     * @return true if there are commands in the redo stack, false otherwise.
     */
    public boolean canRedo(){
        return !redoStack.empty();
    }

}
