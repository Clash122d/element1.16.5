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

public class ScoreComponent extends AbstractBuildableComponent<ScoreComponent, Builder>
{
    private final String name;
    private final String objective;
    private final String value;
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static Builder builder(final String name, final String objective) {
        return new Builder().name(name).objective(objective);
    }
    
    public static ScoreComponent of(final String name, final String objective) {
        return of(name, objective, null);
    }
    
    public static ScoreComponent of(final String name, final String objective, final String value) {
        return builder().name(name).objective(objective).value(value).build();
    }
    
    protected ScoreComponent(final Builder builder) {
        super(builder);
        this.name = builder.name;
        this.objective = builder.objective;
        this.value = builder.value;
    }
    
    protected ScoreComponent(final List<Component> children, final TextColor color, final TextDecoration.State obfuscated, final TextDecoration.State bold, final TextDecoration.State strikethrough, final TextDecoration.State underlined, final TextDecoration.State italic, final ClickEvent clickEvent, final HoverEvent hoverEvent, final String insertion, final String name, final String objective, final String value) {
        super(children, color, obfuscated, bold, strikethrough, underlined, italic, clickEvent, hoverEvent, insertion);
        this.name = name;
        this.objective = objective;
        this.value = value;
    }
    
    public String name() {
        return this.name;
    }
    
    public ScoreComponent name(final String name) {
        return new ScoreComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, (String)Preconditions.checkNotNull((Object)name, (Object)"name"), this.objective, this.value);
    }
    
    public String objective() {
        return this.objective;
    }
    
    public ScoreComponent objective(final String objective) {
        return new ScoreComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.name, (String)Preconditions.checkNotNull((Object)objective, (Object)"objective"), this.value);
    }
    
    public String value() {
        return this.value;
    }
    
    public ScoreComponent content(final String value) {
        return new ScoreComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.name, this.objective, value);
    }
    
    @Override
    public ScoreComponent append(final Component component) {
        this.detectCycle(component);
        final List<Component> children = new ArrayList<Component>(this.children.size() + 1);
        children.addAll(this.children);
        children.add(component);
        return new ScoreComponent(children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.name, this.objective, this.value);
    }
    
    @Override
    public ScoreComponent color(final TextColor color) {
        return new ScoreComponent(this.children, color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.name, this.objective, this.value);
    }
    
    @Override
    public ScoreComponent decoration(final TextDecoration decoration, final boolean flag) {
        return (ScoreComponent)super.decoration(decoration, flag);
    }
    
    @Override
    public ScoreComponent decoration(final TextDecoration decoration, final TextDecoration.State state) {
        switch (decoration) {
            case BOLD: {
                return new ScoreComponent(this.children, this.color, this.obfuscated, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.name, this.objective, this.value);
            }
            case ITALIC: {
                return new ScoreComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.clickEvent, this.hoverEvent, this.insertion, this.name, this.objective, this.value);
            }
            case UNDERLINE: {
                return new ScoreComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.name, this.objective, this.value);
            }
            case STRIKETHROUGH: {
                return new ScoreComponent(this.children, this.color, this.obfuscated, this.bold, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.name, this.objective, this.value);
            }
            case OBFUSCATED: {
                return new ScoreComponent(this.children, this.color, (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag"), this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.name, this.objective, this.value);
            }
            default: {
                throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
            }
        }
    }
    
    @Override
    public ScoreComponent clickEvent(final ClickEvent event) {
        return new ScoreComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, event, this.hoverEvent, this.insertion, this.name, this.objective, this.value);
    }
    
    @Override
    public ScoreComponent hoverEvent(final HoverEvent event) {
        if (event != null) {
            this.detectCycle(event.value());
        }
        return new ScoreComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, event, this.insertion, this.name, this.objective, this.value);
    }
    
    @Override
    public ScoreComponent insertion(final String insertion) {
        return new ScoreComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, insertion, this.name, this.objective, this.value);
    }
    
    @Override
    public ScoreComponent mergeStyle(final Component that) {
        return new ScoreComponent(this.children, that.color(), that.decoration(TextDecoration.OBFUSCATED), that.decoration(TextDecoration.BOLD), that.decoration(TextDecoration.STRIKETHROUGH), that.decoration(TextDecoration.UNDERLINE), that.decoration(TextDecoration.ITALIC), that.clickEvent(), that.hoverEvent(), that.insertion(), this.name, this.objective, this.value);
    }
    
    @Override
    public ScoreComponent mergeColor(final Component that) {
        return new ScoreComponent(this.children, that.color(), this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.name, this.objective, this.value);
    }
    
    @Override
    public ScoreComponent mergeDecorations(final Component that) {
        final TextDecoration.State obfuscated = (that.decoration(TextDecoration.OBFUSCATED) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.OBFUSCATED) : this.obfuscated;
        final TextDecoration.State bold = (that.decoration(TextDecoration.BOLD) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.BOLD) : this.bold;
        final TextDecoration.State strikethrough = (that.decoration(TextDecoration.STRIKETHROUGH) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.STRIKETHROUGH) : this.strikethrough;
        final TextDecoration.State underlined = (that.decoration(TextDecoration.UNDERLINE) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.UNDERLINE) : this.underlined;
        final TextDecoration.State italic = (that.decoration(TextDecoration.ITALIC) != TextDecoration.State.NOT_SET) ? that.decoration(TextDecoration.ITALIC) : this.italic;
        return new ScoreComponent(this.children, this.color, obfuscated, bold, strikethrough, underlined, italic, this.clickEvent, this.hoverEvent, this.insertion, this.name, this.objective, this.value);
    }
    
    @Override
    public ScoreComponent mergeEvents(final Component that) {
        return new ScoreComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, that.clickEvent(), that.hoverEvent(), this.insertion, this.name, this.objective, this.value);
    }
    
    @Override
    public ScoreComponent resetStyle() {
        return new ScoreComponent(this.children, null, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, null, null, null, this.name, this.objective, this.value);
    }
    
    @Override
    public ScoreComponent copy() {
        return new ScoreComponent(this.children, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.name, this.objective, this.value);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof ScoreComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final ScoreComponent that = (ScoreComponent)other;
        return Objects.equal((Object)this.name, (Object)that.name) && Objects.equal((Object)this.objective, (Object)that.objective) && Objects.equal((Object)this.value, (Object)that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { super.hashCode(), this.name, this.objective, this.value });
    }
    
    @Override
    protected void populateToString(final Objects.ToStringHelper builder) {
        builder.add("name", (Object)this.name).add("objective", (Object)this.objective).add("value", (Object)this.value);
    }
    
    @Override
    public Builder toBuilder() {
        return new Builder(this);
    }
    
    public static class Builder extends AbstractBuilder<ScoreComponent, Builder>
    {
        private String name;
        private String objective;
        private String value;
        
        Builder() {
        }
        
        Builder(final ScoreComponent component) {
            super(component);
            this.name = component.name();
            this.objective = component.objective();
            this.value = component.value();
        }
        
        public Builder name(final String name) {
            this.name = name;
            return this;
        }
        
        public Builder objective(final String objective) {
            this.objective = objective;
            return this;
        }
        
        public Builder value(final String value) {
            this.value = value;
            return this;
        }
        
        @Override
        public ScoreComponent build() {
            Preconditions.checkState(this.name != null, (Object)"name must be set");
            Preconditions.checkState(this.objective != null, (Object)"objective must be set");
            return new ScoreComponent(this);
        }
    }
}
