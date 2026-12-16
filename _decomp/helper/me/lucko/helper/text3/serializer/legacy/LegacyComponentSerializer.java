// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.serializer.legacy;

import java.util.Objects;
import me.lucko.helper.text3.format.Style;
import me.lucko.helper.text3.TextComponent;
import me.lucko.helper.text3.Component;
import me.lucko.helper.text3.serializer.ComponentSerializer;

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
