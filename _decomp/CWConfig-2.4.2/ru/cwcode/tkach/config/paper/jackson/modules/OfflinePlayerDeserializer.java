// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import org.bukkit.Bukkit;
import java.util.UUID;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import org.bukkit.OfflinePlayer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;

public class OfflinePlayerDeserializer extends JsonDeserializer<OfflinePlayer>
{
    @Override
    public OfflinePlayer deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        return Bukkit.getOfflinePlayer(UUID.fromString(p.getValueAsString()));
    }
}
