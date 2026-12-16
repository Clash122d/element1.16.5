// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.minecraft.util.commands;

import java.util.ListIterator;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class CommandException extends Exception
{
    private final List<String> commandStack;
    
    public CommandException() {
        this.commandStack = new ArrayList<String>();
    }
    
    public CommandException(final String message) {
        super(message);
        this.commandStack = new ArrayList<String>();
    }
    
    public CommandException(final String message, final Throwable t) {
        super(message, t);
        this.commandStack = new ArrayList<String>();
    }
    
    public CommandException(final Throwable t) {
        super(t);
        this.commandStack = new ArrayList<String>();
    }
    
    public void prependStack(final String name) {
        this.commandStack.add(name);
    }
    
    public String getCommandUsed(final String prefix, @Nullable final String spacedSuffix) {
        Preconditions.checkNotNull((Object)prefix);
        final StringBuilder builder = new StringBuilder();
        if (prefix != null) {
            builder.append(prefix);
        }
        final ListIterator<String> li = this.commandStack.listIterator(this.commandStack.size());
        while (li.hasPrevious()) {
            if (li.previousIndex() != this.commandStack.size() - 1) {
                builder.append(" ");
            }
            builder.append(li.previous());
        }
        if (spacedSuffix != null) {
            if (builder.length() > 0) {
                builder.append(" ");
            }
            builder.append(spacedSuffix);
        }
        return builder.toString().trim();
    }
}
