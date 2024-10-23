package g63737.dev.ascii.model;

import g63737.dev.ascii.util.Command;

import java.util.Stack;

public class CommandManager {

    private Stack<Command> undoStack;
    private Stack<Command> redoStack;

    public CommandManager() {
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    public void doIt(Command command){
        this.undoStack.add(command);
        command.execute();
        this.redoStack.clear();

    }

    public void undo(){
        if (!this.undoStack.empty()){
            Command command = this.undoStack.pop();
            command.unexecute();
            this.redoStack.add(command);
        }
    }

    public void redo(){
        if(!this.redoStack.empty()){
            Command command = this.redoStack.pop();
            command.execute();
            this.redoStack.add(command);
        }
    }
}
