// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.gson.legacyimpl;

import net.william278.husksync.libraries.annotations.NotNull;
import net.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer;

public interface NBTLegacyHoverEventSerializer extends LegacyHoverEventSerializer
{
    @NotNull
    default LegacyHoverEventSerializer get() {
        return NBTLegacyHoverEventSerializerImpl.INSTANCE;
    }
}
