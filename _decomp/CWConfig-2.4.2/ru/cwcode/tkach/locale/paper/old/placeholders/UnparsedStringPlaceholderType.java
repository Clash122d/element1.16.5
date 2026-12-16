// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.old.placeholders;

import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.locale.placeholders.UnparsedString;
import net.kyori.adventure.text.minimessage.Template;
import ru.cwcode.tkach.locale.placeholders.PlaceholderType;

public class UnparsedStringPlaceholderType implements PlaceholderType<Template>
{
    @Override
    public boolean isSupports(final Object value) {
        return value instanceof UnparsedString;
    }
    
    @Override
    public Template convert(final String key, final Object value) {
        return Template.of(key.toLowerCase(), Component.text(((UnparsedString)value).getString()));
    }
}
