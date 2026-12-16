// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.serializer.legacy;

import me.lucko.helper.text3.TextComponent;

final class LegacyComponentSerializerImpl extends AbstractLegacyComponentSerializer
{
    static final LegacyComponentSerializer INSTANCE;
    
    @Override
    protected TextComponent finish(final TextComponent component) {
        return component;
    }
    
    static {
        INSTANCE = new LegacyComponentSerializerImpl();
    }
}
