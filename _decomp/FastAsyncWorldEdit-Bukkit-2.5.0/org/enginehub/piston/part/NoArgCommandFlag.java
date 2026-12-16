// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.part;

import org.enginehub.piston.config.ColorConfig;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class NoArgCommandFlag implements CommandFlag
{
    public static Builder builder(final char name, final String description) {
        return builder(name, TextComponent.of(description));
    }
    
    public static Builder builder(final char name, final Component description) {
        return new AutoValue_NoArgCommandFlag.Builder().named(name).describedBy(description);
    }
    
    NoArgCommandFlag() {
    }
    
    @Override
    public Component getTextRepresentation() {
        return ColorConfig.partWrapping().wrap(TextComponent.of("["), ColorConfig.mainText().wrap("-" + this.getName()), TextComponent.of("]"));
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
        
        public final ArgAcceptingCommandFlag.Builder withRequiredArg() {
            final NoArgCommandFlag flag = this.build();
            return ArgAcceptingCommandFlag.builder(flag.getName(), flag.getDescription());
        }
        
        public abstract NoArgCommandFlag build();
    }
}
