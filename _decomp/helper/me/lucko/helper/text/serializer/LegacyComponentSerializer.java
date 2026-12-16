// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.serializer;

import com.google.common.annotations.VisibleForTesting;
import me.lucko.helper.text.TextComponent;
import me.lucko.helper.text.Component;

@Deprecated
public interface LegacyComponentSerializer extends ComponentSerializer<Component, TextComponent, String>
{
    @Deprecated
    @VisibleForTesting
    public static final char CHARACTER = '§';
    
    @Deprecated
    default TextComponent deserialize(final String input) {
        return this.deserialize(input, '§');
    }
    
    @Deprecated
    TextComponent deserialize(final String input, final char character);
    
    @Deprecated
    default String serialize(final Component component) {
        return this.serialize(component, '§');
    }
    
    @Deprecated
    String serialize(final Component component, final char character);
}
