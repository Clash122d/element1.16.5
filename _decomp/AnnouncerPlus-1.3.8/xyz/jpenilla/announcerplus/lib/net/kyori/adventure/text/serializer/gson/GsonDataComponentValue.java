// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.gson;

import java.util.Objects;
import com.google.gson.JsonNull;
import org.jetbrains.annotations.NotNull;
import com.google.gson.JsonElement;
import org.jetbrains.annotations.ApiStatus;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.DataComponentValue;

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
