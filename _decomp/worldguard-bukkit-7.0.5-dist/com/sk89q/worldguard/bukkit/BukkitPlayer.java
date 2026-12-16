// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit;

import org.bukkit.command.CommandSender;
import com.sk89q.worldguard.util.MessagingUtil;
import org.bukkit.entity.Entity;
import com.sk89q.worldguard.bukkit.paperlib.PaperLib;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.weather.WeatherTypes;
import com.sk89q.worldedit.world.weather.WeatherType;
import java.util.Date;
import org.bukkit.Bukkit;
import org.bukkit.BanList;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import com.sk89q.worldguard.LocalPlayer;

public class BukkitPlayer extends com.sk89q.worldedit.bukkit.BukkitPlayer implements LocalPlayer
{
    protected final WorldGuardPlugin plugin;
    private final boolean silenced;
    private String name;
    
    public BukkitPlayer(final WorldGuardPlugin plugin, final Player player) {
        this(plugin, player, false);
    }
    
    BukkitPlayer(final WorldGuardPlugin plugin, final Player player, final boolean silenced) {
        super(player);
        this.plugin = plugin;
        this.silenced = silenced;
    }
    
    public String getName() {
        if (this.name == null) {
            this.name = this.getPlayer().getName();
        }
        return this.name;
    }
    
    public boolean hasGroup(final String group) {
        return this.plugin.inGroup((OfflinePlayer)this.getPlayer(), group);
    }
    
    public void kick(final String msg) {
        if (!this.silenced) {
            this.getPlayer().kickPlayer(msg);
        }
    }
    
    public void ban(final String msg) {
        if (!this.silenced) {
            Bukkit.getBanList(BanList.Type.NAME).addBan(this.getName(), (String)null, (Date)null, (String)null);
            this.getPlayer().kickPlayer(msg);
        }
    }
    
    public double getHealth() {
        return this.getPlayer().getHealth();
    }
    
    public void setHealth(final double health) {
        this.getPlayer().setHealth(health);
    }
    
    public double getMaxHealth() {
        return this.getPlayer().getMaxHealth();
    }
    
    public double getFoodLevel() {
        return this.getPlayer().getFoodLevel();
    }
    
    public void setFoodLevel(final double foodLevel) {
        this.getPlayer().setFoodLevel((int)foodLevel);
    }
    
    public double getSaturation() {
        return this.getPlayer().getSaturation();
    }
    
    public void setSaturation(final double saturation) {
        this.getPlayer().setSaturation((float)saturation);
    }
    
    public float getExhaustion() {
        return this.getPlayer().getExhaustion();
    }
    
    public void setExhaustion(final float exhaustion) {
        this.getPlayer().setExhaustion(exhaustion);
    }
    
    public WeatherType getPlayerWeather() {
        final org.bukkit.WeatherType playerWeather = this.getPlayer().getPlayerWeather();
        return (playerWeather == null) ? null : ((playerWeather == org.bukkit.WeatherType.CLEAR) ? WeatherTypes.CLEAR : WeatherTypes.RAIN);
    }
    
    public void setPlayerWeather(final WeatherType weather) {
        this.getPlayer().setPlayerWeather((weather == WeatherTypes.CLEAR) ? org.bukkit.WeatherType.CLEAR : org.bukkit.WeatherType.DOWNFALL);
    }
    
    public void resetPlayerWeather() {
        this.getPlayer().resetPlayerWeather();
    }
    
    public boolean isPlayerTimeRelative() {
        return this.getPlayer().isPlayerTimeRelative();
    }
    
    public long getPlayerTimeOffset() {
        return this.getPlayer().getPlayerTimeOffset();
    }
    
    public void setPlayerTime(final long time, final boolean relative) {
        this.getPlayer().setPlayerTime(time, relative);
    }
    
    public void resetPlayerTime() {
        this.getPlayer().resetPlayerTime();
    }
    
    public int getFireTicks() {
        return this.getPlayer().getFireTicks();
    }
    
    public void setFireTicks(final int fireTicks) {
        this.getPlayer().setFireTicks(fireTicks);
    }
    
    public void setCompassTarget(final Location location) {
        this.getPlayer().setCompassTarget(BukkitAdapter.adapt(location));
    }
    
    public void sendTitle(final String title, final String subtitle) {
        if (WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(this.getWorld()).forceDefaultTitleTimes) {
            this.getPlayer().sendTitle(title, subtitle, 10, 70, 20);
        }
        else {
            this.getPlayer().sendTitle(title, subtitle, -1, -1, -1);
        }
    }
    
    public void resetFallDistance() {
        this.getPlayer().setFallDistance(0.0f);
    }
    
    public void teleport(final Location location, final String successMessage, final String failMessage) {
        PaperLib.teleportAsync((Entity)this.getPlayer(), BukkitAdapter.adapt(location)).thenApply(success -> {
            if (success) {
                if (!successMessage.isEmpty()) {
                    MessagingUtil.sendStringToChat(this, successMessage);
                }
            }
            else {
                this.printError(failMessage);
            }
            return success;
        });
    }
    
    public String[] getGroups() {
        return this.plugin.getGroups((OfflinePlayer)this.getPlayer());
    }
    
    public void printRaw(final String msg) {
        if (!this.silenced) {
            super.printRaw(msg);
        }
    }
    
    public boolean hasPermission(final String perm) {
        return this.plugin.hasPermission((CommandSender)this.getPlayer(), perm);
    }
}
