// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston;

import javax.annotation.Nullable;
import java.util.Collection;
import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.util.HelpGenerator;
import org.enginehub.piston.suggestion.SuggestionProvider;
import org.enginehub.piston.part.CommandPart;
import java.util.Optional;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.google.common.collect.ImmutableList;

public interface Command
{
    String getName();
    
    ImmutableList<String> getAliases();
    
    Component getDescription();
    
    Optional<Component> getFooter();
    
    ImmutableList<CommandPart> getParts();
    
    Condition getCondition();
    
    Action getAction();
    
    SuggestionProvider getSuggester();
    
    Builder toBuilder();
    
    default Component getUsage() {
        return HelpGenerator.create((Iterable<Command>)ImmutableList.of((Object)this)).getUsage();
    }
    
    default Component getFullHelp() {
        return HelpGenerator.create((Iterable<Command>)ImmutableList.of((Object)this)).getFullHelp();
    }
    
    public interface Action
    {
        public static final Action NULL_ACTION = params -> 0;
        
        int run(final CommandParameters p0) throws Exception;
    }
    
    public interface Condition
    {
        public static final Condition TRUE = p -> true;
        public static final Condition FALSE = p -> false;
        
        boolean satisfied(final InjectedValueAccess p0);
        
        default Condition and(final Condition other) {
            return c -> this.satisfied(c) && other.satisfied(c);
        }
        
        default Condition or(final Condition other) {
            return c -> this.satisfied(c) || other.satisfied(c);
        }
        
        default Condition not() {
            return c -> !this.satisfied(c);
        }
        
        default <T extends Condition> Optional<T> as(final Class<T> type) {
            if (type.isInstance(this)) {
                return Optional.of(type.cast(this));
            }
            return Optional.empty();
        }
    }
    
    public interface Builder
    {
        Builder name(final String p0);
        
        Builder aliases(final Collection<String> p0);
        
        Builder description(final Component p0);
        
        Builder footer(@Nullable final Component p0);
        
        Builder parts(final Collection<CommandPart> p0);
        
        Builder addPart(final CommandPart p0);
        
        Builder addParts(final CommandPart... p0);
        
        Builder addParts(final Iterable<CommandPart> p0);
        
        Builder action(final Action p0);
        
        Builder condition(final Condition p0);
        
        Builder suggester(final SuggestionProvider p0);
        
        Command build();
    }
}
