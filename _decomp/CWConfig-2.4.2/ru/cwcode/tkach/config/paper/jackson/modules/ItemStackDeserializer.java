// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import ru.cwcode.cwutils.items.ItemStackUtils;
import java.util.Base64;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;

public class ItemStackDeserializer extends JsonDeserializer<ItemStack>
{
    @Override
    public ItemStack deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        if (!p.hasToken(JsonToken.VALUE_STRING)) {
            return ItemStack.deserializeBytes(p.getBinaryValue());
        }
        final String str = p.getValueAsString();
        if (!str.contains("{")) {
            return ItemStack.deserializeBytes(Base64.getDecoder().decode(str));
        }
        return ItemStackUtils.fromSNBT(str);
    }
}
