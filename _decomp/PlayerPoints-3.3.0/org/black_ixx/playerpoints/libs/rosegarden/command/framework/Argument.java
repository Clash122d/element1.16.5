// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.framework;

import java.util.Collection;

public interface Argument
{
    String name();
    
    boolean optional();
    
    ArgumentCondition condition();
    
    default String parameter() {
        if (this.optional()) {
            return "[" + this.name() + "]";
        }
        return "<" + this.name() + ">";
    }
    
    public static class CommandArgument<T> implements Argument
    {
        private final String name;
        private final boolean optional;
        private final ArgumentCondition condition;
        private final ArgumentHandler<T> handler;
        
        public CommandArgument(final String name, final boolean optional, final ArgumentCondition condition, final ArgumentHandler<T> handler) {
            this.name = name;
            this.optional = optional;
            this.condition = condition;
            this.handler = handler;
        }
        
        @Override
        public String name() {
            return this.name;
        }
        
        @Override
        public boolean optional() {
            return this.optional;
        }
        
        @Override
        public ArgumentCondition condition() {
            return this.condition;
        }
        
        public ArgumentHandler<T> handler() {
            return this.handler;
        }
    }
    
    public static class SubCommandArgument implements Argument
    {
        private final String name;
        private final boolean optional;
        private final ArgumentCondition condition;
        private final Collection<RoseCommand> subCommands;
        
        public SubCommandArgument(final String name, final boolean optional, final ArgumentCondition condition, final Collection<RoseCommand> subCommands) {
            this.name = name;
            this.optional = optional;
            this.condition = condition;
            this.subCommands = subCommands;
        }
        
        @Override
        public String name() {
            return this.name;
        }
        
        @Override
        public boolean optional() {
            return this.optional;
        }
        
        @Override
        public ArgumentCondition condition() {
            return this.condition;
        }
        
        public Collection<RoseCommand> subCommands() {
            return this.subCommands;
        }
    }
}
