// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.serializer.ansi;

import java.util.function.Consumer;
import org.jetbrains.annotations.ApiStatus;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.util.PlatformAPI;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.flattener.ComponentFlattener;
import org.by1337.blib.minimessage.libs.net.kyori.ansi.ColorLevel;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.builder.AbstractBuilder;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.Component;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.serializer.ComponentEncoder;

public interface ANSIComponentSerializer extends ComponentEncoder<Component, String>
{
    @NotNull
    default ANSIComponentSerializer ansi() {
        return ANSIComponentSerializerImpl.Instances.INSTANCE;
    }
    
    default Builder builder() {
        return new ANSIComponentSerializerImpl.BuilderImpl();
    }
    
    public interface Builder extends AbstractBuilder<ANSIComponentSerializer>
    {
        @NotNull
        Builder colorLevel(@NotNull final ColorLevel colorLevel);
        
        @NotNull
        Builder flattener(@NotNull final ComponentFlattener componentFlattener);
        
        @NotNull
        ANSIComponentSerializer build();
    }
    
    @PlatformAPI
    @ApiStatus.Internal
    public interface Provider
    {
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        ANSIComponentSerializer ansi();
        
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        Consumer<Builder> builder();
    }
}
