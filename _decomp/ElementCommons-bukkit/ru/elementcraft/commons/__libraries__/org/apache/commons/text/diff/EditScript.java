// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.diff;

import java.util.ArrayList;
import java.util.List;

public class EditScript<T>
{
    private final List<EditCommand<T>> commands;
    private int lcsLength;
    private int modifications;
    
    public EditScript() {
        this.commands = new ArrayList<EditCommand<T>>();
        this.lcsLength = 0;
        this.modifications = 0;
    }
    
    public void append(final DeleteCommand<T> command) {
        this.commands.add(command);
        ++this.modifications;
    }
    
    public void append(final InsertCommand<T> command) {
        this.commands.add(command);
        ++this.modifications;
    }
    
    public void append(final KeepCommand<T> command) {
        this.commands.add(command);
        ++this.lcsLength;
    }
    
    public int getLCSLength() {
        return this.lcsLength;
    }
    
    public int getModifications() {
        return this.modifications;
    }
    
    public void visit(final CommandVisitor<T> visitor) {
        this.commands.forEach(command -> command.accept(visitor));
    }
}
