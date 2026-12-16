// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules;

import java.io.IOException;
import org.bukkit.Bukkit;
import java.util.UUID;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.KeyDeserializer;

public class OfflinePlayerKeyDeserializer extends KeyDeserializer
{
    @Override
    public Object deserializeKey(final String key, final DeserializationContext ctxt) throws IOException {
        return Bukkit.getOfflinePlayer(UUID.fromString(key));
    }
}
