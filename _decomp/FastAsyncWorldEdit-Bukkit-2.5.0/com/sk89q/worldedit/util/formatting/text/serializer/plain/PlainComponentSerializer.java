// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.serializer.plain;

import java.util.Iterator;
import com.sk89q.worldedit.util.formatting.text.SelectorComponent;
import com.sk89q.worldedit.util.formatting.text.ScoreComponent;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.KeybindComponent;
import java.util.function.Function;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.serializer.ComponentSerializer;

public class PlainComponentSerializer implements ComponentSerializer<Component, TextComponent, String>
{
    public static final PlainComponentSerializer INSTANCE;
    private final Function<KeybindComponent, String> keybind;
    private final Function<TranslatableComponent, String> translatable;
    
    public PlainComponentSerializer() {
        this(component -> "", component -> "");
    }
    
    public PlainComponentSerializer(final Function<KeybindComponent, String> keybind, final Function<TranslatableComponent, String> translatable) {
        this.keybind = keybind;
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
        if (component instanceof KeybindComponent) {
            sb.append(this.keybind.apply((KeybindComponent)component));
        }
        else if (component instanceof ScoreComponent) {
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
    
    static {
        INSTANCE = new PlainComponentSerializer();
    }
}
