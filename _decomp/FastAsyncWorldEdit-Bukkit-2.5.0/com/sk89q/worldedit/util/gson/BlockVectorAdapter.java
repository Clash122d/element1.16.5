// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.gson;

import com.google.gson.JsonArray;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.gson.JsonDeserializer;

public class BlockVectorAdapter implements JsonDeserializer<BlockVector3>
{
    public BlockVector3 deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        final JsonArray jsonArray = json.getAsJsonArray();
        if (jsonArray.size() != 3) {
            throw new JsonParseException("Expected array of 3 length for BlockVector3");
        }
        final double x = jsonArray.get(0).getAsInt();
        final double y = jsonArray.get(1).getAsInt();
        final double z = jsonArray.get(2).getAsInt();
        return BlockVector3.at(x, y, z);
    }
}
