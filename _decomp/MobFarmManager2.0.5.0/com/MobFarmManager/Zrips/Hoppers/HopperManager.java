// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Hoppers;

import com.MobFarmManager.Zrips.MFM;
import org.bukkit.block.Hopper;
import org.bukkit.entity.Entity;
import org.bukkit.Chunk;
import java.util.UUID;
import org.bukkit.Location;
import java.util.HashMap;

public class HopperManager
{
    public HashMap<String, HashMap<String, HashMap<Location, HopperInfo>>> map;
    public HashMap<UUID, HopperInfo> mapEntity;
    
    public HopperManager() {
        this.map = new HashMap<String, HashMap<String, HashMap<Location, HopperInfo>>>();
        this.mapEntity = new HashMap<UUID, HopperInfo>();
    }
    
    public void removeChunk(final Chunk chunk) {
        final HashMap hashMap = this.map.get(chunk.getWorld().getName());
        if (hashMap == null) {
            return;
        }
        hashMap.remove(String.valueOf(chunk.getX()) + ":" + chunk.getZ());
    }
    
    public HopperInfo add(final Entity entity) {
        final UUID uniqueId = entity.getUniqueId();
        HopperInfo value = this.mapEntity.get(uniqueId);
        if (value == null) {
            value = new HopperInfo();
            value.setEntity(entity);
            value.setLoc(entity.getLocation());
        }
        value.addTriggerCount();
        value.setLastTransfer(System.currentTimeMillis());
        this.mapEntity.put(uniqueId, value);
        return value;
    }
    
    public HopperInfo add(final Hopper hopper) {
        final Location location = hopper.getLocation();
        HashMap value = this.map.get(location.getWorld().getName());
        if (value == null) {
            value = new HashMap();
        }
        final String string = String.valueOf(location.getChunk().getX()) + ":" + location.getChunk().getZ();
        HashMap<?, ?> value2 = (HashMap<?, ?>)value.get(string);
        if (value2 == null) {
            value2 = new HashMap<Object, Object>();
        }
        HopperInfo value3 = (HopperInfo)value2.get(location);
        if (value3 == null) {
            value3 = new HopperInfo();
            value3.setLoc(location);
        }
        value3.addTriggerCount();
        value3.setHopperCount(value2.size());
        value2.put(location, value3);
        value.put(string, value2);
        this.map.put(location.getWorld().getName(), value);
        return value3;
    }
    
    public HopperInfo processHopper(final HopperInfo hopperInfo) {
        if (hopperInfo == null) {
            return null;
        }
        if (hopperInfo.getTriggerCount() > 1) {
            hopperInfo.addTriggerCountSinceLastUpdate();
            if (hopperInfo.getTriggerCountSinceLastUpdate() > 1) {
                Integer n = hopperInfo.getCooldown();
                if (n == null) {
                    n = 8;
                }
                if (System.currentTimeMillis() - hopperInfo.getLastTransfer() > n * 50 + 400) {
                    final Integer value = (int)(n - (System.currentTimeMillis() - hopperInfo.getLastTransfer()) / (n * 50.0));
                    final Integer cooldown = (value < MFM.getInstance().getConfigManager().getHopperControlDefault()) ? MFM.getInstance().getConfigManager().getHopperControlDefault() : value;
                    MFM.getInstance().getRef().changeCooldown(hopperInfo, cooldown);
                    hopperInfo.setCooldown(cooldown);
                }
                else {
                    final Integer value2 = n + 1;
                    final Integer cooldown2 = (value2 > MFM.getInstance().getConfigManager().getHopperControlSlowestRate()) ? MFM.getInstance().getConfigManager().getHopperControlSlowestRate() : value2;
                    MFM.getInstance().getRef().changeCooldown(hopperInfo, cooldown2);
                    hopperInfo.setCooldown(cooldown2);
                }
                hopperInfo.setLastUpdated(System.currentTimeMillis());
                hopperInfo.setTriggerCountSinceLastUpdate(0);
            }
        }
        else {
            MFM.getInstance().getRef().changeCooldown(hopperInfo, hopperInfo.getCooldown());
        }
        hopperInfo.setLastTransfer(System.currentTimeMillis());
        return hopperInfo;
    }
    
