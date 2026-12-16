// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.data;

import lombok.Generated;
import ru.cwcode.cwutils.location.LocationUtils;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

public class AutoSellArea implements RepositoryEntry<String>
{
    String key;
    Location pos1;
    Location pos2;
    
    public String getKey() {
        return this.key;
    }
    
    public boolean contains(@NotNull final Location location) {
        return LocationUtils.isInRegion(location, this.pos1, this.pos2);
    }
    
    @Generated
    public Location getPos1() {
        return this.pos1;
    }
    
    @Generated
    public Location getPos2() {
        return this.pos2;
    }
    
    @Generated
    public AutoSellArea() {
    }
    
    @Generated
    public AutoSellArea(final String key, final Location pos1, final Location pos2) {
        this.key = key;
        this.pos1 = pos1;
        this.pos2 = pos2;
    }
}
