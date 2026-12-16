// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import org.bukkit.entity.EntityType;
import ia.m.db;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.Nullable;
import ia.m.eL;
import ia.m.bL;
import ia.m.G;
import org.bukkit.Location;
import ia.m.dc;

public class CustomMob
{
    dc spawnedMobData;
    
    CustomMob(final dc spawnedMobData) {
        this.spawnedMobData = spawnedMobData;
    }
    
    @Nullable
    public static CustomMob spawn(final String s, final Location location) {
        final eL n = G.k().n(s);
        if (n == null) {
            return null;
        }
        if (!n.uu.aJ("mob")) {
            return null;
        }
        return new CustomMob(G.k().bt.a((bL)n.uu.aK("mob"), location));
    }
    
    @Nullable
    public static CustomMob byAlreadySpawned(final Entity entity) {
        if (!db.E(entity)) {
            return null;
        }
        final dc dc = db.qO.get(entity.getUniqueId());
        if (dc == null) {
            return null;
        }
        return new CustomMob(dc);
    }
    
    public Entity getEntity() {
        return this.spawnedMobData.fC().getEntity();
    }
    
    public EntityType getType() {
        return this.spawnedMobData.fC().getEntity().getType();
    }
    
    public String getNamespacedID() {
        return this.spawnedMobData.qS.nY.getNamespacedID();
    }
    
    public String getNamespace() {
        return this.spawnedMobData.qS.nY.getNamespace();
    }
    
    public String getName() {
        return this.spawnedMobData.qS.nY.getDisplayName();
    }
    
    public String getId() {
        return this.spawnedMobData.qS.nY.getId();
    }
}
