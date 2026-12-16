// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.plain;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.flattener.ComponentFlattener;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TranslatableComponent;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.KeybindComponent;
import java.util.function.Function;

@Deprecated
final class PlainComponentSerializerImpl
{
    @Deprecated
    static final PlainComponentSerializer INSTANCE;
    
    private PlainComponentSerializerImpl() {
    }
    
    @Deprecated
    static PlainTextComponentSerializer createRealSerializerFromLegacyFunctions(@Nullable final Function<KeybindComponent, String> keybind, @Nullable final Function<TranslatableComponent, String> translatable) {
        if (keybind == null && translatable == null) {
            return PlainTextComponentSerializer.plainText();
        }
        final ComponentFlattener.Builder builder = ((Buildable<R, ComponentFlattener.Builder>)ComponentFlattener.basic()).toBuilder();
        if (keybind != null) {
            builder.mapper(KeybindComponent.class, keybind);
        }
        if (translatable != null) {
            builder.mapper(TranslatableComponent.class, translatable);
        }
        return PlainTextComponentSerializer.builder().flattener(builder.build()).build();
    }
    
    static {
        INSTANCE = new PlainComponentSerializer();
    }
    
    @Deprecated
    static final class BuilderImpl implements PlainComponentSerializer.Builder
    {
        private final PlainTextComponentSerializer.Builder builder;
        
        @Deprecated
        BuilderImpl() {
            this.builder = PlainTextComponentSerializer.builder();
        }
        
        @Deprecated
        BuilderImpl(final PlainComponentSerializer serializer) {
            (this.builder = PlainTextComponentSerializer.builder()).flattener(((PlainTextComponentSerializerImpl)serializer.serializer).flattener);
        }
        
        @Override
        public PlainComponentSerializer.Builder flattener(@NotNull final ComponentFlattener flattener) {
            this.builder.flattener(flattener);
            return this;
        }
        
        @NotNull
        @Override
        public PlainComponentSerializer build() {
            return new PlainComponentSerializer(this.builder.build());
        }
    }
}
