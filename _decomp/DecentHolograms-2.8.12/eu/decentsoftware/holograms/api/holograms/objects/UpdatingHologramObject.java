// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.holograms.objects;

import lombok.Generated;
import eu.decentsoftware.holograms.api.Settings;
import lombok.NonNull;
import org.bukkit.Location;

public abstract class UpdatingHologramObject extends HologramObject
{
    protected int displayRange;
    protected int updateRange;
    protected volatile int updateInterval;
    
    protected UpdatingHologramObject(@NonNull final Location location) {
        super(location);
        this.displayRange = Settings.DEFAULT_DISPLAY_RANGE;
        this.updateRange = Settings.DEFAULT_UPDATE_RANGE;
        this.updateInterval = Settings.DEFAULT_UPDATE_INTERVAL;
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
    }
    
    @Generated
    public int getDisplayRange() {
        return this.displayRange;
    }
    
    @Generated
    public int getUpdateRange() {
        return this.updateRange;
    }
    
    @Generated
    public int getUpdateInterval() {
        return this.updateInterval;
    }
    
    @Generated
    public void setDisplayRange(final int displayRange) {
        this.displayRange = displayRange;
    }
    
    @Generated
    public void setUpdateRange(final int updateRange) {
        this.updateRange = updateRange;
    }
    
    @Generated
    public void setUpdateInterval(final int updateInterval) {
        this.updateInterval = updateInterval;
    }
}
