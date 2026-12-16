// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.hologram;

import com.google.gson.JsonElement;
import me.lucko.helper.Services;
import java.util.List;
import javax.annotation.Nonnull;
import me.lucko.helper.serialize.Position;
import me.lucko.helper.gson.GsonSerializable;

public interface Hologram extends BaseHologram, GsonSerializable
{
    @Nonnull
    default Hologram create(@Nonnull final Position position, @Nonnull final List<String> lines) {
        return Services.load(HologramFactory.class).newHologram(position, lines);
    }
    
    default Hologram deserialize(final JsonElement element) {
        return Services.load(HologramFactory.class).deserialize(element);
    }
    
    void updateLines(@Nonnull final List<String> p0);
}
