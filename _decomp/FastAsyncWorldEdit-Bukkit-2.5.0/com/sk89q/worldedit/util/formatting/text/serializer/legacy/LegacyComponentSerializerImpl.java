// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.serializer.legacy;

import com.sk89q.worldedit.util.formatting.text.TextComponent;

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
