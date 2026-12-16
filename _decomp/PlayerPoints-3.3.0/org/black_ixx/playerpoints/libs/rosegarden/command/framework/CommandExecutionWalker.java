// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.framework;

import java.util.Collections;
import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.ArrayList;
import java.util.List;

public class CommandExecutionWalker
{
    private RoseCommand command;
    private ArgumentsDefinition currentDefinition;
    private int argumentIndex;
    private boolean exited;
    private boolean completed;
    private List<Argument> unconsumed;
    
    public CommandExecutionWalker(final RoseCommand command) {
        this.command = command;
        this.currentDefinition = command.getCommandArguments();
        this.argumentIndex = 0;
        this.exited = false;
        this.completed = (this.currentDefinition.size() == 0);
        this.unconsumed = new ArrayList<Argument>();
    }
    
    public void step(final BiFunction<RoseCommand, Argument.CommandArgument<?>, Boolean> walker, final Function<Argument.SubCommandArgument, RoseCommand> subCommandSelector) {
        if (this.completed) {
            throw new IllegalStateException("Walker has already finished executing");
        }
        final Argument argument = this.currentDefinition.get(this.argumentIndex);
        if (argument instanceof Argument.SubCommandArgument) {
            final Argument.SubCommandArgument subCommandArgument = (Argument.SubCommandArgument)argument;
            final RoseCommand nextCommand = subCommandSelector.apply(subCommandArgument);
            if (nextCommand == null) {
                this.exited = true;
                return;
            }
            this.command = nextCommand;
            this.currentDefinition = this.command.getCommandArguments();
            this.argumentIndex = 0;
        }
        else {
            if (!(argument instanceof Argument.CommandArgument)) {
                throw new IllegalStateException("Invalid argument type: " + argument.getClass().getName());
            }
            final Argument.CommandArgument<?> commandArgument = (Argument.CommandArgument<?>)argument;
            if (!walker.apply(this.command, commandArgument)) {
                this.exited = true;
                while (++this.argumentIndex < this.currentDefinition.size()) {
                    this.unconsumed.add(this.currentDefinition.get(this.argumentIndex));
                }
                return;
            }
            ++this.argumentIndex;
        }
        if (this.argumentIndex >= this.currentDefinition.size()) {
            this.completed = true;
        }
    }
    
    public List<Argument> walkRemaining() {
        if (this.completed) {
            return Collections.emptyList();
        }
        final List<Argument> remaining = new ArrayList<Argument>();
        while (this.hasNext()) {
            this.step((command, argument) -> {
                remaining.add(argument);
                return Boolean.valueOf(true);
            }, argument -> {
                remaining.add(argument);
                return null;
            });
        }
        this.completed = true;
        return remaining;
    }
    
    public List<Argument> getUnconsumed() {
        return this.unconsumed;
    }
    
    public boolean hasNext() {
        return !this.exited && !this.completed;
    }
    
    public boolean hasNextStep() {
        return this.currentDefinition.size() > this.argumentIndex + 1;
    }
    
    public boolean isCompleted() {
        return this.completed && this.command != null;
    }
    
    public RoseCommand getCurrentCommand() {
        return this.command;
    }
}
