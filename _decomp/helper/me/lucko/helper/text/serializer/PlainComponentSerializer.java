// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.serializer;

import java.util.Iterator;
import me.lucko.helper.text.SelectorComponent;
import me.lucko.helper.text.ScoreComponent;
import me.lucko.helper.text.TranslatableComponent;
import java.util.function.Function;
import me.lucko.helper.text.TextComponent;
import me.lucko.helper.text.Component;

@Deprecated
public class PlainComponentSerializer implements ComponentSerializer<Component, TextComponent, String>
{
    private final Function<TranslatableComponent, String> translatable;
    
    public PlainComponentSerializer() {
        this(component -> "");
    }
    
    public PlainComponentSerializer(final Function<TranslatableComponent, String> translatable) {
        this.translatable = translatable;
    }
    
    @Override
    public TextComponent deserialize(final String input) {
        return TextComponent.of(input);
    }
    
    @Override
    public String serialize(final Component component) {
        final StringBuilder sb = new StringBuilder();
        this.serialize(sb, component);
        return sb.toString();
    }
    
    public void serialize(final StringBuilder sb, final Component component) {
        if (component instanceof ScoreComponent) {
            sb.append(((ScoreComponent)component).value());
        }
        else if (component instanceof SelectorComponent) {
            sb.append(((SelectorComponent)component).pattern());
        }
        else if (component instanceof TextComponent) {
            sb.append(((TextComponent)component).content());
        }
        else {
            if (!(component instanceof TranslatableComponent)) {
                throw new IllegalArgumentException("Don't know how to turn " + component + " into a string");
            }
            sb.append(this.translatable.apply((TranslatableComponent)component));
        }
        for (final Component child : component.children()) {
            this.serialize(sb, child);
        }
    }
}
