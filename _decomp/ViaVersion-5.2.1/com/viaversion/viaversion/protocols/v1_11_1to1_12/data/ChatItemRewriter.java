// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_11_1to1_12.data;

import java.util.Iterator;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.util.SerializerVersion;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.gson.JsonElement;

public final class ChatItemRewriter
{
    public static void toClient(final JsonElement element) {
        if (element instanceof final JsonObject obj) {
            if (obj.has("hoverEvent")) {
                final JsonElement value3 = obj.get("hoverEvent");
                if (!(value3 instanceof JsonObject)) {
                    return;
                }
                final JsonObject hoverEvent = (JsonObject)value3;
                if (!hoverEvent.has("action") || !hoverEvent.has("value")) {
                    return;
                }
                final String type = hoverEvent.get("action").getAsString();
                final JsonElement value = hoverEvent.get("value");
                if (type.equals("show_item")) {
                    final CompoundTag compound = ComponentUtil.deserializeLegacyShowItem(value, SerializerVersion.V1_8);
                    hoverEvent.addProperty("value", SerializerVersion.V1_12.toSNBT(compound));
                }
            }
            else if (obj.has("extra")) {
                toClient(obj.get("extra"));
            }
            else if (obj.has("translate") && obj.has("with")) {
                toClient(obj.get("with"));
            }
        }
        else if (element instanceof final JsonArray array) {
            for (final JsonElement value2 : array) {
                toClient(value2);
            }
        }
    }
}
