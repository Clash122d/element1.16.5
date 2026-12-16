// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtpcooldown.model;

import lombok.Generated;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.boss.BossBar;
import java.util.UUID;

public class PlayerData
{
    private final UUID uuid;
    private BossBar bossBar;
    private BukkitTask bukkitTask;
    private int cooldown;
    
    public void removeBossBar() {
        if (this.bossBar == null) {
            return;
        }
        this.bossBar.removeAll();
        this.bossBar = null;
    }
    
    public void cancelTask() {
        if (this.bukkitTask == null) {
            return;
        }
        this.bukkitTask.cancel();
        this.bukkitTask = null;
    }
    
    public boolean isOnCooldown() {
        return this.cooldown > 0;
    }
    
    @Generated
    public PlayerData(final UUID uuid) {
        this.bossBar = null;
        this.bukkitTask = null;
        this.cooldown = 0;
        this.uuid = uuid;
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public BossBar getBossBar() {
        return this.bossBar;
    }
    
    @Generated
    public BukkitTask getBukkitTask() {
        return this.bukkitTask;
    }
    
    @Generated
    public int getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public void setBossBar(final BossBar bossBar) {
        this.bossBar = bossBar;
    }
    
    @Generated
    public void setBukkitTask(final BukkitTask bukkitTask) {
        this.bukkitTask = bukkitTask;
    }
    
    @Generated
    public void setCooldown(final int cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerData)) {
            return false;
        }
        final PlayerData other = (PlayerData)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getCooldown() != other.getCooldown()) {
            return false;
        }
        final Object this$uuid = this.getUuid();
        final Object other$uuid = other.getUuid();
        Label_0078: {
            if (this$uuid == null) {
                if (other$uuid == null) {
                    break Label_0078;
                }
            }
            else if (this$uuid.equals(other$uuid)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$bossBar = this.getBossBar();
        final Object other$bossBar = other.getBossBar();
        Label_0115: {
            if (this$bossBar == null) {
                if (other$bossBar == null) {
                    break Label_0115;
                }
            }
            else if (this$bossBar.equals(other$bossBar)) {
                break Label_0115;
            }
            return false;
        }
        final Object this$bukkitTask = this.getBukkitTask();
        final Object other$bukkitTask = other.getBukkitTask();
        if (this$bukkitTask == null) {
            if (other$bukkitTask == null) {
                return true;
            }
        }
        else if (this$bukkitTask.equals(other$bukkitTask)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerData;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getCooldown();
        final Object $uuid = this.getUuid();
        result = result * 59 + (($uuid == null) ? 43 : $uuid.hashCode());
        final Object $bossBar = this.getBossBar();
        result = result * 59 + (($bossBar == null) ? 43 : $bossBar.hashCode());
        final Object $bukkitTask = this.getBukkitTask();
        result = result * 59 + (($bukkitTask == null) ? 43 : $bukkitTask.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerData(uuid=" + String.valueOf(this.getUuid()) + ", bossBar=" + String.valueOf(this.getBossBar()) + ", bukkitTask=" + String.valueOf(this.getBukkitTask()) + ", cooldown=" + this.getCooldown();
    }
}
