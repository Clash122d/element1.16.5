// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.json;

import com.extendedclip.deluxemenus.libs.adventure.adventure.util.Codec;
import java.io.IOException;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.event.HoverEvent;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;

public interface LegacyHoverEventSerializer
{
    HoverEvent.ShowItem deserializeShowItem(@NotNull final Component input) throws IOException;
    
    @NotNull
    Component serializeShowItem(final HoverEvent.ShowItem input) throws IOException;
    
    HoverEvent.ShowEntity deserializeShowEntity(@NotNull final Component input, final Codec.Decoder<Component, String, ? extends RuntimeException> componentDecoder) throws IOException;
    
    @NotNull
    Component serializeShowEntity(final HoverEvent.ShowEntity input, final Codec.Encoder<Component, String, ? extends RuntimeException> componentEncoder) throws IOException;
}
