// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.wrapper.persistent.datatype;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonProcessingException;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfigManager;
import org.bukkit.Location;
import org.bukkit.persistence.PersistentDataType;

public class LocationPersistentDataType implements PersistentDataType<String, Location>
{
    private static YmlConfigManager ymlConfigManager;
    
    @NotNull
    public Class<String> getPrimitiveType() {
        return String.class;
    }
    
    @NotNull
    public Class<Location> getComplexType() {
        return Location.class;
    }
    
    @NotNull
    public String toPrimitive(@NotNull final Location complex, @NotNull final PersistentDataAdapterContext context) {
        try {
            return LocationPersistentDataType.ymlConfigManager.mapper().getMapper().writeValueAsString((Object)complex);
        }
        catch (final JsonProcessingException e) {
            throw new IllegalArgumentException((Throwable)e);
        }
    }
    
    @NotNull
    public Location fromPrimitive(@NotNull final String primitive, @NotNull final PersistentDataAdapterContext context) {
        try {
            return (Location)LocationPersistentDataType.ymlConfigManager.mapper().getMapper().readValue(primitive, (Class)Location.class);
        }
        catch (final JsonProcessingException e) {
            throw new IllegalArgumentException((Throwable)e);
        }
    }
}
