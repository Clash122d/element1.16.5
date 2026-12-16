// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules;

import java.io.IOException;
import org.bukkit.util.BlockVector;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.KeyDeserializer;

public class BlockVectorKeyDeserializer extends KeyDeserializer
{
    @Override
    public BlockVector deserializeKey(final String key, final DeserializationContext ctxt) throws IOException {
        final String[] parts = key.split(" ");
        if (parts.length != 3) {
            throw new IOException("Invalid BlockVector key: " + key);
        }
        final double x = Integer.parseInt(parts[0]);
        final double y = Integer.parseInt(parts[1]);
        final double z = Integer.parseInt(parts[2]);
        return new BlockVector(x, y, z);
    }
}
