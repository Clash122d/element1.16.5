// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.exception;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.google.common.collect.Iterables;
import org.enginehub.piston.Command;
import com.google.common.collect.ImmutableList;

public class ConditionFailedException extends CommandException
{
    public ConditionFailedException(final ImmutableList<Command> commands) {
        super(TextComponent.of("Condition failed: " + ((Command)Iterables.getLast((Iterable)commands)).getCondition()), commands);
    }
    
    public Command.Condition getCondition() {
        return ((Command)Iterables.getLast((Iterable)this.commands)).getCondition();
    }
}
