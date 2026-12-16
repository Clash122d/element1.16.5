// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api;

import org.bukkit.entity.LivingEntity;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.bukkit.Material;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import org.bukkit.World;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Zombie;
import org.bukkit.inventory.ItemStack;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.File;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.entity.Entity;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.compat.Compat;
import org.bukkit.Location;

public abstract class PlatformHelper
{
    public abstract void playParticleEffect(final Location p0, final String p1, final float p2, final float p3, final float p4, final float p5, final int p6, final int p7, final Compat<Object> p8);
    
    public void playParticleEffect(final Location location, final String effect, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int count, final int radius) {
        this.playParticleEffect(location, effect, offsetX, offsetY, offsetZ, speed, count, radius, null);
    }
    
    public abstract void playParticleEffect(final Player p0, final Location p1, final String p2, final float p3, final float p4, final float p5, final float p6, final int p7, final int p8, final Compat<Object> p9);
    
    public void playParticleEffect(final Player player, final Location location, final String effect, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int count, final int radius) {
        this.playParticleEffect(player, location, effect, offsetX, offsetY, offsetZ, speed, count, radius, null);
    }
    
    public abstract boolean canSpawn(final Location p0, final MyPetMinecraftEntity p1);
    
    public abstract String getPlayerLanguage(final Player p0);
    
    public abstract TagCompound entityToTag(final Entity p0);
    
    public abstract void applyTagToEntity(final TagCompound p0, final Entity p1);
    
    public String getCommandSenderLanguage(final CommandSender sender) {
        String lang = "en";
        if (sender instanceof Player) {
            lang = this.getPlayerLanguage((Player)sender);
        }
        return lang;
    }
    
    public void sendMessage(final Player player, final String Message) {
        if (player != null && player.isOnline()) {
            player.sendMessage(Message);
        }
    }
    
    public boolean copyResource(final Plugin plugin, final String ressource, final File destination) {
        try {
            final InputStream template = plugin.getResource(ressource);
            final OutputStream out = new FileOutputStream(destination);
            final byte[] buf = new byte[1024];
            int len;
            while ((len = template.read(buf)) > 0) {
                out.write(buf, 0, len);
            }
            template.close();
            out.close();
            return true;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public abstract TagCompound itemStackToCompund(final ItemStack p0);
    
    public abstract ItemStack compundToItemStack(final TagCompound p0);
    
    public abstract void sendMessageRaw(final Player p0, final String p1);
    
    public abstract void sendMessageActionBar(final Player p0, final String p1);
    
    public abstract void addZombieTargetGoal(final Zombie p0);
    
    public abstract boolean comparePlayerWithEntity(final MyPetPlayer p0, final Object p1);
    
    public abstract boolean isEquipment(final ItemStack p0);
    
    public abstract String getVanillaName(final ItemStack p0);
    
    public abstract void doPickupAnimation(final Entity p0, final Entity p1);
    
    public abstract Entity getEntity(final int p0, final World p1);
    
    public double distanceSquared(final Location a, final Location b) {
        if (!a.getWorld().equals((Object)b.getWorld())) {
            return Double.MAX_VALUE;
        }
        return a.distanceSquared(b);
    }
    
    public double distance(final Location a, final Location b) {
        if (!a.getWorld().equals((Object)b.getWorld())) {
            return Double.MAX_VALUE;
        }
        return Math.sqrt(this.distanceSquared(a, b));
    }
    
    public Material getMaterial(final MaterialHolder materialHolder) {
        return Material.matchMaterial(materialHolder.getId().toUpperCase());
    }
    
    public abstract void strikeLightning(final Location p0, final float p1);
    
    public boolean compareBlockPositions(final Location a, final Location b) {
        return a.getBlockX() == b.getBlockX() && a.getBlockY() == b.getBlockY() && a.getBlockZ() == b.getBlockZ();
    }
    
    public boolean isSpigot() {
        try {
            Class.forName("org.spigotmc.SpigotConfig");
            return true;
        }
        catch (final Throwable throwable) {
            return false;
        }
    }
    
    public Entity getEntityByUUID(final UUID uuid) {
        return Bukkit.getEntity(uuid);
    }
    
    public abstract String getLastDamageSource(final LivingEntity p0);
    
    public abstract String itemstackToString(final ItemStack p0);
    
    public abstract boolean gameruleDoDeathMessages(final LivingEntity p0);
    
    public boolean doStackWalking(final Class leClass, final int oldDepth) {
        return false;
    }
}
