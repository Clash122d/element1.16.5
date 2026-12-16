// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.kyori.adventure.text.serializer.gson.impl;

import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import com.earth2me.essentials.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import com.google.auto.service.AutoService;
import org.jetbrains.annotations.ApiStatus;
import com.earth2me.essentials.libs.kyori.adventure.util.Services;
import com.earth2me.essentials.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer;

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
