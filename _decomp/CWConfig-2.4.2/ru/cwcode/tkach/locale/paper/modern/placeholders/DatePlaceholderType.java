// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.modern.placeholders;

import net.kyori.adventure.text.minimessage.tag.resolver.Formatter;
import java.time.temporal.TemporalAccessor;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.cwcode.tkach.locale.placeholders.PlaceholderType;

public class DatePlaceholderType implements PlaceholderType<TagResolver>
{
    @Override
    public boolean isSupports(final Object value) {
        return value instanceof TemporalAccessor;
    }
    
    @Override
    public TagResolver convert(final String key, final Object value) {
        return Formatter.date(key.toLowerCase(), (TemporalAccessor)value);
    }
}