    public HashMap<String, HashMap<String, HashMap<Location, HopperInfo>>> getMap() {
        return this.map;
    }
    
    public class HopperInfo
    {
        private Entity entity;
        private Integer triggerCount;
        private Long lastTransfer;
        private Long lastUpdated;
        private Integer triggerCountSinceLastUpdate;
        private Location loc;
        private Integer Cooldown;
        private Integer hopperCount;
        private int id;
        
        public HopperInfo() {
            this.entity = null;
            this.triggerCount = 0;
            this.lastTransfer = null;
            this.lastUpdated = null;
            this.triggerCountSinceLastUpdate = 0;
            this.loc = null;
            this.Cooldown = MFM.getInstance().getConfigManager().getHopperControlDefault();
            this.hopperCount = 1;
            this.id = 0;
        }
        
        public Integer getTriggerCount() {
            return this.triggerCount;
        }
        
        public HopperInfo setTriggerCount(final Integer triggerCount) {
            this.triggerCount = triggerCount;
            return this;
        }
        
        public HopperInfo addTriggerCount() {
            ++this.triggerCount;
            return this;
        }
        
        public Long getLastUpdated() {
            return this.lastUpdated;
        }
        
        public HopperInfo setLastUpdated(final Long lastUpdated) {
            this.lastUpdated = lastUpdated;
            return this;
        }
        
        public Location getLoc() {
            return this.loc;
        }
        
        public HopperInfo setLoc(final Location loc) {
            this.loc = loc;
            return this;
        }
        
        public Integer getCooldown() {
            return this.Cooldown;
        }
        
        public void setCooldown(final Integer cooldown) {
            this.Cooldown = cooldown;
        }
        
        public Integer getHopperCount() {
            return this.hopperCount;
        }
        
        public void setHopperCount(final Integer hopperCount) {
            this.hopperCount = hopperCount;
        }
        
        public Long getLastTransfer() {
            return this.lastTransfer;
        }
        
        public void setLastTransfer(final Long lastTransfer) {
            this.lastTransfer = lastTransfer;
        }
        
        public Integer getTriggerCountSinceLastUpdate() {
            return this.triggerCountSinceLastUpdate;
        }
        
        public void setTriggerCountSinceLastUpdate(final Integer triggerCountSinceLastUpdate) {
            this.triggerCountSinceLastUpdate = triggerCountSinceLastUpdate;
        }
        
        public void addTriggerCountSinceLastUpdate() {
            ++this.triggerCountSinceLastUpdate;
        }
        
        public Entity getEntity() {
            return this.entity;
        }
        
        public void setEntity(final Entity entity) {
            this.entity = entity;
        }
        
        public int getId() {
            return this.id;
        }
        
        public void setId(final int id) {
            this.id = id;
        }
    }
    
    public static final class ChunkRef
    {
        private final int z;
        private final int x;
        
        public static int getChunkCoord(final int n) {
            return n >> 4;
        }
        
        public ChunkRef(final Location location) {
            this.x = getChunkCoord(location.getBlockX());
            this.z = getChunkCoord(location.getBlockZ());
        }
        
        public ChunkRef(final int x, final int z) {
            this.x = x;
            this.z = z;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (this.getClass() != o.getClass()) {
                return false;
            }
            final ChunkRef chunkRef = (ChunkRef)o;
            return this.x == chunkRef.x && this.z == chunkRef.z;
        }
        
        @Override
        public int hashCode() {
            return this.x ^ this.z;
        }
        
        @Override
        public String toString() {
            final StringBuilder sb = new StringBuilder();
            sb.append("{ x: ").append(this.x).append(", z: ").append(this.z).append(" }");
            return sb.toString();
        }
        
        public int getZ() {
            return this.z;
        }
        
        public int getX() {
            return this.x;
        }
    }
}
