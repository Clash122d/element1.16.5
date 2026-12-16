// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.util.Iterator;
import java.util.ArrayList;

public abstract class AbstractCompoundCommand extends AbstractUndoableCommand
{
    protected ArrayList atomCommands;
    
    public AbstractCompoundCommand() {
        this.atomCommands = new ArrayList();
    }
    
    public void addCommand(final UndoableCommand command) {
        if (command.shouldExecute()) {
            this.atomCommands.add(command);
        }
    }
    
    @Override
    public void execute() {
        final int n = this.atomCommands.size();
        for (final Object atomCommand : this.atomCommands) {
            final UndoableCommand cmd = (UndoableCommand)atomCommand;
            cmd.execute();
        }
    }
    
    @Override
    public void undo() {
        final int size = this.atomCommands.size();
        for (int i = size - 1; i >= 0; --i) {
            final UndoableCommand command = this.atomCommands.get(i);
            command.undo();
        }
    }
    
    @Override
    public void redo() {
        final int n = this.atomCommands.size();
        for (final Object atomCommand : this.atomCommands) {
            final UndoableCommand cmd = (UndoableCommand)atomCommand;
            cmd.redo();
        }
    }
    
    @Override
    public boolean shouldExecute() {
        boolean shouldExecute = true;
        if (this.atomCommands.size() == 0) {
            shouldExecute = false;
        }
        UndoableCommand command;
        for (int n = this.atomCommands.size(), i = 0; i < n && shouldExecute; shouldExecute = (command.shouldExecute() && shouldExecute), ++i) {
            command = this.atomCommands.get(i);
        }
        return shouldExecute;
    }
    
    public int getCommandNumber() {
        return this.atomCommands.size();
    }
}
