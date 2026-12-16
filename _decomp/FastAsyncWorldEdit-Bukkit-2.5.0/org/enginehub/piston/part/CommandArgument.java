// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.part;

import java.util.List;
import org.enginehub.piston.config.ColorConfig;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.inject.Key;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class CommandArgument implements ArgAcceptingCommandPart
{
    public static Builder builder(final TranslatableComponent name, final Component description) {
        return new AutoValue_CommandArgument.Builder().named(name).describedBy(description).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableSet.of()).variable(false);
    }
    
    public abstract boolean isVariable();
    
    @Override
    public final boolean isRequired() {
        return this.getDefaults().isEmpty();
    }
    
    @Override
    public Component getTextRepresentation() {
        final ImmutableList.Builder<Component> builder = (ImmutableList.Builder<Component>)ImmutableList.builder();
        builder.add((Object)TextComponent.of(this.isRequired() ? "<" : "["));
        builder.add((Object)ColorConfig.mainText().wrap(this.getArgumentName()));
        if (this.isVariable()) {
            builder.add((Object)ColorConfig.textModifier().wrap("..."));
        }
        builder.add((Object)TextComponent.of(this.isRequired() ? ">" : "]"));
        return ColorConfig.partWrapping().wrap((List<Component>)builder.build());
    }
    
    @AutoValue.Builder
    public abstract static class Builder
    {
        public final Builder named(final String name) {
            return this.named(TranslatableComponent.of(name));
        }
        
        public final Builder named(final TranslatableComponent name) {
            return this.argumentName(name);
        }
        
        abstract Builder argumentName(final TranslatableComponent p0);
        
        public final Builder describedBy(final String description) {
            return this.describedBy(TextComponent.of(description));
        }
        
        public final Builder describedBy(final Component description) {
            return this.description(description);
        }
        
        abstract Builder description(final Component p0);
        
        public final Builder defaultsTo(final Iterable<String> defaults) {
            return this.defaults(defaults);
        }
        
        abstract Builder defaults(final Iterable<String> p0);
        
        public final Builder ofTypes(final Collection<Key<?>> types) {
            return this.types(types);
        }
        
        abstract Builder types(final Collection<Key<?>> p0);
        
        public abstract Builder variable(final boolean p0);
        
        public abstract CommandArgument build();
    }
}
