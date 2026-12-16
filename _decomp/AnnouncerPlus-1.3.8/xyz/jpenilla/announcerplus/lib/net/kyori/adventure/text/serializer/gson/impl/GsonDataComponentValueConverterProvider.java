// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.gson.impl;

import java.util.Collections;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.gson.GsonDataComponentValue;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.DataComponentValue;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import org.jetbrains.annotations.ApiStatus;
import com.google.auto.service.AutoService;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.DataComponentValueConverterRegistry;

@AutoService({ DataComponentValueConverterRegistry.Provider.class })
@ApiStatus.Internal
public final class GsonDataComponentValueConverterProvider implements DataComponentValueConverterRegistry.Provider
{
    private static final Key ID;
    
    @NotNull
    @Override
    public Key id() {
        return GsonDataComponentValueConverterProvider.ID;
    }
    
    @NotNull
    @Override
    public Iterable<DataComponentValueConverterRegistry.Conversion<?, ?>> conversions() {
        return (Iterable<DataComponentValueConverterRegistry.Conversion<?, ?>>)Collections.singletonList(DataComponentValueConverterRegistry.Conversion.convert(DataComponentValue.Removed.class, GsonDataComponentValue.class, (k, removed) -> GsonDataComponentValue.gsonDataComponentValue((JsonElement)JsonNull.INSTANCE)));
    }
    
    static {
        ID = Key.key("adventure", "serializer/gson");
    }
}
