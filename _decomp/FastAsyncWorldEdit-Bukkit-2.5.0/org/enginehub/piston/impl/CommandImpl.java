// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import com.google.common.base.Preconditions;
import org.enginehub.piston.suggestion.SuggestionProvider;
import javax.annotation.Nullable;
import org.enginehub.piston.suggestion.DefaultSuggestionProvider;
import org.enginehub.piston.part.CommandPart;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.google.auto.value.AutoValue;
import org.enginehub.piston.Command;

@AutoValue
abstract class CommandImpl implements Command
{
    static Builder builder(final String name) {
        return new AutoValue_CommandImpl.Builder().footer((Component)null).condition(Condition.TRUE).name(name).aliases((Collection<String>)ImmutableList.of()).parts((Collection<CommandPart>)ImmutableList.of()).action(Action.NULL_ACTION).suggester(DefaultSuggestionProvider.getInstance());
    }
    
    @Override
    public abstract Builder toBuilder();
    
    @AutoValue.Builder
    interface Builder extends Command.Builder
    {
        Builder name(final String p0);
        
        Builder aliases(final Collection<String> p0);
        
        Builder description(final Component p0);
        
        Builder footer(@Nullable final Component p0);
        
        Builder parts(final Collection<CommandPart> p0);
        
        Builder action(final Action p0);
        
        Builder condition(final Condition p0);
        
        Builder suggester(final SuggestionProvider p0);
        
        ImmutableList.Builder<CommandPart> partsBuilder();
        
        default Builder addPart(final CommandPart part) {
            this.partsBuilder().add((Object)part);
            return this;
        }
        
        default Builder addParts(final CommandPart... parts) {
            this.partsBuilder().add((Object[])parts);
            return this;
        }
        
        default Builder addParts(final Iterable<CommandPart> parts) {
            this.partsBuilder().addAll((Iterable)parts);
            return this;
        }
        
        CommandImpl autoBuild();
        
        default CommandImpl build() {
            final CommandImpl auto = this.autoBuild();
            Preconditions.checkState(auto.getName().length() > 0, (Object)"command name must not be empty");
            return auto;
        }
    }
}
