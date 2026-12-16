// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.util;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import javax.annotation.Nullable;
import org.enginehub.piston.config.ColorConfig;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.stream.Collector;

public class ComponentHelper
{
    public static Collector<Component, ?, Component> joiningWithBar() {
        return joiningTexts(TextComponent.empty(), ColorConfig.partWrapping().wrap("|"), TextComponent.empty());
    }
    
    public static Collector<Component, ?, Component> joiningTexts(final Component prefix, final Component delimiter, final Component suffix) {
        return Collector.of(() -> new ComponentJoiner(prefix, delimiter, suffix), ComponentJoiner::add, ComponentJoiner::merge, ComponentJoiner::finish, new Collector.Characteristics[0]);
    }
    
    private ComponentHelper() {
    }
    
    private static final class ComponentJoiner
    {
        private final Component prefix;
        private final Component suffix;
        private final Component delimiter;
        @Nullable
        private TextComponent.Builder value;
        @Nullable
        private Component nullValue;
        
        private ComponentJoiner(final Component prefix, final Component delimiter, final Component suffix) {
            this.prefix = prefix;
            this.suffix = suffix;
            this.delimiter = delimiter;
        }
        
        private TextComponent.Builder initBuilder() {
            if (this.value == null) {
                this.value = TextComponent.builder("");
            }
            else {
                this.value.append(this.delimiter);
            }
            return this.value;
        }
        
        public void add(final Component component) {
            this.initBuilder().append(component);
        }
        
        public ComponentJoiner merge(final ComponentJoiner other) {
            if (other.value != null) {
                this.initBuilder().append(((ComponentBuilder<Component, B>)other.value).build());
            }
            return this;
        }
        
        public Component finish() {
            if (this.value != null) {
                return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder("")).append(this.prefix)).append(((ComponentBuilder<TextComponent, B>)this.value).build().children())).append(this.suffix)).build();
            }
            if (this.nullValue != null) {
                return this.nullValue;
            }
            return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)this.initBuilder()).append(this.prefix)).append(this.suffix)).build();
        }
    }
}
