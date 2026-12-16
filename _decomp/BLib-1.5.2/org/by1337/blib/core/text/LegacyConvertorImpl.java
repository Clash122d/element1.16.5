// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.text;

import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import org.by1337.blib.minimessage.LegacyAndMiniMessageConverter;
import net.kyori.adventure.text.Component;
import org.by1337.blib.text.LegacyConvertor;

public class LegacyConvertorImpl implements LegacyConvertor
{
    @Override
    public Component convert(final String legacy) {
        final String raw = LegacyAndMiniMessageConverter.convertToGson(legacy);
        return GsonComponentSerializer.gson().deserialize((Object)raw);
    }
}
