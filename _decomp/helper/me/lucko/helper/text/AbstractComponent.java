// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text;

import com.google.common.base.Objects;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import me.lucko.helper.text.event.HoverEvent;
import me.lucko.helper.text.event.ClickEvent;
import me.lucko.helper.text.format.TextDecoration;
import me.lucko.helper.text.format.TextColor;
import java.util.List;

public abstract class AbstractComponent implements Component
{
    protected final List<Component> children;
    protected final TextColor color;
    protected final TextDecoration.State obfuscated;
    protected final TextDecoration.State bold;
    protected final TextDecoration.State strikethrough;
    protected final TextDecoration.State underlined;
    protected final TextDecoration.State italic;
    protected final ClickEvent clickEvent;
    protected final HoverEvent hoverEvent;
    protected final String insertion;
    
    protected AbstractComponent(final List<Component> children, final TextColor color, final TextDecoration.State obfuscated, final TextDecoration.State bold, final TextDecoration.State strikethrough, final TextDecoration.State underlined, final TextDecoration.State italic, final ClickEvent clickEvent, final HoverEvent hoverEvent, final String insertion) {
        this.children = (List<Component>)ImmutableList.copyOf((Collection)children);
        this.color = color;
        this.obfuscated = obfuscated;
        this.bold = bold;
        this.strikethrough = strikethrough;
        this.underlined = underlined;
        this.italic = italic;
        this.clickEvent = clickEvent;
        this.hoverEvent = hoverEvent;
        this.insertion = insertion;
    }
    
    @Override
    public List<Component> children() {
        return this.children;
    }
    
    @Override
    public TextColor color() {
        return this.color;
    }
    
    @Override
    public TextDecoration.State decoration(final TextDecoration decoration) {
        switch (decoration) {
            case BOLD: {
                return this.bold;
            }
            case ITALIC: {
                return this.italic;
            }
            case UNDERLINE: {
                return this.underlined;
            }
            case STRIKETHROUGH: {
                return this.strikethrough;
            }
            case OBFUSCATED: {
                return this.obfuscated;
            }
            default: {
                throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
            }
        }
    }
    
    @Override
    public ClickEvent clickEvent() {
        return this.clickEvent;
    }
    
    @Override
    public HoverEvent hoverEvent() {
        return this.hoverEvent;
    }
    
    @Override
    public String insertion() {
        return this.insertion;
    }
    
    @Override
    public boolean hasStyling() {
        return this.color != null || this.obfuscated != TextDecoration.State.NOT_SET || this.bold != TextDecoration.State.NOT_SET || this.strikethrough != TextDecoration.State.NOT_SET || this.underlined != TextDecoration.State.NOT_SET || this.italic != TextDecoration.State.NOT_SET || this.clickEvent != null || this.hoverEvent != null || this.insertion != null;
    }
    
    @Override
    public boolean equals(final Object other) {
        return this == other || (other != null && other instanceof AbstractComponent && this.equals((AbstractComponent)other));
    }
    
    protected boolean equals(final AbstractComponent that) {
        return Objects.equal((Object)this.children, (Object)that.children) && this.color == that.color && Objects.equal((Object)this.obfuscated, (Object)that.obfuscated) && Objects.equal((Object)this.bold, (Object)that.bold) && Objects.equal((Object)this.strikethrough, (Object)that.strikethrough) && Objects.equal((Object)this.underlined, (Object)that.underlined) && Objects.equal((Object)this.italic, (Object)that.italic) && Objects.equal((Object)this.clickEvent, (Object)that.clickEvent) && Objects.equal((Object)this.hoverEvent, (Object)that.hoverEvent) && Objects.equal((Object)this.insertion, (Object)that.insertion);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion });
    }
    
    @Override
    public String toString() {
        final Objects.ToStringHelper builder = Objects.toStringHelper((Object)this);
        this.populateToString(builder);
        builder.add("children", (Object)this.children).add("color", (Object)this.color).add("obfuscated", (Object)this.obfuscated).add("bold", (Object)this.bold).add("strikethrough", (Object)this.strikethrough).add("underlined", (Object)this.underlined).add("italic", (Object)this.italic).add("clickEvent", (Object)this.clickEvent).add("hoverEvent", (Object)this.hoverEvent).add("insertion", (Object)this.insertion);
        return builder.toString();
    }
    
    protected void populateToString(final Objects.ToStringHelper builder) {
    }
}
