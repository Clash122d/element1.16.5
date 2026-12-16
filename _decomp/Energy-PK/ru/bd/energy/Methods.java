// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy;

import org.bukkit.plugin.Plugin;
import org.bukkit.SoundCategory;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import java.lang.reflect.Field;
import org.bukkit.inventory.meta.ItemMeta;
import com.mojang.authlib.properties.Property;
import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.binary.Base64;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.entity.FallingBlock;
import org.bukkit.Particle;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import ru.bd.energy.listener.Handler;
import org.bukkit.util.Vector;
import org.bukkit.material.MaterialData;
import org.bukkit.block.Container;
import org.bukkit.block.Block;
import java.util.Random;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Iterator;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.Location;

public class Methods
{
    public static LivingEntity getAffected(final Location loc, final double radii, final Player player) {
        LivingEntity e = null;
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(loc, radii)) {
            if (entity instanceof LivingEntity && entity.getUniqueId() != player.getUniqueId() && entity.getType() != EntityType.ARMOR_STAND && entity.getType() != EntityType.VILLAGER && entity instanceof LivingEntity) {
                e = (LivingEntity)entity;
            }
        }
        return e;
    }
    
    public static void displayParticle(final Location loc, final double r, final double g, final double b) {
        ParticleEffect.REDSTONE.display((float)r, (float)g, (float)b, 1.0f, 1, loc, 257.0);
    }
    
    public static void explodeWithTempBlocks(final Ability ability, final Location loc, final double radius, final long revertTime) {
        final Random rnd = new Random();
        for (final Block block : GeneralMethods.getBlocksAroundPoint(loc, radius)) {
            if (GeneralMethods.isRegionProtectedFromBuild(ability, block.getLocation())) {
                continue;
            }
            if (block.getState() instanceof Container) {
                continue;
            }
            if (!isBlockCanExplode(block)) {
                continue;
            }
            if (rnd.nextInt(10) < 5) {
                continue;
            }
            final FallingBlock fallingBlock = loc.getWorld().spawnFallingBlock(loc, new MaterialData(block.getType()));
            fallingBlock.setDropItem(false);
            fallingBlock.setHurtEntities(false);
            fallingBlock.setVelocity(new Vector(rnd.nextDouble() * 2.0 - 1.0, rnd.nextDouble() * 2.0 - 1.0, rnd.nextDouble() * 2.0 - 1.0));
            Handler.addFallingBlock(fallingBlock);
            final TempBlock tempBlock = TempBlockManager.createTempBlock(block, Material.AIR);
            tempBlock.setRevertTime(revertTime);
        }
        loc.getWorld().spawnParticle(Particle.EXPLOSION_LARGE, loc, 2);
    }
    
    public static Location getRandomLocation(final Location location, final double xRadius, final double yRadius, final double zRadius) {
        final Location result = location.clone();
        result.add(new Vector(getRandomValue(xRadius), getRandomValue(yRadius), getRandomValue(zRadius)));
        return result;
    }
    
    public static Location getRandomLocation(final Location location, final double radius) {
        return getRandomLocation(location, radius, radius, radius);
    }
    
    public static float getRandomValue(final double range) {
        return (float)(-range + Math.random() * (range - -range));
    }
    
    public static List<Location> getSphere(final float radius, final Location location, final int rayStep, final double counter) {
        final List<Location> result = new ArrayList<Location>();
        for (float pitch = -90.0f; pitch <= 90.0f; pitch += rayStep) {
            for (float yaw = -180.0f; yaw <= 180.0f; yaw += rayStep) {
                result.addAll(rayCast(pitch, yaw, radius, counter, location));
            }
        }
        return result;
    }
    
    public static List<Location> rayCast(float pitch, float yaw, final float distance, final double counter, final Location location) {
        pitch = -pitch * 0.0174f;
        yaw = -yaw * 0.0174f;
        final List<Location> result = new ArrayList<Location>();
        for (float c = 0.0f; c < distance; c += (float)counter) {
            final double cc = c - Math.abs(pitch) * (c / 1.566);
            double x = cc * Math.sin(yaw);
            double y = c * Math.sin(pitch);
            double z = cc * Math.cos(yaw);
            x += location.getX();
            y += location.getY();
            z += location.getZ();
            result.add(new Location(location.getWorld(), x, y, z));
        }
        return result;
    }
    
    public static ItemStack getSkullByUrl(final String url) {
        final ItemStack skull = new ItemStack(Material.PLAYER_HEAD, 1);
        final SkullMeta skullMeta = (SkullMeta)skull.getItemMeta();
        final GameProfile profile = new GameProfile(UUID.randomUUID(), (String)null);
        final byte[] encodedData = Base64.encodeBase64(String.format("{textures:{SKIN:{url:\"%s\"}}}", url).getBytes());
        profile.getProperties().put((Object)"textures", (Object)new Property("textures", new String(encodedData)));
        Field profileField = null;
        try {
            profileField = skullMeta.getClass().getDeclaredField("profile");
        }
        catch (final NoSuchFieldException | SecurityException e) {
            e.printStackTrace();
        }
        assert profileField != null;
        profileField.setAccessible(true);
        try {
            profileField.set(skullMeta, profile);
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
        }
        skull.setItemMeta((ItemMeta)skullMeta);
        return skull;
    }
    
    public static void playSound(final Sound sound, final Location location) {
        Bukkit.getOnlinePlayers().stream().filter(player -> player.getLocation().getWorld().equals(location.getWorld())).filter(player -> player.getLocation().distance(location) <= 25.0).forEach(player -> player.playSound(location, sound, SoundCategory.NEUTRAL, 1.0f, 0.0f));
    }
    
    public static void playSound(final Sound sound, final Location location, final long duration) {
        playSound(sound, location);
        Bukkit.getScheduler().runTaskLater((Plugin)Energy.plugin, () -> Bukkit.getOnlinePlayers().stream().filter(player -> player.getLocation().getWorld().equals(location.getWorld())).filter(player -> player.getLocation().distance(location) <= 25.0).forEach(player -> player.stopSound(sound, SoundCategory.NEUTRAL)), duration / 50L);
    }
    
    public static void stopSound(final Sound sound) {
        Bukkit.getOnlinePlayers().forEach(player -> player.stopSound(sound));
    }
    
    public static void spawnDarkPurpleParticles(final Location loc) {
        displayParticle(loc, 0.5, 0.0, 1.0);
    }
    
    public static boolean isBlockCanExplode(final Block block) {
        return !block.isLiquid() && !block.getType().equals((Object)Material.AIR) && !block.getType().equals((Object)Material.BEDROCK) && !block.getType().equals((Object)Material.OBSIDIAN) && !block.getType().equals((Object)Material.NETHER_PORTAL) && !block.getType().equals((Object)Material.END_PORTAL) && !block.getType().equals((Object)Material.ENDER_CHEST) && !block.getType().equals((Object)Material.END_PORTAL_FRAME) && !block.getType().equals((Object)Material.BARRIER);
    }
}
