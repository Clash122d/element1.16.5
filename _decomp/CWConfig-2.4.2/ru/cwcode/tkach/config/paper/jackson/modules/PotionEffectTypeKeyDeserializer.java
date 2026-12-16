// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules;

import java.io.IOException;
import org.bukkit.potion.PotionEffectType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.KeyDeserializer;

public class PotionEffectTypeKeyDeserializer extends KeyDeserializer
{
    @Override
    public Object deserializeKey(final String key, final DeserializationContext ctxt) throws IOException {
        return PotionEffectType.getByName(key);
    }
}
