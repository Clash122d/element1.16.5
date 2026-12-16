// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.part;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collector;
import org.enginehub.piston.util.ComponentHelper;
import org.enginehub.piston.config.ColorConfig;
import java.util.function.Function;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.Command;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class SubCommandPart implements ArgConsumingCommandPart
{
    public static Builder builder(final TranslatableComponent name, final Component description) {
        return new AutoValue_SubCommandPart.Builder().named(name).describedBy(description);
    }
    
    public abstract ImmutableList<Command> getCommands();
    
    @Override
    public Component getTextRepresentation() {
        final ImmutableList.Builder<Component> builder = (ImmutableList.Builder<Component>)ImmutableList.builder();
        builder.add((Object)TextComponent.of(this.isRequired() ? "<" : "["));
        builder.addAll((Iterable)this.getCommands().stream().map(Command::getName).map((Function<? super Object, ?>)ColorConfig.mainText()::wrap).collect((Collector<? super Object, ?, Component>)ComponentHelper.joiningWithBar()).children());
        builder.add((Object)TextComponent.of(this.isRequired() ? ">" : "]"));
        return ColorConfig.partWrapping().wrap((List<Component>)builder.build());
    }
    
    @AutoValue.Builder
    public abstract static class Builder
    {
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
        
        public final Builder withCommands(final Collection<Command> commands) {
            return this.commands(commands);
        }
        
        abstract Builder commands(final Collection<Command> p0);
        
        public final Builder required() {
            return this.required(true);
        }
        
        public final Builder optional() {
            return this.required(false);
        }
        
        abstract Builder required(final boolean p0);
        
        public abstract SubCommandPart build();
    }
}
