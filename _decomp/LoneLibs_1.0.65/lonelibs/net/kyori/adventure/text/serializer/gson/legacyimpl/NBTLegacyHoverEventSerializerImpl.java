// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.serializer.gson.legacyimpl;

import lonelibs.net.kyori.adventure.text.serializer.json.legacyimpl.NBTLegacyHoverEventSerializer;
import lonelibs.net.kyori.adventure.util.Codec;
import java.io.IOException;
import lonelibs.net.kyori.adventure.text.event.HoverEvent;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.text.Component;
import lonelibs.net.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer;

@Deprecated
final class NBTLegacyHoverEventSerializerImpl implements LegacyHoverEventSerializer
{
    static final NBTLegacyHoverEventSerializerImpl INSTANCE;
    static final lonelibs.net.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer NEW_INSTANCE;
    
    private NBTLegacyHoverEventSerializerImpl() {
    }
    
    @Override
    public HoverEvent.ShowItem deserializeShowItem(@NotNull final Component input) throws IOException {
        return NBTLegacyHoverEventSerializerImpl.NEW_INSTANCE.deserializeShowItem(input);
    }
    
    @Override
    public HoverEvent.ShowEntity deserializeShowEntity(@NotNull final Component input, final Codec.Decoder<Component, String, ? extends RuntimeException> componentCodec) throws IOException {
        return NBTLegacyHoverEventSerializerImpl.NEW_INSTANCE.deserializeShowEntity(input, componentCodec);
    }
    
    @NotNull
    @Override
    public Component serializeShowItem(final HoverEvent.ShowItem input) throws IOException {
        return NBTLegacyHoverEventSerializerImpl.NEW_INSTANCE.serializeShowItem(input);
    }
    
    @NotNull
    @Override
    public Component serializeShowEntity(final HoverEvent.ShowEntity input, final Codec.Encoder<Component, String, ? extends RuntimeException> componentCodec) throws IOException {
        return NBTLegacyHoverEventSerializerImpl.NEW_INSTANCE.serializeShowEntity(input, componentCodec);
    }
    
    static {
        INSTANCE = new NBTLegacyHoverEventSerializerImpl();
        NEW_INSTANCE = NBTLegacyHoverEventSerializer.get();
    }
}
