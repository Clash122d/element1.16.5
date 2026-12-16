// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage;

import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.serializer.ComponentSerializer;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.MiniMessage;
import org.by1337.blib.text.LegacyFormattingConvertor;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.Component;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;

public class LegacyAndMiniMessageConverter
{
    public static String convertToGson(final String legacy) {
        return ((ComponentSerializer<Component, O, String>)GsonComponentSerializer.gson()).serialize(convertToComponent(legacy));
    }
    
    static Component convertToComponent(final String legacy) {
        final String str = LegacyFormattingConvertor.convert(legacy);
        return ((ComponentSerializer<I, Component, String>)MiniMessage.miniMessage()).deserialize(str);
    }
}
