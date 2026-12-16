// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text;

import com.google.common.base.Objects;
import java.util.ArrayList;
import com.google.common.base.Preconditions;
import me.lucko.helper.text.event.HoverEvent;
import me.lucko.helper.text.event.ClickEvent;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;
import java.util.Arrays;
import java.util.Collections;
import me.lucko.helper.text.format.TextDecoration;
import java.util.Set;
import me.lucko.helper.text.format.TextColor;
import java.util.List;

public class TranslatableComponent extends AbstractBuildableComponent<TranslatableComponent, Builder>
{
    private final String key;
    private final List<Component> args;
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static Builder builder(final String key) {
        return new Builder().key(key);
    }
    
    public static TranslatableComponent of(final String key) {
        return builder(key).build();
    }
    
    public static TranslatableComponent of(final String key, final TextColor color) {
        return ((AbstractBuilder<C, Builder>)builder(key)).color(color).build();
    }
    
    public static TranslatableComponent of(final String key, final TextColor color, final Set<TextDecoration> decorations) {
        return ((BuildableComponent.Builder<C, Builder>)((AbstractBuilder<C, Builder>)builder(key)).color(color)).decorations(decorations, true).build();
    }
    
    public static TranslatableComponent of(final String key, final Component... args) {
        return of(key, (TextColor)null, args);
    }
    
    public static TranslatableComponent of(final String key, final TextColor color, final Component... args) {
        return of(key, color, Collections.emptySet(), args);
    }
    
    public static TranslatableComponent of(final String key, final TextColor color, final Set<TextDecoration> decorations, final Component... args) {
        return of(key, color, decorations, Arrays.asList(args));
    }
    
    public static TranslatableComponent of(final String key, final List<Component> args) {
        return of(key, null, args);
    }
    
    public static TranslatableComponent of(final String key, final TextColor color, final List<Component> args) {
        return of(key, color, Collections.emptySet(), args);
    }
    
    public static TranslatableComponent of(final String key, final TextColor color, final Set<TextDecoration> decorations, final List<Component> args) {
        return ((BuildableComponent.Builder<C, Builder>)((AbstractBuilder<C, Builder>)builder()).color(color)).decorations(decorations, true).key(key).args(args).build();
    }
    
    public static TranslatableComponent make(final Consumer<Builder> consumer) {
        final Builder builder = builder();
        consumer.accept(builder);
        return builder.build();
    }
    
    public static TranslatableComponent make(final String key, final Consumer<Builder> consumer) {
        final Builder builder = builder(key);
        consumer.accept(builder);
        return builder.build();
    }
    
    public static TranslatableComponent make(final String key, final List<Component> args, final Consumer<Builder> consumer) {
        final Builder builder = builder(key).args(args);
        consumer.accept(builder);
        return builder.build();
    }
    
    protected TranslatableComponent(final Builder builder) {
        super(builder);
        this.key = builder.key;
        this.args = (List<Component>)ImmutableList.copyOf((Collection)builder.args);
    }
    
    protected TranslatableComponent(final List<Component> children, final TextColor color, final TextDecoration.State obfuscated, final TextDecoration.State bold, final TextDecoration.State strikethrough, final TextDecoration.State underlined, final TextDecoration.State italic, final ClickEvent clickEvent, final HoverEvent hoverEvent, final String insertion, final String key, final List<Component> args) {
        super(children, color, obfuscated, bold, strikethrough, underlined, italic, clickEvent, hoverEvent, insertion);
        this.key = key;
        this.args = (List<Component>)ImmutableList.copyOf((Collection)args);
    }
    
    public String key() {
        return this.key;
    }
    
