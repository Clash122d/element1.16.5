// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.serializer.gson.impl;

import java.util.function.Supplier;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import com.google.auto.service.AutoService;
import lonelibs.org.jetbrains.annotations.ApiStatus;
import lonelibs.net.kyori.adventure.util.Services;
import lonelibs.net.kyori.adventure.text.serializer.json.JSONComponentSerializer;

@ApiStatus.Internal
@AutoService({ JSONComponentSerializer.Provider.class })
public final class JSONComponentSerializerProviderImpl implements JSONComponentSerializer.Provider, Services.Fallback
{
    @NotNull
    @Override
    public JSONComponentSerializer instance() {
        return GsonComponentSerializer.gson();
    }
    
    @NotNull
    @Override
    public Supplier<JSONComponentSerializer.Builder> builder() {
        return (Supplier<JSONComponentSerializer.Builder>)GsonComponentSerializer::builder;
    }
    
    @Override
    public String toString() {
        return "JSONComponentSerializerProviderImpl[GsonComponentSerializer]";
    }
}
