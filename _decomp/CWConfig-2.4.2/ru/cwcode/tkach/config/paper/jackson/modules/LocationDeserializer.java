// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import org.bukkit.Bukkit;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import org.bukkit.Location;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;

public class LocationDeserializer extends JsonDeserializer<Location>
{
    @Override
    public Location deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final String[] s = p.getValueAsString().split(", ");
        final String world = s[0];
        final String[] cords = s[1].split(" ");
        final double x = Double.parseDouble(cords[0]);
        final double y = Double.parseDouble(cords[1]);
        final double z = Double.parseDouble(cords[2]);
        if (cords.length > 3) {
            final float pitch = Float.parseFloat(cords[3]);
            final float yaw = Float.parseFloat(cords[4]);
            return new Location(Bukkit.getWorld(world), x, y, z, yaw, pitch);
        }
        return new Location(Bukkit.getWorld(world), x, y, z);
    }
}
