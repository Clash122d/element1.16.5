// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.gson;

import java.util.function.Supplier;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.libraries.annotations.ApiStatus;
import net.kyori.adventure.util.Services;
import net.kyori.adventure.text.serializer.json.JSONComponentSerializer;

@ApiStatus.Internal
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
