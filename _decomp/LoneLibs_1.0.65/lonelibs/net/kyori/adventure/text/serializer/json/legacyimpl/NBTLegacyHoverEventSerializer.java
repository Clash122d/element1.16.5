// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.serializer.json.legacyimpl;

import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer;

public interface NBTLegacyHoverEventSerializer extends LegacyHoverEventSerializer
{
    @NotNull
    default LegacyHoverEventSerializer get() {
        return NBTLegacyHoverEventSerializerImpl.INSTANCE;
    }
}
