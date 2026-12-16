// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.kyori.adventure.text.serializer.gson;

import java.util.Objects;
import com.google.gson.JsonNull;
import org.jetbrains.annotations.NotNull;
import com.google.gson.JsonElement;
import org.jetbrains.annotations.ApiStatus;
import com.earth2me.essentials.libs.kyori.adventure.text.event.DataComponentValue;

@ApiStatus.NonExtendable
public interface GsonDataComponentValue extends DataComponentValue
{
    default GsonDataComponentValue gsonDataComponentValue(@NotNull final JsonElement data) {
        if (data instanceof JsonNull) {
            return GsonDataComponentValueImpl.RemovedGsonComponentValueImpl.INSTANCE;
        }
        return new GsonDataComponentValueImpl(Objects.requireNonNull(data, "data"));
    }
    
    @NotNull
    JsonElement element();
}
