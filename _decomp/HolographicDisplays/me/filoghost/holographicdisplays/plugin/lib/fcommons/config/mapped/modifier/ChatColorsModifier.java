// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.modifier;

import java.lang.annotation.Annotation;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Colors;

public class ChatColorsModifier implements FieldValueModifier<String, ChatColors>
{
    @Override
    public String transform(final ChatColors annotation, final String fieldValue) {
        return Colors.colorize(fieldValue);
    }
    
    @Override
    public Class<ChatColors> getAnnotationType() {
        return ChatColors.class;
    }
    
    @Override
    public Class<String> getFieldType() {
        return String.class;
    }
}
