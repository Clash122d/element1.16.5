// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.clusters;

import org.bukkit.Location;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import ru.elementcraft.clans.model.entity.ClanData;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.clustering.Clusterable;

record PlayerCluster(Player player, ClanData clanData, ProtectedRegion protectedRegion) implements Clusterable {
    public double[] getPoint() {
        final Location location = this.player.getLocation();
        int clanId = -1;
        if (this.clanData != null) {
            final Integer id = this.clanData.getId();
            if (id != null) {
                clanId = id;
            }
        }
        int regionId = -1;
        if (this.protectedRegion != null) {
            regionId = this.protectedRegion.getId().hashCode();
        }
        return new double[] { location.getWorld().getName().hashCode(), clanId, regionId, location.getX(), location.getY(), location.getZ() };
    }
    
    @Override
    public String toString() {
        return "PlayerCluster{player=" + String.valueOf(this.player) + ", clanData=" + ((this.clanData != null) ? this.clanData.getId() : null) + ", protectedRegion=" + String.valueOf(this.protectedRegion);
    }
}
