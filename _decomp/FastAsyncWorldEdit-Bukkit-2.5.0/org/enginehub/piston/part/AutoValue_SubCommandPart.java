// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.part;

import java.util.Collection;
import org.enginehub.piston.Command;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.Component;

final class AutoValue_SubCommandPart extends SubCommandPart
{
    private final Component description;
    private final boolean required;
    private final TranslatableComponent argumentName;
    private final ImmutableList<Command> commands;
    
    private AutoValue_SubCommandPart(final Component description, final boolean required, final TranslatableComponent argumentName, final ImmutableList<Command> commands) {
        this.description = description;
        this.required = required;
        this.argumentName = argumentName;
        this.commands = commands;
    }
    
    @Override
    public Component getDescription() {
        return this.description;
    }
    
    @Override
    public boolean isRequired() {
        return this.required;
    }
    
    @Override
    public TranslatableComponent getArgumentName() {
        return this.argumentName;
    }
    
    @Override
    public ImmutableList<Command> getCommands() {
        return this.commands;
    }
    
    @Override
    public String toString() {
        return "SubCommandPart{description=" + this.description + ", required=" + this.required + ", argumentName=" + this.argumentName + ", commands=" + this.commands + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SubCommandPart) {
            final SubCommandPart that = (SubCommandPart)o;
            return this.description.equals(that.getDescription()) && this.required == that.isRequired() && this.argumentName.equals(that.getArgumentName()) && this.commands.equals((Object)that.getCommands());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.description.hashCode();
        h$ *= 1000003;
        h$ ^= (this.required ? 1231 : 1237);
        h$ *= 1000003;
        h$ ^= this.argumentName.hashCode();
        h$ *= 1000003;
        h$ ^= this.commands.hashCode();
        return h$;
    }
    
    static final class Builder extends SubCommandPart.Builder
    {
        private Component description;
        private Boolean required;
        private TranslatableComponent argumentName;
        private ImmutableList<Command> commands;
        
        @Override
        SubCommandPart.Builder description(final Component description) {
            if (description == null) {
                throw new NullPointerException("Null description");
            }
            this.description = description;
            return this;
        }
        
        @Override
        SubCommandPart.Builder required(final boolean required) {
            this.required = required;
            return this;
        }
        
        @Override
        SubCommandPart.Builder argumentName(final TranslatableComponent argumentName) {
            if (argumentName == null) {
                throw new NullPointerException("Null argumentName");
            }
            this.argumentName = argumentName;
            return this;
        }
        
        @Override
        SubCommandPart.Builder commands(final Collection<Command> commands) {
            this.commands = (ImmutableList<Command>)ImmutableList.copyOf((Collection)commands);
            return this;
        }
        
        @Override
        public SubCommandPart build() {
            String missing = "";
            if (this.description == null) {
                missing += " description";
            }
            if (this.required == null) {
                missing += " required";
            }
            if (this.argumentName == null) {
                missing += " argumentName";
            }
            if (this.commands == null) {
                missing += " commands";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_SubCommandPart(this.description, this.required, this.argumentName, this.commands, null);
        }
    }
}
