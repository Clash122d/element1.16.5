// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.json;

import org.jetbrains.annotations.Nullable;
import java.util.function.Supplier;
import org.jetbrains.annotations.ApiStatus;
import com.extendedclip.deluxemenus.libs.adventure.adventure.util.PlatformAPI;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.ComponentSerializer;

public interface JSONComponentSerializer extends ComponentSerializer<Component, Component, String>
{
    @NotNull
    default JSONComponentSerializer json() {
        return JSONComponentSerializerAccessor.Instances.INSTANCE;
    }
    
    default Builder builder() {
        return JSONComponentSerializerAccessor.Instances.BUILDER_SUPPLIER.get();
    }
    
    @PlatformAPI
    @ApiStatus.Internal
    public interface Provider
    {
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        JSONComponentSerializer instance();
        
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        Supplier<Builder> builder();
    }
    
    public interface Builder
    {
        @NotNull
        Builder downsampleColors();
        
        @NotNull
        Builder legacyHoverEventSerializer(@Nullable final LegacyHoverEventSerializer serializer);
        
        @NotNull
        Builder emitLegacyHoverEvent();
        
        JSONComponentSerializer build();
    }
}
