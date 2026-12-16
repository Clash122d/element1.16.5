// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import org.bukkit.util.BlockVector;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;

public class BlockVectorDeserializer extends JsonDeserializer<BlockVector>
{
    @Override
    public BlockVector deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final String[] cords = p.getValueAsString().split(" ");
        final double x = Integer.parseInt(cords[0]);
        final double y = Integer.parseInt(cords[1]);
        final double z = Integer.parseInt(cords[2]);
        return new BlockVector(x, y, z);
    }
}
