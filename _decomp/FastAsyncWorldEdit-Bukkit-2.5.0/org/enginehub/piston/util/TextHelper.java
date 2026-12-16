// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.util;

import com.sk89q.worldedit.util.formatting.text.KeybindComponent;
import java.util.Iterator;
import java.util.List;
import com.google.common.base.Joiner;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import org.enginehub.piston.config.ConfigRenderer;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.config.ConfigHolder;
import com.sk89q.worldedit.util.formatting.text.serializer.plain.PlainComponentSerializer;

public class TextHelper
{
    private static final PlainComponentSerializer PLAIN_COMPONENT_SERIALIZER;
    private static final ConfigHolder CONFIG;
    
    public static String reduceToText(final Component component) {
        final StringBuilder text = new StringBuilder();
        appendTextTo(text, ConfigRenderer.getInstance().render(component, TextHelper.CONFIG));
        return text.toString();
    }
    
    private static void appendTextTo(final StringBuilder builder, final Component component) {
        TextHelper.PLAIN_COMPONENT_SERIALIZER.serialize(builder, component);
    }
    
    private static void appendTranslatableTo(final StringBuilder builder, final TranslatableComponent component) {
        builder.append(component.key());
        final List<Component> args = component.args();
        if (args.size() > 0) {
            builder.append('[');
            final Iterator<Component> parts = args.iterator();
            while (parts.hasNext()) {
                appendTextTo(builder, parts.next());
                while (parts.hasNext()) {
                    builder.append(", ");
                    appendTextTo(builder, parts.next());
                }
            }
            Joiner.on(", ").appendTo(builder, (Iterable)args);
            builder.append(']');
        }
    }
    
    private TextHelper() {
    }
    
    static {
        PLAIN_COMPONENT_SERIALIZER = new PlainComponentSerializer(KeybindComponent::keybind, translatableComponent -> {
            final StringBuilder builder = new StringBuilder();
            appendTranslatableTo(builder, translatableComponent);
            return builder.toString();
        });
        CONFIG = ConfigHolder.create();
    }
}
