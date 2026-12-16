// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;

public class aj
{
    public LivingEntity hq;
    Location hr;
    
    public aj(final LivingEntity hq) {
        this.hq = hq;
    }
    
    public aj(final Location hr) {
        this.hr = hr;
    }
    
    public Location bC() {
        if (this.hq == null) {
            return this.hr;
        }
        return this.hq.getLocation();
    }
    
    public void h(final Location hr) {
        if (this.hq != null) {
            this.hq.teleport(hr);
        }
        else {
            this.hr = hr;
        }
    }
    
    public World aE() {
        return this.bC().getWorld();
    }
    
    public boolean bD() {
        return this.hq != null;
    }
}