    public TranslatableComponent key(final String key) {
        return new TranslatableComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, (String)Preconditions.checkNotNull((Object)key, (Object)"key"), this.args);
    }
    
    public List<Component> args() {
        return Collections.unmodifiableList((List<? extends Component>)this.args);
    }
    
    public TranslatableComponent args(final List<Component> args) {
        return new TranslatableComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.key, args);
    }
    
    @Override
    public TranslatableComponent append(final Component component) {
        this.detectCycle(component);
        final List<Component> children = new ArrayList<Component>(this.children.size() + 1);
        children.addAll(this.children);
        children.add(component);
        return new TranslatableComponent(children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.key, this.args);
    }
    
    @Override
    public TranslatableComponent color(final TextColor color) {
        return new TranslatableComponent(this.children, color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.key, this.args);
    }
    
    @Override
    public TranslatableComponent decoration(final TextDecoration decoration, final boolean flag) {
        return (TranslatableComponent)super.decoration(decoration, flag);
    }
    
    @Override
    public TranslatableComponent decoration(final TextDecoration decoration, final TextDecoration.State state) {
        switch (decoration) {
            case BOLD: {
                return new TranslatableComponent(this.children, this.color, this.obfuscated, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.key, this.args);
            }
            case ITALIC: {
                return new TranslatableComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.clickEvent, this.hoverEvent, this.insertion, this.key, this.args);
            }
            case UNDERLINE: {
                return new TranslatableComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.key, this.args);
            }
            case STRIKETHROUGH: {
                return new TranslatableComponent(this.children, this.color, this.obfuscated, this.bold, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.key, this.args);
            }
            case OBFUSCATED: {
                return new TranslatableComponent(this.children, this.color, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.key, this.args);
            }
            default: {
                throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
            }
        }
    }
    
    @Override
    public TranslatableComponent clickEvent(final ClickEvent event) {
        return new TranslatableComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, event, this.hoverEvent, this.insertion, this.key, this.args);
    }
    
    @Override
    public TranslatableComponent hoverEvent(final HoverEvent event) {
        if (event != null) {
            this.detectCycle(event.value());
        }
        return new TranslatableComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, event, this.insertion, this.key, this.args);
    }
    
    @Override
    public TranslatableComponent insertion(final String insertion) {
        return new TranslatableComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, insertion, this.key, this.args);
    }
    
    @Override
    public TranslatableComponent mergeStyle(final Component that) {
        return new TranslatableComponent(this.children, that.color(), that.decoration(TextDecoration.OBFUSCATED), that.decoration(TextDecoration.BOLD), that.decoration(TextDecoration.STRIKETHROUGH), that.decoration(TextDecoration.UNDERLINE), that.decoration(TextDecoration.ITALIC), that.clickEvent(), that.hoverEvent(), that.insertion(), this.key, this.args);
    }
    
    @Override
    public TranslatableComponent mergeColor(final Component that) {
        return new TranslatableComponent(this.children, that.color(), this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.key, this.args);
    }
    
    @Override
    public TranslatableComponent mergeDecorations(final Component that) {
        final TextDecoration.State obfuscated = (that.decoration(TextDecoration.OBFUSCATED) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.OBFUSCATED) : this.obfuscated;
        final TextDecoration.State bold = (that.decoration(TextDecoration.BOLD) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.BOLD) : this.bold;
        final TextDecoration.State strikethrough = (that.decoration(TextDecoration.STRIKETHROUGH) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.STRIKETHROUGH) : this.strikethrough;
        final TextDecoration.State underlined = (that.decoration(TextDecoration.UNDERLINE) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.UNDERLINE) : this.underlined;
        final TextDecoration.State italic = (that.decoration(TextDecoration.ITALIC) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.ITALIC) : this.italic;
        return new TranslatableComponent(this.children, this.color, obfuscated, bold, strikethrough, underlined, italic, this.clickEvent, this.hoverEvent, this.insertion, this.key, this.args);
    }
    
    @Override
    public TranslatableComponent mergeEvents(final Component that) {
        return new TranslatableComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, that.clickEvent(), that.hoverEvent(), this.insertion, this.key, this.args);
    }
    
    @Override
    public TranslatableComponent resetStyle() {
        return new TranslatableComponent(this.children, null, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, null, null, null, this.key, this.args);
    }
    
    @Override
    public TranslatableComponent copy() {
        return new TranslatableComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.key, this.args);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof TranslatableComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final TranslatableComponent that = (TranslatableComponent)other;
        return Objects.equal((Object)this.key, (Object)that.key) && Objects.equal((Object)this.args, (Object)that.args);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { super.hashCode(), this.key, this.args });
    }
    
    @Override
    protected void populateToString(final Objects.ToStringHelper builder) {
        builder.add("key", (Object)this.key).add("args", (Object)this.args);
    }
    
    @Override
    public Builder toBuilder() {
        return new Builder(this);
    }
    
    public static class Builder extends AbstractBuilder<TranslatableComponent, Builder>
    {
        private String key;
        private List<Component> args;
        
        Builder() {
            this.args = Component.EMPTY_COMPONENT_LIST;
        }
        
        Builder(final TranslatableComponent component) {
            super(component);
            this.args = Component.EMPTY_COMPONENT_LIST;
            this.key = component.key();
            this.args = component.args();
        }
        
        public Builder key(final String key) {
            this.key = key;
            return this;
        }
        
        public Builder args(final Component... args) {
            return this.args(Arrays.asList(args));
        }
        
        public Builder args(final List<Component> args) {
            this.args = args;
            return this;
        }
        
        @Override
        public TranslatableComponent build() {
            Preconditions.checkState(this.key != null, (Object)"key must be set");
            return new TranslatableComponent(this);
        }
    }
}
