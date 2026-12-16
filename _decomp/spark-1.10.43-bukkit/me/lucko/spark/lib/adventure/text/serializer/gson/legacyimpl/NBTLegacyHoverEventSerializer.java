// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.text.serializer.gson.legacyimpl;

import org.jetbrains.annotations.NotNull;
import me.lucko.spark.lib.adventure.text.serializer.gson.LegacyHoverEventSerializer;

public interface NBTLegacyHoverEventSerializer extends LegacyHoverEventSerializer
{
    @NotNull
    default LegacyHoverEventSerializer get() {
        return NBTLegacyHoverEventSerializerImpl.INSTANCE;
    }
}
