// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.part;

import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.config.ColorConfig;
import org.enginehub.piston.inject.Key;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class ArgAcceptingCommandFlag implements CommandFlag, ArgAcceptingCommandPart
{
    public static Builder builder(final char name, final Component description) {
        return new AutoValue_ArgAcceptingCommandFlag.Builder().named(name).describedBy(description).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of());
    }
    
    ArgAcceptingCommandFlag() {
    }
    
    @Override
    public Component getTextRepresentation() {
        return ColorConfig.partWrapping().wrap(TextComponent.of("["), ColorConfig.mainText().wrap("-" + this.getName()), TextComponent.space(), TextComponent.of("<"), ColorConfig.mainText().wrap(this.getArgumentName()), TextComponent.of(">"), TextComponent.of("]"));
    }
    
    @AutoValue.Builder
    public abstract static class Builder
    {
        public final Builder named(final char name) {
            return this.name(name);
        }
        
        abstract Builder name(final char p0);
        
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
        
        public final Builder argNamed(final String name) {
            return this.argNamed(TranslatableComponent.of(name));
        }
        
        public final Builder argNamed(final TranslatableComponent name) {
            return this.argumentName(name);
        }
        
        abstract Builder argumentName(final TranslatableComponent p0);
        
        public abstract ArgAcceptingCommandFlag build();
    }
}
