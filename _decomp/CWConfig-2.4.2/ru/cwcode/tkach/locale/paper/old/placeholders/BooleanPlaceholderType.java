// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.old.placeholders;

import net.kyori.adventure.text.minimessage.Template;
import ru.cwcode.tkach.locale.placeholders.PlaceholderType;

public class BooleanPlaceholderType implements PlaceholderType<Template>
{
    @Override
    public boolean isSupports(final Object value) {
        return value instanceof Boolean;
    }
    
    @Override
    public Template convert(final String key, final Object value) {
        return Template.of(key.toLowerCase(), value.toString());
    }
}
