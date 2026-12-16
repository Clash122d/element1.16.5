// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.serializer.gson.legacyimpl;

import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.org.jetbrains.annotations.ApiStatus;
import lonelibs.net.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer;

@Deprecated
@ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
public interface NBTLegacyHoverEventSerializer extends LegacyHoverEventSerializer, lonelibs.net.kyori.adventure.text.serializer.json.legacyimpl.NBTLegacyHoverEventSerializer
{
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    @NotNull
    default LegacyHoverEventSerializer get() {
        return NBTLegacyHoverEventSerializerImpl.INSTANCE;
    }
}
