// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io.legacycompat;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonParser;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.Tag;
import java.util.Map;
import com.sk89q.worldedit.internal.util.DeprecationUtil;
import com.sk89q.worldedit.world.block.BlockStateHolder;

public class SignCompatibilityHandler implements NBTCompatibilityHandler
{
    @Override
    public <B extends BlockStateHolder<B>> boolean isAffectedBlock(final B block) {
        return DeprecationUtil.isSign(block.getBlockType());
    }
    
    @Override
    public <B extends BlockStateHolder<B>> BlockStateHolder<?> updateNBT(final B block, final Map<String, Tag> values) {
        for (int i = 0; i < 4; ++i) {
            final String key = "Text" + (i + 1);
            final Tag value = values.get(key);
            if (value instanceof final StringTag stringTag) {
                final String storedString = stringTag.getValue();
                JsonElement jsonElement = null;
                if (storedString != null && storedString.startsWith("{")) {
                    try {
                        jsonElement = new JsonParser().parse(storedString);
                    }
                    catch (final JsonSyntaxException ex) {}
                }
                if (jsonElement == null) {
                    jsonElement = (JsonElement)new JsonPrimitive((storedString == null) ? "" : storedString);
                }
                if (!jsonElement.isJsonObject()) {
                    if (jsonElement.isJsonNull()) {
                        jsonElement = (JsonElement)new JsonPrimitive("");
                    }
                    final JsonObject jsonTextObject = new JsonObject();
                    jsonTextObject.add("text", jsonElement);
                    values.put("Text" + (i + 1), new StringTag(jsonTextObject.toString()));
                }
            }
        }
        return block;
    }
}
