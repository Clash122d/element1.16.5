// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import javax.annotation.Nullable;
import java.util.Collection;
import org.enginehub.piston.suggestion.SuggestionProvider;
import org.enginehub.piston.Command;
import org.enginehub.piston.part.CommandPart;
import java.util.Optional;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.google.common.collect.ImmutableList;

final class AutoValue_CommandImpl extends CommandImpl
{
    private final String name;
    private final ImmutableList<String> aliases;
    private final Component description;
    private final Optional<Component> footer;
    private final ImmutableList<CommandPart> parts;
    private final Command.Condition condition;
    private final Command.Action action;
    private final SuggestionProvider suggester;
    
    private AutoValue_CommandImpl(final String name, final ImmutableList<String> aliases, final Component description, final Optional<Component> footer, final ImmutableList<CommandPart> parts, final Command.Condition condition, final Command.Action action, final SuggestionProvider suggester) {
        this.name = name;
        this.aliases = aliases;
        this.description = description;
        this.footer = footer;
        this.parts = parts;
        this.condition = condition;
        this.action = action;
        this.suggester = suggester;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public ImmutableList<String> getAliases() {
        return this.aliases;
    }
    
    @Override
    public Component getDescription() {
        return this.description;
    }
    
    @Override
    public Optional<Component> getFooter() {
        return this.footer;
    }
    
    @Override
    public ImmutableList<CommandPart> getParts() {
        return this.parts;
    }
    
    @Override
    public Command.Condition getCondition() {
        return this.condition;
    }
    
    @Override
    public Command.Action getAction() {
        return this.action;
    }
    
    @Override
    public SuggestionProvider getSuggester() {
        return this.suggester;
    }
    
    @Override
    public String toString() {
        return "CommandImpl{name=" + this.name + ", aliases=" + this.aliases + ", description=" + this.description + ", footer=" + this.footer + ", parts=" + this.parts + ", condition=" + this.condition + ", action=" + this.action + ", suggester=" + this.suggester + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CommandImpl) {
            final CommandImpl that = (CommandImpl)o;
            return this.name.equals(that.getName()) && this.aliases.equals((Object)that.getAliases()) && this.description.equals(that.getDescription()) && this.footer.equals(that.getFooter()) && this.parts.equals((Object)that.getParts()) && this.condition.equals(that.getCondition()) && this.action.equals(that.getAction()) && this.suggester.equals(that.getSuggester());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.name.hashCode();
        h$ *= 1000003;
        h$ ^= this.aliases.hashCode();
        h$ *= 1000003;
        h$ ^= this.description.hashCode();
        h$ *= 1000003;
        h$ ^= this.footer.hashCode();
        h$ *= 1000003;
        h$ ^= this.parts.hashCode();
        h$ *= 1000003;
        h$ ^= this.condition.hashCode();
        h$ *= 1000003;
        h$ ^= this.action.hashCode();
        h$ *= 1000003;
        h$ ^= this.suggester.hashCode();
        return h$;
    }
    
    @Override
    public CommandImpl.Builder toBuilder() {
        return new Builder((CommandImpl)this);
    }
    
    static final class Builder implements CommandImpl.Builder
    {
        private String name;
        private ImmutableList<String> aliases;
        private Component description;
        private Optional<Component> footer;
        private ImmutableList.Builder<CommandPart> partsBuilder$;
        private ImmutableList<CommandPart> parts;
        private Command.Condition condition;
        private Command.Action action;
        private SuggestionProvider suggester;
        
        Builder() {
            this.footer = Optional.empty();
        }
        
        private Builder(final CommandImpl source) {
            this.footer = Optional.empty();
            this.name = source.getName();
            this.aliases = source.getAliases();
            this.description = source.getDescription();
            this.footer = source.getFooter();
            this.parts = source.getParts();
            this.condition = source.getCondition();
            this.action = source.getAction();
            this.suggester = source.getSuggester();
        }
        
        @Override
        public CommandImpl.Builder name(final String name) {
            if (name == null) {
                throw new NullPointerException("Null name");
            }
            this.name = name;
            return this;
        }
        
        @Override
        public CommandImpl.Builder aliases(final Collection<String> aliases) {
            this.aliases = (ImmutableList<String>)ImmutableList.copyOf((Collection)aliases);
            return this;
        }
        
        @Override
        public CommandImpl.Builder description(final Component description) {
            if (description == null) {
                throw new NullPointerException("Null description");
            }
            this.description = description;
            return this;
        }
        
        @Override
        public CommandImpl.Builder footer(@Nullable final Component footer) {
            this.footer = Optional.ofNullable(footer);
            return this;
        }
        
        @Override
        public CommandImpl.Builder parts(final Collection<CommandPart> parts) {
            if (this.partsBuilder$ != null) {
                throw new IllegalStateException("Cannot set parts after calling partsBuilder()");
            }
            this.parts = (ImmutableList<CommandPart>)ImmutableList.copyOf((Collection)parts);
            return this;
        }
        
        @Override
        public ImmutableList.Builder<CommandPart> partsBuilder() {
            if (this.partsBuilder$ == null) {
                if (this.parts == null) {
                    this.partsBuilder$ = (ImmutableList.Builder<CommandPart>)ImmutableList.builder();
                }
                else {
                    (this.partsBuilder$ = (ImmutableList.Builder<CommandPart>)ImmutableList.builder()).addAll((Iterable)this.parts);
                    this.parts = null;
                }
            }
            return this.partsBuilder$;
        }
        
        @Override
        public CommandImpl.Builder condition(final Command.Condition condition) {
            if (condition == null) {
                throw new NullPointerException("Null condition");
            }
            this.condition = condition;
            return this;
        }
        
        @Override
        public CommandImpl.Builder action(final Command.Action action) {
            if (action == null) {
                throw new NullPointerException("Null action");
            }
            this.action = action;
            return this;
        }
        
        @Override
        public CommandImpl.Builder suggester(final SuggestionProvider suggester) {
            if (suggester == null) {
                throw new NullPointerException("Null suggester");
            }
            this.suggester = suggester;
            return this;
        }
        
        @Override
        public CommandImpl autoBuild() {
            if (this.partsBuilder$ != null) {
                this.parts = (ImmutableList<CommandPart>)this.partsBuilder$.build();
            }
            else if (this.parts == null) {
                this.parts = (ImmutableList<CommandPart>)ImmutableList.of();
            }
            String missing = "";
            if (this.name == null) {
                missing += " name";
            }
            if (this.aliases == null) {
                missing += " aliases";
            }
            if (this.description == null) {
                missing += " description";
            }
            if (this.condition == null) {
                missing += " condition";
            }
            if (this.action == null) {
                missing += " action";
            }
            if (this.suggester == null) {
                missing += " suggester";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_CommandImpl(this.name, this.aliases, this.description, this.footer, this.parts, this.condition, this.action, this.suggester, null);
        }
    }
}
