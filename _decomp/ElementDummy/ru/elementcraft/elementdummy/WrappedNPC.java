// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy;

import java.util.ArrayList;
import lombok.Generated;
import java.time.Duration;
import org.bukkit.entity.LivingEntity;
import java.util.Iterator;
import ru.elementcraft.elementdummy.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.entity.Entity;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.util.Vector;
import java.util.List;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import java.util.UUID;

public class WrappedNPC
{
    private final UUID uuid;
    private final Location location;
    private final NPC npc;
    private final List<DamageData> receivedDamage;
    private long lastDamageTime;
    private DPSHologram dpsHologram;
    
    public void teleport() {
        final Entity entity = this.npc.getEntity();
        entity.setVelocity(new Vector());
        entity.setFireTicks(0);
        entity.setFallDistance(0.0f);
        this.npc.teleport(this.location, PlayerTeleportEvent.TeleportCause.PLUGIN);
    }
    
    public void receiveDamage(final ConfigurationProvider<Configuration> configurationProvider, final double damage) {
        this.receivedDamage.add(new DamageData(damage, System.currentTimeMillis()));
        this.lastDamageTime = System.currentTimeMillis();
        if (this.dpsHologram == null) {
            this.dpsHologram = new DPSHologram(configurationProvider, this);
        }
    }
    
    public double getCurrentDPS() {
        double value = 0.0;
        for (final DamageData data : this.receivedDamage) {
            value += data.damage();
        }
        return value;
    }
    
    public void onUpdate(final long maxDpsTime) {
        final Entity entity = this.npc.getEntity();
        if (entity instanceof final LivingEntity livingEntity) {
            livingEntity.setVelocity(new Vector());
        }
        if (this.dpsHologram != null) {
            this.dpsHologram.onUpdate();
            if (System.currentTimeMillis() - this.lastDamageTime > maxDpsTime) {
                this.dpsHologram.destroy();
                this.dpsHologram = null;
            }
        }
        this.receivedDamage.removeIf(damageData -> System.currentTimeMillis() - damageData.timeAdded() >= Duration.ofSeconds(1L).toMillis());
    }
    
    public void destroy() {
        this.npc.destroy();
        if (this.dpsHologram != null) {
            this.dpsHologram.destroy();
            this.dpsHologram = null;
        }
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public Location getLocation() {
        return this.location;
    }
    
    @Generated
    public NPC getNpc() {
        return this.npc;
    }
    
    @Generated
    public List<DamageData> getReceivedDamage() {
        return this.receivedDamage;
    }
    
    @Generated
    public long getLastDamageTime() {
        return this.lastDamageTime;
    }
    
    @Generated
    public DPSHologram getDpsHologram() {
        return this.dpsHologram;
    }
    
    @Generated
    public void setLastDamageTime(final long lastDamageTime) {
        this.lastDamageTime = lastDamageTime;
    }
    
    @Generated
    public void setDpsHologram(final DPSHologram dpsHologram) {
        this.dpsHologram = dpsHologram;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof WrappedNPC)) {
            return false;
        }
        final WrappedNPC other = (WrappedNPC)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getLastDamageTime() != other.getLastDamageTime()) {
            return false;
        }
        final Object this$uuid = this.getUuid();
        final Object other$uuid = other.getUuid();
        Label_0079: {
            if (this$uuid == null) {
                if (other$uuid == null) {
                    break Label_0079;
                }
            }
            else if (this$uuid.equals(other$uuid)) {
                break Label_0079;
            }
            return false;
        }
        final Object this$location = this.getLocation();
        final Object other$location = other.getLocation();
        Label_0116: {
            if (this$location == null) {
                if (other$location == null) {
                    break Label_0116;
                }
            }
            else if (this$location.equals(other$location)) {
                break Label_0116;
            }
            return false;
        }
        final Object this$npc = this.getNpc();
        final Object other$npc = other.getNpc();
        Label_0153: {
            if (this$npc == null) {
                if (other$npc == null) {
                    break Label_0153;
                }
            }
            else if (this$npc.equals(other$npc)) {
                break Label_0153;
            }
            return false;
        }
        final Object this$receivedDamage = this.getReceivedDamage();
        final Object other$receivedDamage = other.getReceivedDamage();
        Label_0190: {
            if (this$receivedDamage == null) {
                if (other$receivedDamage == null) {
                    break Label_0190;
                }
            }
            else if (this$receivedDamage.equals(other$receivedDamage)) {
                break Label_0190;
            }
            return false;
        }
        final Object this$dpsHologram = this.getDpsHologram();
        final Object other$dpsHologram = other.getDpsHologram();
        if (this$dpsHologram == null) {
            if (other$dpsHologram == null) {
                return true;
            }
        }
        else if (this$dpsHologram.equals(other$dpsHologram)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof WrappedNPC;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $lastDamageTime = this.getLastDamageTime();
        result = result * 59 + (int)($lastDamageTime >>> 32 ^ $lastDamageTime);
        final Object $uuid = this.getUuid();
        result = result * 59 + (($uuid == null) ? 43 : $uuid.hashCode());
        final Object $location = this.getLocation();
        result = result * 59 + (($location == null) ? 43 : $location.hashCode());
        final Object $npc = this.getNpc();
        result = result * 59 + (($npc == null) ? 43 : $npc.hashCode());
        final Object $receivedDamage = this.getReceivedDamage();
        result = result * 59 + (($receivedDamage == null) ? 43 : $receivedDamage.hashCode());
        final Object $dpsHologram = this.getDpsHologram();
        result = result * 59 + (($dpsHologram == null) ? 43 : $dpsHologram.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "WrappedNPC(uuid=" + String.valueOf(this.getUuid()) + ", location=" + String.valueOf(this.getLocation()) + ", npc=" + String.valueOf(this.getNpc()) + ", receivedDamage=" + String.valueOf(this.getReceivedDamage()) + ", lastDamageTime=" + this.getLastDamageTime() + ", dpsHologram=" + String.valueOf(this.getDpsHologram());
    }
    
    @Generated
    public WrappedNPC(final UUID uuid, final Location location, final NPC npc) {
        this.receivedDamage = new ArrayList<DamageData>();
        this.lastDamageTime = 0L;
        this.dpsHologram = null;
        this.uuid = uuid;
        this.location = location;
        this.npc = npc;
    }
    
    record DamageData(double damage, long timeAdded) {}
}
