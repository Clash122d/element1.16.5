// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.modern.placeholders;

import net.kyori.adventure.text.minimessage.tag.Tag;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.locale.placeholders.UnparsedString;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.cwcode.tkach.locale.placeholders.PlaceholderType;

public class UnparsedStringPlaceholderType implements PlaceholderType<TagResolver>
{
    @Override
    public boolean isSupports(final Object value) {
        return value instanceof UnparsedString;
    }
    
    @Override
    public TagResolver convert(final String key, final Object value) {
        return (TagResolver)TagResolver.resolver(key.toLowerCase(), Tag.selfClosingInserting((Component)Component.text(((UnparsedString)value).getString())));
    }
}
