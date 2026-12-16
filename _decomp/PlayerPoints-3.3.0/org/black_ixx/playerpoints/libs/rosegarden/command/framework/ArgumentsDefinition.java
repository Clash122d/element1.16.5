// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.framework;

import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ArgumentsDefinition
{
    private static final ArgumentsDefinition EMPTY;
    private final List<Argument> arguments;
    
    public ArgumentsDefinition(final List<Argument> arguments) {
        this.arguments = arguments;
    }
    
    public Argument get(final int index) {
        return this.arguments.get(index);
    }
    
    public int size() {
        return this.arguments.size();
    }
    
    public String getParametersString(final CommandContext context) {
        return getParametersString(context, this.arguments);
    }
    
    public static String getParametersString(final CommandContext context, final List<Argument> arguments) {
        final StringBuilder stringBuilder = new StringBuilder();
        for (final Argument argument : arguments) {
            if (!argument.condition().test(context)) {
                continue;
            }
            final String[] rawArguments = context.getRawArguments(argument);
            if (rawArguments.length > 0) {
                for (final String arg : rawArguments) {
                    stringBuilder.append(arg).append(' ');
                }
            }
            else {
                stringBuilder.append(argument.parameter()).append(' ');
            }
        }
        return stringBuilder.toString().trim();
    }
    
    public static ArgumentsDefinition empty() {
        return ArgumentsDefinition.EMPTY;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static <T> ArgumentsDefinition of(final String name1, final ArgumentHandler<T> handler1) {
        return new Builder().required(name1, handler1).build();
    }
    
    public static <T> ArgumentsDefinition of(final String name1, final ArgumentHandler<T> handler1, final String name2, final ArgumentHandler<T> handler2) {
        return new Builder().required(name1, handler1).required(name2, handler2).build();
    }
    
    public static <T> ArgumentsDefinition of(final String name1, final ArgumentHandler<T> handler1, final String name2, final ArgumentHandler<T> handler2, final String name3, final ArgumentHandler<T> handler3) {
        return new Builder().required(name1, handler1).required(name2, handler2).required(name3, handler3).build();
    }
    
    static {
        EMPTY = new ArgumentsDefinition(Collections.emptyList());
    }
    
    public static class Builder
    {
        private final List<Argument> arguments;
        
        private Builder() {
            this.arguments = new ArrayList<Argument>();
        }
        
        public <T> Builder required(final String name, final ArgumentHandler<T> handler) {
            this.arguments.add(new Argument.CommandArgument<Object>(name, false, c -> true, (ArgumentHandler<Object>)handler));
            return this;
        }
        
        public <T> Builder optional(final String name, final ArgumentHandler<T> handler) {
            this.arguments.add(new Argument.CommandArgument<Object>(name, true, c -> true, (ArgumentHandler<Object>)handler));
            return this;
        }
        
        public <T> Builder optional(final String name, final ArgumentHandler<T> handler, final ArgumentCondition condition) {
            this.arguments.add(new Argument.CommandArgument<Object>(name, true, condition, (ArgumentHandler<Object>)handler));
            return this;
        }
        
        public ArgumentsDefinition requiredSub(final String name, final RoseCommand... subCommands) {
            if (subCommands.length == 0) {
                throw new IllegalArgumentException("subCommands cannot be empty");
            }
            this.arguments.add(new Argument.SubCommandArgument(name, false, c -> true, Arrays.asList(subCommands)));
            return new ArgumentsDefinition(this.arguments);
        }
        
        public ArgumentsDefinition requiredSub(final RoseCommand... subCommands) {
            return this.requiredSub("subcommand", subCommands);
        }
        
        public ArgumentsDefinition optionalSub(final String name, final RoseCommand... subCommands) {
            if (subCommands.length == 0) {
                throw new IllegalArgumentException("subCommands cannot be empty");
            }
            this.arguments.add(new Argument.SubCommandArgument(name, true, c -> true, Arrays.asList(subCommands)));
            return new ArgumentsDefinition(this.arguments);
        }
        
        public ArgumentsDefinition optionalSub(final RoseCommand... subCommands) {
            return this.optionalSub("subcommand", subCommands);
        }
        
        public ArgumentsDefinition optionalSub(final String name, final ArgumentCondition condition, final RoseCommand... subCommands) {
            if (subCommands.length == 0) {
                throw new IllegalArgumentException("subCommands cannot be empty");
            }
            this.arguments.add(new Argument.SubCommandArgument(name, true, condition, Arrays.asList(subCommands)));
            return new ArgumentsDefinition(this.arguments);
        }
        
        public ArgumentsDefinition optionalSub(final ArgumentCondition condition, final RoseCommand... subCommands) {
            return this.optionalSub("subcommand", condition, subCommands);
        }
        
        public ArgumentsDefinition build() {
            return new ArgumentsDefinition(this.arguments);
        }
    }
}
