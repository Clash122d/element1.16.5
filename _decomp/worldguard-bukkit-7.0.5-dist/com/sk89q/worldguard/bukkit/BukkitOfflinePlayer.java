// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit;

import com.sk89q.worldedit.session.SessionKey;
import com.sk89q.worldedit.util.Location;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.util.HandSide;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.world.weather.WeatherType;
import java.util.UUID;
import org.bukkit.OfflinePlayer;

class BukkitOfflinePlayer extends BukkitPlayer
{
    private final OfflinePlayer player;
    
    BukkitOfflinePlayer(final WorldGuardPlugin plugin, final OfflinePlayer offlinePlayer) {
        super(plugin, offlinePlayer.getPlayer());
        this.player = offlinePlayer;
    }
    
    @Override
    public String getName() {
        return this.player.getName();
    }
    
    public UUID getUniqueId() {
        return this.player.getUniqueId();
    }
    
    @Override
    public boolean hasGroup(final String group) {
        return this.plugin.inGroup(this.player, group);
    }
    
    @Override
    public String[] getGroups() {
        return this.plugin.getGroups(this.player);
    }
    
    @Override
    public boolean hasPermission(final String perm) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void kick(final String msg) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void ban(final String msg) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public double getHealth() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setHealth(final double health) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public double getMaxHealth() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public double getFoodLevel() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setFoodLevel(final double foodLevel) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public double getSaturation() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setSaturation(final double saturation) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public float getExhaustion() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setExhaustion(final float exhaustion) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public WeatherType getPlayerWeather() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setPlayerWeather(final WeatherType weather) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void resetPlayerWeather() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean isPlayerTimeRelative() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public long getPlayerTimeOffset() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setPlayerTime(final long time, final boolean relative) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void resetPlayerTime() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void printRaw(final String msg) {
        throw new UnsupportedOperationException();
    }
    
    public void printDebug(final String msg) {
        throw new UnsupportedOperationException();
    }
    
    public void print(final String msg) {
        throw new UnsupportedOperationException();
    }
    
    public void printError(final String msg) {
        throw new UnsupportedOperationException();
    }
    
    public World getWorld() {
        throw new UnsupportedOperationException();
    }
    
    public BaseItemStack getItemInHand(final HandSide handSide) {
        throw new UnsupportedOperationException();
    }
    
    public void giveItem(final BaseItemStack itemStack) {
        throw new UnsupportedOperationException();
    }
    
    public BlockBag getInventoryBlockBag() {
        throw new UnsupportedOperationException();
    }
    
    public void setPosition(final Vector3 pos, final float pitch, final float yaw) {
        throw new UnsupportedOperationException();
    }
    
    @Nullable
    public BaseEntity getState() {
        throw new UnsupportedOperationException();
    }
    
    public Location getLocation() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setCompassTarget(final Location location) {
        throw new UnsupportedOperationException();
    }
    
    public SessionKey getSessionKey() {
        throw new UnsupportedOperationException();
    }
    
    @Nullable
    public <T> T getFacet(final Class<? extends T> cls) {
        throw new UnsupportedOperationException();
    }
}
