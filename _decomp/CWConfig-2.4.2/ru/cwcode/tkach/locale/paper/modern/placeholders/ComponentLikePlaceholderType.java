// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.modern.placeholders;

import net.kyori.adventure.text.minimessage.tag.Tag;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.cwcode.tkach.locale.placeholders.PlaceholderType;

public class ComponentLikePlaceholderType implements PlaceholderType<TagResolver>
{
    @Override
    public boolean isSupports(final Object value) {
        return value instanceof ComponentLike;
    }
    
    @Override
    public TagResolver convert(final String key, final Object value) {
        return (TagResolver)TagResolver.resolver(key.toLowerCase(), Tag.inserting((ComponentLike)value));
    }
}
