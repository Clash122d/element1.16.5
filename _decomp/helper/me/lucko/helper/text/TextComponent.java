// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text;

import com.google.common.base.Objects;
import java.util.Collection;
import java.util.ArrayList;
import com.google.common.base.Preconditions;
import me.lucko.helper.text.event.HoverEvent;
import me.lucko.helper.text.event.ClickEvent;
import java.util.List;
import java.util.function.Consumer;
import me.lucko.helper.text.format.TextDecoration;
import java.util.Set;
import java.util.Collections;
import me.lucko.helper.text.format.TextColor;

public class TextComponent extends AbstractBuildableComponent<TextComponent, Builder>
{
    private final String content;
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static Builder builder(final String content) {
        return new Builder().content(content);
    }
    
    public static TextComponent of(final String content) {
        return builder(content).build();
    }
    
    public static TextComponent of(final String content, final TextColor color) {
        return of(content, color, Collections.emptySet());
    }
    
    public static TextComponent of(final String content, final TextColor color, final Set<TextDecoration> decorations) {
        return ((BuildableComponent.Builder<C, Builder>)((AbstractBuilder<C, Builder>)builder(content)).color(color)).decorations(decorations, true).build();
    }
    
    public static TextComponent make(final Consumer<Builder> consumer) {
        final Builder builder = builder();
        consumer.accept(builder);
        return builder.build();
    }
    
    public static TextComponent make(final String content, final Consumer<Builder> consumer) {
        final Builder builder = builder(content);
        consumer.accept(builder);
        return builder.build();
    }
    
    protected TextComponent(final Builder builder) {
        super(builder);
        this.content = builder.content;
    }
    
    protected TextComponent(final List<Component> children, final TextColor color, final TextDecoration.State obfuscated, final TextDecoration.State bold, final TextDecoration.State strikethrough, final TextDecoration.State underlined, final TextDecoration.State italic, final ClickEvent clickEvent, final HoverEvent hoverEvent, final String insertion, final String content) {
        super(children, color, obfuscated, bold, strikethrough, underlined, italic, clickEvent, hoverEvent, insertion);
        this.content = content;
    }
    
    public String content() {
        return this.content;
    }
    
    public TextComponent content(final String content) {
        return new TextComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, (String)Preconditions.checkNotNull((Object)content, (Object)"content"));
    }
    
    @Override
    public TextComponent append(final Component component) {
        this.detectCycle(component);
        final List<Component> children = new ArrayList<Component>(this.children.size() + 1);
        children.addAll(this.children);
        children.add(component);
        return new TextComponent(children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.content);
    }
    
    @Override
    public TextComponent color(final TextColor color) {
        return new TextComponent(this.children, color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.content);
    }
    
    @Override
    public TextComponent decoration(final TextDecoration decoration, final boolean flag) {
        return (TextComponent)super.decoration(decoration, flag);
    }
    
    @Override
    public TextComponent decoration(final TextDecoration decoration, final TextDecoration.State state) {
        switch (decoration) {
            case BOLD: {
                return new TextComponent(this.children, this.color, this.obfuscated, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.content);
            }
            case ITALIC: {
                return new TextComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.clickEvent, this.hoverEvent, this.insertion, this.content);
            }
            case UNDERLINE: {
                return new TextComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.content);
            }
            case STRIKETHROUGH: {
                return new TextComponent(this.children, this.color, this.obfuscated, this.bold, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.content);
            }
            case OBFUSCATED: {
                return new TextComponent(this.children, this.color, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.content);
            }
            default: {
                throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
            }
        }
    }
    
    @Override
    public TextComponent clickEvent(final ClickEvent event) {
        return new TextComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, event, this.hoverEvent, this.insertion, this.content);
    }
    
    @Override
    public TextComponent hoverEvent(final HoverEvent event) {
        if (event != null) {
            this.detectCycle(event.value());
        }
        return new TextComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, event, this.insertion, this.content);
    }
    
    @Override
    public TextComponent insertion(final String insertion) {
        return new TextComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, insertion, this.content);
    }
    
    @Override
    public TextComponent mergeStyle(final Component that) {
        return new TextComponent(this.children, that.color(), that.decoration(TextDecoration.OBFUSCATED), that.decoration(TextDecoration.BOLD), that.decoration(TextDecoration.STRIKETHROUGH), that.decoration(TextDecoration.UNDERLINE), that.decoration(TextDecoration.ITALIC), that.clickEvent(), that.hoverEvent(), that.insertion(), this.content);
    }
    
    @Override
    public TextComponent mergeColor(final Component that) {
        return new TextComponent(this.children, that.color(), this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.content);
    }
    
    @Override
    public TextComponent mergeDecorations(final Component that) {
        final TextDecoration.State obfuscated = (that.decoration(TextDecoration.OBFUSCATED) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.OBFUSCATED) : this.obfuscated;
        final TextDecoration.State bold = (that.decoration(TextDecoration.BOLD) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.BOLD) : this.bold;
        final TextDecoration.State strikethrough = (that.decoration(TextDecoration.STRIKETHROUGH) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.STRIKETHROUGH) : this.strikethrough;
        final TextDecoration.State underlined = (that.decoration(TextDecoration.UNDERLINE) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.UNDERLINE) : this.underlined;
        final TextDecoration.State italic = (that.decoration(TextDecoration.ITALIC) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.ITALIC) : this.italic;
        return new TextComponent(this.children, this.color, obfuscated, bold, strikethrough, underlined, italic, this.clickEvent, this.hoverEvent, this.insertion, this.content);
    }
    
    @Override
    public TextComponent mergeEvents(final Component that) {
        return new TextComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, that.clickEvent(), that.hoverEvent(), this.insertion, this.content);
    }
    
    @Override
    public TextComponent resetStyle() {
        return new TextComponent(this.children, null, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, null, null, null, this.content);
    }
    
    @Override
    public TextComponent copy() {
        return new TextComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.content);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof TextComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final TextComponent component = (TextComponent)other;
        return Objects.equal((Object)this.content, (Object)component.content);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { super.hashCode(), this.content });
    }
    
    @Override
    protected void populateToString(final Objects.ToStringHelper builder) {
        builder.add("content", (Object)this.content);
    }
    
    @Override
    public Builder toBuilder() {
        return new Builder(this);
    }
    
    public static class Builder extends AbstractBuilder<TextComponent, Builder>
    {
        private String content;
        
        Builder() {
        }
        
        Builder(final TextComponent component) {
            super(component);
            this.content = component.content();
        }
        
        public Builder content(final String content) {
            this.content = content;
            return this;
        }
        
        @Override
        public TextComponent build() {
            Preconditions.checkState(this.content != null, (Object)"content must be set");
            return new TextComponent(this);
        }
    }
}
