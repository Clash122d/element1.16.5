// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.serializer.json;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.function.Consumer;
import net.skinsrestorer.shadow.kyori.option.OptionState;
import java.util.function.Supplier;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.shadow.kyori.adventure.util.PlatformAPI;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.skinsrestorer.shadow.kyori.adventure.text.serializer.ComponentSerializer;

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
        Builder options(@NotNull final OptionState flags);
        
        @NotNull
        Builder editOptions(@NotNull final Consumer<OptionState.Builder> optionEditor);
        
        @Deprecated
        @NotNull
        Builder downsampleColors();
        
        @NotNull
        Builder legacyHoverEventSerializer(@Nullable final LegacyHoverEventSerializer serializer);
        
        @Deprecated
        @NotNull
        Builder emitLegacyHoverEvent();
        
        @NotNull
        JSONComponentSerializer build();
    }
}
