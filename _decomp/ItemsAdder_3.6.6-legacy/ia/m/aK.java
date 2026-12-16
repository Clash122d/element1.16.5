// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.entity.Entity;
import org.bukkit.block.Biome;
import java.util.HashSet;
import org.bukkit.event.entity.CreatureSpawnEvent$SpawnReason;
import org.bukkit.entity.EntityType;

@Deprecated
public class ak
{
    EntityType hs;
    CreatureSpawnEvent$SpawnReason ht;
    public double hu;
    rS hv;
    rS hw;
    ai hx;
    boolean hy;
    int hz;
    int hA;
    int hB;
    int hC;
    String hD;
    boolean hE;
    public final HashSet<Biome> hF;
    
    public ak(final ai hx, final EntityType hs, final CreatureSpawnEvent$SpawnReason ht, final double hu, final rS hv, final rS hw, final int hz, final int ha, final int hb, final int hc) {
        this.hx = hx;
        this.hs = hs;
        this.ht = ht;
        this.hu = hu;
        this.hv = hv;
        this.hw = hw;
        this.hz = hz;
        this.hA = ha;
        this.hB = hb;
        this.hC = hc;
        this.hF = new HashSet<Biome>();
    }
    
    public void m(final boolean hy) {
        this.hy = hy;
    }
    
    public String bE() {
        return this.hD;
    }
    
    public void X(final String hd) {
        this.hD = hd;
    }
    
    public EntityType getType() {
        return this.hs;
    }
    
    public CreatureSpawnEvent$SpawnReason bF() {
        return this.ht;
    }
    
    public double bG() {
        return this.hu;
    }
    
    public rS bH() {
        return this.hv;
    }
    
    public rS bI() {
        return this.hw;
    }
    
    public boolean a(final Entity entity, final CreatureSpawnEvent$SpawnReason creatureSpawnEvent$SpawnReason) {
        if (entity.getType() != this.hs || creatureSpawnEvent$SpawnReason != this.ht) {
            return false;
        }
        if (this.hv != rS.ANY && this.hw != rS.ANY) {
            if (!rS.a(entity.getWorld(), this.hv, this.hw)) {
                return false;
            }
        }
        else if (this.hv != rS.ANY && this.hw == rS.ANY && rS.m(entity.getWorld()) != this.hv) {
            return false;
        }
        if (this.hA != -1 && !rL.j(entity.getLocation().getBlockY(), this.hz, this.hA)) {
            return false;
        }
        if (this.hC != -1 && !rL.j(entity.getLocation().getBlock().getLightFromSky(), this.hB, this.hC)) {
            return false;
        }
        if (Math.random() * 100.0 > this.hu) {
            return false;
        }
        try {
            if (this.hF.size() > 0 && !this.hF.contains(entity.getLocation().getBlock().getBiome())) {
                return false;
            }
        }
        catch (final Exception ex) {}
        return true;
    }
    
    public boolean a(final CreatureSpawnEvent creatureSpawnEvent) {
        return this.a((Entity)creatureSpawnEvent.getEntity(), creatureSpawnEvent.getSpawnReason());
    }
    
    public void i(final Entity entity) {
    }
    
    public boolean bJ() {
        return this.hE;
    }
    
    public void n(final boolean he) {
        this.hE = he;
    }
    
    public void a(final Biome e) {
        this.hF.add(e);
    }
}
