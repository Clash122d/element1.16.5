// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import org.bukkit.potion.PotionEffectType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;

public class PotionEffectTypeDeserializer extends JsonDeserializer<PotionEffectType>
{
    @Override
    public PotionEffectType deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        return PotionEffectType.getByName(p.getValueAsString());
    }
}
