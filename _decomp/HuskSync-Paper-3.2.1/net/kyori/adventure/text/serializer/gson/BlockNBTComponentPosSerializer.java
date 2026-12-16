// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.gson;

import net.william278.husksync.libraries.gson.stream.JsonWriter;
import java.io.IOException;
import net.william278.husksync.libraries.gson.JsonParseException;
import net.william278.husksync.libraries.gson.stream.JsonReader;
import net.kyori.adventure.text.BlockNBTComponent;
import net.william278.husksync.libraries.gson.TypeAdapter;

final class BlockNBTComponentPosSerializer extends TypeAdapter<BlockNBTComponent.Pos>
{
    static final TypeAdapter<BlockNBTComponent.Pos> INSTANCE;
    
    private BlockNBTComponentPosSerializer() {
    }
    
    @Override
    public BlockNBTComponent.Pos read(final JsonReader in) throws IOException {
        final String string = in.nextString();
        try {
            return BlockNBTComponent.Pos.fromString(string);
        }
        catch (final IllegalArgumentException ex) {
            throw new JsonParseException("Don't know how to turn " + string + " into a Position");
        }
    }
    
    @Override
    public void write(final JsonWriter out, final BlockNBTComponent.Pos value) throws IOException {
        out.value(value.asString());
    }
    
    static {
        INSTANCE = new BlockNBTComponentPosSerializer().nullSafe();
    }
}
