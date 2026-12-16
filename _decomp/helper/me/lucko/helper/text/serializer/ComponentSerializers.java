// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.serializer;

import me.lucko.helper.text.Component;

public final class ComponentSerializers
{
    public static final ComponentSerializer<Component, Component, String> JSON;
    @Deprecated
    public static final LegacyComponentSerializer LEGACY;
    @Deprecated
    public static final PlainComponentSerializer PLAIN;
    
    private ComponentSerializers() {
    }
    
    static {
        JSON = new GsonComponentSerializer();
        LEGACY = new LegacyComponentSerializerImpl();
        PLAIN = new PlainComponentSerializer();
    }
}
