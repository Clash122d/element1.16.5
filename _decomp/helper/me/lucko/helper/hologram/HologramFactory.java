// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.hologram;

import java.util.Iterator;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import com.google.common.base.Preconditions;
import com.google.gson.JsonElement;
import java.util.List;
import javax.annotation.Nonnull;
import me.lucko.helper.serialize.Position;

public interface HologramFactory
{
    @Nonnull
    Hologram newHologram(@Nonnull final Position p0, @Nonnull final List<String> p1);
    
    @Nonnull
    default Hologram deserialize(final JsonElement element) {
        Preconditions.checkArgument(element.isJsonObject());
        final JsonObject object = element.getAsJsonObject();
        Preconditions.checkArgument(object.has("position"));
        Preconditions.checkArgument(object.has("lines"));
        final Position position = Position.deserialize(object.get("position"));
        final JsonArray lineArray = object.get("lines").getAsJsonArray();
        final List<String> lines = new ArrayList<String>();
        for (final JsonElement e : lineArray) {
            lines.add(e.getAsString());
        }
        return this.newHologram(position, lines);
    }
}
