// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.connector.container;

import org.bukkit.Particle;
import java.awt.Color;
import com.sekwah.advancedportals.core.serializeddata.Vector;
import com.sekwah.advancedportals.core.connector.containers.ServerContainer;
import com.sekwah.advancedportals.core.connector.containers.GameMode;
import org.bukkit.plugin.Plugin;
import com.sekwah.advancedportals.spigot.AdvancedPortalsPlugin;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;
import java.util.Arrays;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import com.sekwah.advancedportals.core.serializeddata.PlayerLocation;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.ChatMessageType;
import java.util.UUID;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;

public class SpigotPlayerContainer extends SpigotEntityContainer implements PlayerContainer
{
    @Inject
    private AdvancedPortalsCore portalsCore;
    private final Player player;
    
    public SpigotPlayerContainer(final Player player) {
        super((Entity)player);
        this.player = player;
    }
    
    @Override
    public UUID getUUID() {
        return this.player.getUniqueId();
    }
    
    @Override
    public void sendMessage(final String message) {
        this.player.sendMessage(message);
    }
    
    @Override
    public void sendActionBar(final String message) {
        this.player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(message));
    }
    
    @Override
    public boolean isOp() {
        return this.player.isOp();
    }
    
    @Override
    public boolean teleport(final PlayerLocation location) {
        return this.player.teleport(new Location(Bukkit.getWorld(location.getWorldName()), location.getPosX(), location.getPosY(), location.getPosZ(), location.getYaw(), location.getPitch()));
    }
    
    @Override
    public boolean hasPermission(final String permission) {
        return this.player.hasPermission(permission);
    }
    
    @Override
    public void giveItem(final String material, final String itemName, final String... itemDescription) {
        final ItemStack regionselector = new ItemStack(Material.getMaterial(material));
        final ItemMeta selectorname = regionselector.getItemMeta();
        selectorname.setDisplayName(itemName);
        selectorname.setLore((List)Arrays.asList(itemDescription));
        regionselector.setItemMeta(selectorname);
        this.player.getInventory().addItem(new ItemStack[] { regionselector });
    }
    
    @Override
    public boolean sendPacket(final String channel, final byte[] bytes) {
        this.player.sendPluginMessage((Plugin)AdvancedPortalsPlugin.getInstance(), channel, bytes);
        return true;
    }
    
    @Override
    public GameMode getGameMode() {
        try {
            return GameMode.valueOf(this.player.getGameMode().name());
        }
        catch (final IllegalArgumentException e) {
            return GameMode.SURVIVAL;
        }
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    @Override
    public void playSound(final String sound, final float volume, final float pitch) {
        this.player.playSound(this.player.getLocation(), sound, volume, pitch);
    }
    
    @Override
    public ServerContainer getServer() {
        return new SpigotServerContainer(this.player.getServer());
    }
    
    @Override
    public void spawnColoredDust(final Vector position, final double xSpread, final double ySpread, final double zSpread, final int count, final Color color) {
        if (this.player.getLocation().distance(new Location(this.player.getWorld(), position.getX(), position.getY(), position.getZ())) > 180.0) {
            return;
        }
        final Particle.DustOptions dustOptions = new Particle.DustOptions(org.bukkit.Color.fromRGB(color.getRed(), color.getGreen(), color.getBlue()), 1.5f);
        this.player.spawnParticle(Particle.REDSTONE, position.getX(), position.getY(), position.getZ(), count, xSpread, ySpread, zSpread, (double)count, (Object)dustOptions);
    }
}
