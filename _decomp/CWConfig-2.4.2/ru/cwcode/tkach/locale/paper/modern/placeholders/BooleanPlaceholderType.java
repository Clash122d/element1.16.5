// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.modern.placeholders;

import net.kyori.adventure.text.minimessage.tag.resolver.Formatter;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.cwcode.tkach.locale.placeholders.PlaceholderType;

public class BooleanPlaceholderType implements PlaceholderType<TagResolver>
{
    @Override
    public boolean isSupports(final Object value) {
        return value instanceof Boolean;
    }
    
    @Override
    public TagResolver convert(final String key, final Object value) {
        return Formatter.booleanChoice(key.toLowerCase(), (boolean)value);
    }
}
