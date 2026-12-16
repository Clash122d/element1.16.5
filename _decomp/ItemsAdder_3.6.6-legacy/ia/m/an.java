// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class aN extends aO
{
    private final Entity entity;
    
    public aN(final Entity entity) {
        this.entity = entity;
    }
    
    @Override
    public Location bC() {
        return this.entity.getLocation();
    }
}
