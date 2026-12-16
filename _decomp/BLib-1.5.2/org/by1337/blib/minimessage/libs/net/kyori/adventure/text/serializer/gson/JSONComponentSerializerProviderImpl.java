// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.serializer.gson;

import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.util.Services;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.serializer.json.JSONComponentSerializer;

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
