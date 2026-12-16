// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage;

import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.serializer.ComponentSerializer;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.Component;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.serializer.ansi.ANSIComponentSerializer;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;

public class JsonComponentToANSI
{
    public static String convert(final String json) {
        final Component component = ((ComponentSerializer<I, Component, String>)GsonComponentSerializer.gson()).deserialize(json);
        return ANSIComponentSerializer.ansi().serialize(component);
    }
    
    public static String buildAndConvert(final String legacy) {
        return ANSIComponentSerializer.ansi().serialize(LegacyAndMiniMessageConverter.convertToComponent(legacy));
    }
}
