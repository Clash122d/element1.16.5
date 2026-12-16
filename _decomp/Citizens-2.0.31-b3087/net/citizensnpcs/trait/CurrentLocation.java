// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.util.NMS;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.World;
import org.bukkit.Location;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("location")
public class CurrentLocation extends Trait
{
    @Persist
    private float bodyYaw;
    @Persist(value = "", required = true)
    private Location location;
    
    public CurrentLocation() {
        super("location");
        this.bodyYaw = Float.NaN;
        this.location = new Location((World)null, 0.0, 0.0, 0.0);
    }
    
    public float getBodyYaw() {
        return this.bodyYaw;
    }
    
    public Location getLocation() {
        return (this.location.getWorld() == null) ? null : this.location.clone();
    }
    
    @Override
    public void load(final DataKey key) {
        key.removeKey("headYaw");
    }
    
    @Override
    public void onSpawn() {
        if (!Float.isNaN(this.bodyYaw)) {
            NMS.setBodyYaw(this.npc.getEntity(), this.bodyYaw);
        }
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned()) {
            return;
        }
        this.location = this.npc.getEntity().getLocation(this.location);
        this.bodyYaw = NMS.getYaw(this.npc.getEntity());
    }
    
    public void setLocation(final Location loc) {
        this.location = loc.clone();
    }
    
    @Override
    public String toString() {
        return "CurrentLocation{" + this.location + "}";
    }
}
