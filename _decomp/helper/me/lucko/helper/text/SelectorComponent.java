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
import me.lucko.helper.text.format.TextDecoration;
import me.lucko.helper.text.format.TextColor;
import java.util.List;

public class SelectorComponent extends AbstractBuildableComponent<SelectorComponent, Builder>
{
    private final String pattern;
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static Builder builder(final String pattern) {
        return new Builder().pattern(pattern);
    }
    
    public static SelectorComponent of(final String pattern) {
        return builder(pattern).build();
    }
    
    protected SelectorComponent(final Builder builder) {
        super(builder);
        this.pattern = builder.pattern;
    }
    
    protected SelectorComponent(final List<Component> children, final TextColor color, final TextDecoration.State obfuscated, final TextDecoration.State bold, final TextDecoration.State strikethrough, final TextDecoration.State underlined, final TextDecoration.State italic, final ClickEvent clickEvent, final HoverEvent hoverEvent, final String insertion, final String pattern) {
        super(children, color, obfuscated, bold, strikethrough, underlined, italic, clickEvent, hoverEvent, insertion);
        this.pattern = pattern;
    }
    
    public String pattern() {
        return this.pattern;
    }
    
    public SelectorComponent pattern(final String pattern) {
        return new SelectorComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, (String)Preconditions.checkNotNull((Object)pattern, (Object)"pattern"));
    }
    
    @Override
    public SelectorComponent append(final Component component) {
        this.detectCycle(component);
        final List<Component> children = new ArrayList<Component>(this.children.size() + 1);
        children.addAll(this.children);
        children.add(component);
        return new SelectorComponent(children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.pattern);
    }
    
    @Override
    public SelectorComponent color(final TextColor color) {
        return new SelectorComponent(this.children, color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.pattern);
    }
    
    @Override
    public SelectorComponent decoration(final TextDecoration decoration, final boolean flag) {
        return (SelectorComponent)super.decoration(decoration, flag);
    }
    
    @Override
    public SelectorComponent decoration(final TextDecoration decoration, final TextDecoration.State state) {
        switch (decoration) {
            case BOLD: {
                return new SelectorComponent(this.children, this.color, this.obfuscated, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.pattern);
            }
            case ITALIC: {
                return new SelectorComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.clickEvent, this.hoverEvent, this.insertion, this.pattern);
            }
            case UNDERLINE: {
                return new SelectorComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.pattern);
            }
            case STRIKETHROUGH: {
                return new SelectorComponent(this.children, this.color, this.obfuscated, this.bold, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.pattern);
            }
            case OBFUSCATED: {
                return new SelectorComponent(this.children, this.color, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.pattern);
            }
            default: {
                throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
            }
        }
    }
    
    @Override
    public SelectorComponent clickEvent(final ClickEvent event) {
        return new SelectorComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, event, this.hoverEvent, this.insertion, this.pattern);
    }
    
    @Override
    public SelectorComponent hoverEvent(final HoverEvent event) {
        if (event != null) {
            this.detectCycle(event.value());
        }
        return new SelectorComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, event, this.insertion, this.pattern);
    }
    
    @Override
    public SelectorComponent insertion(final String insertion) {
        return new SelectorComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, insertion, this.pattern);
    }
    
    @Override
    public SelectorComponent mergeStyle(final Component that) {
        return new SelectorComponent(this.children, that.color(), that.decoration(TextDecoration.OBFUSCATED), that.decoration(TextDecoration.BOLD), that.decoration(TextDecoration.STRIKETHROUGH), that.decoration(TextDecoration.UNDERLINE), that.decoration(TextDecoration.ITALIC), that.clickEvent(), that.hoverEvent(), that.insertion(), this.pattern);
    }
    
    @Override
    public SelectorComponent mergeColor(final Component that) {
        return new SelectorComponent(this.children, that.color(), this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.pattern);
    }
    
    @Override
    public SelectorComponent mergeDecorations(final Component that) {
        final TextDecoration.State obfuscated = (that.decoration(TextDecoration.OBFUSCATED) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.OBFUSCATED) : this.obfuscated;
        final TextDecoration.State bold = (that.decoration(TextDecoration.BOLD) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.BOLD) : this.bold;
        final TextDecoration.State strikethrough = (that.decoration(TextDecoration.STRIKETHROUGH) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.STRIKETHROUGH) : this.strikethrough;
        final TextDecoration.State underlined = (that.decoration(TextDecoration.UNDERLINE) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.UNDERLINE) : this.underlined;
        final TextDecoration.State italic = (that.decoration(TextDecoration.ITALIC) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.ITALIC) : this.italic;
        return new SelectorComponent(this.children, this.color, obfuscated, bold, strikethrough, underlined, italic, this.clickEvent, this.hoverEvent, this.insertion, this.pattern);
    }
    
    @Override
    public SelectorComponent mergeEvents(final Component that) {
        return new SelectorComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, that.clickEvent(), that.hoverEvent(), this.insertion, this.pattern);
    }
    
    @Override
    public SelectorComponent resetStyle() {
        return new SelectorComponent(this.children, null, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, null, null, null, this.pattern);
    }
    
    @Override
    public SelectorComponent copy() {
        return new SelectorComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.pattern);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof SelectorComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final SelectorComponent that = (SelectorComponent)other;
        return Objects.equal((Object)this.pattern, (Object)that.pattern);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { super.hashCode(), this.pattern });
    }
    
    @Override
    protected void populateToString(final Objects.ToStringHelper builder) {
        builder.add("pattern", (Object)this.pattern);
    }
    
    @Override
    public Builder toBuilder() {
        return new Builder(this);
    }
    
    public static class Builder extends AbstractBuilder<SelectorComponent, Builder>
    {
        private String pattern;
        
        Builder() {
        }
        
        Builder(final SelectorComponent component) {
            super(component);
            this.pattern = component.pattern();
        }
        
        public Builder pattern(final String pattern) {
            this.pattern = pattern;
            return this;
        }
        
        @Override
        public SelectorComponent build() {
            Preconditions.checkState(this.pattern != null, (Object)"pattern must be set");
            return new SelectorComponent(this);
        }
    }
}
