// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.serializer.legacy;

import java.util.Objects;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.serializer.ComponentSerializer;

public interface LegacyComponentSerializer extends ComponentSerializer<Component, TextComponent, String>
{
    @Deprecated
    public static final LegacyComponentSerializer INSTANCE = LegacyComponentSerializerImpl.INSTANCE;
    public static final char CHARACTER = '§';
    
    default LegacyComponentSerializer legacy() {
        return LegacyComponentSerializerImpl.INSTANCE;
    }
    
    default LegacyComponentSerializer legacyLinking() {
        return LinkingLegacyComponentSerializer.NO_STYLE;
    }
    
    default LegacyComponentSerializer legacyLinking(final Style style) {
        return new LinkingLegacyComponentSerializer(Objects.requireNonNull(style));
    }
    
    default TextComponent deserialize(final String input) {
        return this.deserialize(input, '§');
    }
    
    TextComponent deserialize(final String input, final char character);
    
    default String serialize(final Component component) {
        return this.serialize(component, '§');
    }
    
    String serialize(final Component component, final char character);
}
