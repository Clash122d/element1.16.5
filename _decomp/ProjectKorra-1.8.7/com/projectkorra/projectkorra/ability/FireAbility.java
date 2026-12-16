// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import com.projectkorra.projectkorra.ability.util.Collision;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.firebending.BlazeArc;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Sound;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.ChatColor;
import com.projectkorra.rpg.RPGMethods;
import org.bukkit.World;
import java.util.Random;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import java.util.Set;
import com.projectkorra.projectkorra.util.Information;
import org.bukkit.Location;
import java.util.Map;

public abstract class FireAbility extends ElementalAbility
{
    private static final Map<Location, Information> TEMP_FIRE;
    private static final Set<Material> IGNITABLE_MATERIALS;
    
    public FireAbility(final Player player) {
        super(player);
    }
    
    public static boolean canFireGrief() {
        return CoreAbility.getConfig().getBoolean("Properties.Fire.FireGriefing");
    }
    
    public void createTempFire(final Location loc) {
        if (loc.getBlock().getType() == Material.AIR) {
            if (!GeneralMethods.isRegionProtectedFromBuild(this.player, loc)) {
                loc.getBlock().setType(Material.FIRE);
            }
            return;
        }
        Information info = new Information();
        final long time = CoreAbility.getConfig().getLong("Properties.Fire.RevertTicks") + (long)(new Random().nextDouble() * CoreAbility.getConfig().getLong("Properties.Fire.RevertTicks"));
        if (FireAbility.TEMP_FIRE.containsKey(loc)) {
            info = FireAbility.TEMP_FIRE.get(loc);
        }
        else {
            info.setBlock(loc.getBlock());
            info.setLocation(loc);
            info.setState(loc.getBlock().getState());
        }
        info.setTime(time + System.currentTimeMillis());
        if (!GeneralMethods.isRegionProtectedFromBuild(this.player, loc)) {
            loc.getBlock().setType(Material.FIRE);
        }
        FireAbility.TEMP_FIRE.put(loc, info);
    }
    
    public static double getDayFactor() {
        return CoreAbility.getConfig().getDouble("Properties.Fire.DayFactor");
    }
    
    public static double getDayFactor(final double value, final World world) {
        if (!ElementalAbility.isDay(world)) {
            return value;
        }
        if (!GeneralMethods.hasRPG()) {
            return value * getDayFactor();
        }
        if (ElementalAbility.isSozinsComet(world)) {
            return RPGMethods.getFactor("SozinsComet") * value;
        }
        if (ElementalAbility.isLunarEclipse(world)) {
            return RPGMethods.getFactor("SolarEclipse") * value;
        }
        return value * getDayFactor();
    }
    
    public static ChatColor getSubChatColor() {
        return ChatColor.valueOf(ConfigManager.getConfig().getString("Properties.Chat.Colors.FireSub"));
    }
    
    public static boolean isIgnitable(final Block block) {
        return block != null && isIgnitable(block.getType());
    }
    
    public static boolean isIgnitable(final Material material) {
        return FireAbility.IGNITABLE_MATERIALS.contains(material);
    }
    
    @Deprecated
    public static boolean isWithinFireShield(final Location loc) {
        final List<String> list = new ArrayList<String>();
        list.add("FireShield");
        return GeneralMethods.blockAbilities(null, list, loc, 0.0);
    }
    
    public static void playCombustionSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Properties.Fire.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Properties.Fire.CombustionSound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Properties.Fire.CombustionSound.Pitch");
            Sound sound = Sound.ENTITY_FIREWORK_ROCKET_BLAST;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Properties.Fire.CombustionSound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Properties.Fire.CombustionSound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    public static void playFirebendingParticles(final Location loc, final int amount, final float xOffset, final float yOffset, final float zOffset) {
        ParticleEffect.FLAME.display(loc, xOffset, yOffset, zOffset, 0.0f, amount);
    }
    
    public static void playFirebendingSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Properties.Fire.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Properties.Fire.FireSound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Properties.Fire.FireSound.Pitch");
            Sound sound = Sound.BLOCK_FIRE_AMBIENT;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Properties.Fire.FireSound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Properties.Fire.FireSound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    public static void playLightningbendingParticle(final Location loc) {
        playLightningbendingParticle(loc, (float)Math.random(), (float)Math.random(), (float)Math.random());
    }
    
    public static void playLightningbendingParticle(final Location loc, final float xOffset, final float yOffset, final float zOffset) {
        loc.setX(loc.getX() + Math.random() * (xOffset / 2.0f - -(xOffset / 2.0f)));
        loc.setY(loc.getY() + Math.random() * (yOffset / 2.0f - -(yOffset / 2.0f)));
        loc.setZ(loc.getZ() + Math.random() * (zOffset / 2.0f - -(zOffset / 2.0f)));
        GeneralMethods.displayColoredParticle(loc, "#01E1FF");
    }
    
    public static void playLightningbendingSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Properties.Fire.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Properties.Fire.LightningSound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Properties.Fire.LightningSound.Pitch");
            Sound sound = Sound.ENTITY_CREEPER_HURT;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Properties.Fire.LightningSound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Properties.Fire.LightningSound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    public static void removeFire() {
        for (final Map.Entry<Location, Information> entry : FireAbility.TEMP_FIRE.entrySet()) {
            final Location loc = entry.getKey();
            final Information info = entry.getValue();
            if (info.getLocation().getBlock().getType() != Material.FIRE && info.getLocation().getBlock().getType() != Material.AIR) {
                revertTempFire(loc);
            }
            else {
                if (info.getBlock().getType() != Material.AIR && System.currentTimeMillis() <= info.getTime()) {
                    continue;
                }
                revertTempFire(loc);
            }
        }
    }
    
    public static void revertTempFire(final Location location) {
        if (!FireAbility.TEMP_FIRE.containsKey(location)) {
            return;
        }
        final Information info = FireAbility.TEMP_FIRE.get(location);
        if (info.getLocation().getBlock().getType() != Material.FIRE && info.getLocation().getBlock().getType() != Material.AIR) {
            if (info.getState().getType() == Material.POPPY || info.getState().getType() == Material.DANDELION) {
                final ItemStack itemStack = new ItemStack(info.getState().getData().getItemType(), 1, (short)info.getState().getRawData());
                info.getState().getBlock().getWorld().dropItemNaturally(info.getLocation(), itemStack);
            }
        }
        else {
            info.getBlock().setType(info.getState().getType());
        }
        FireAbility.TEMP_FIRE.remove(location);
    }
    
    public static void stopBending() {
        BlazeArc.removeAllCleanup();
        for (final Location loc : FireAbility.TEMP_FIRE.keySet()) {
            revertTempFire(loc);
        }
    }
    
    @Override
    public boolean isIgniteAbility() {
        return true;
    }
    
    @Override
    public boolean isExplosiveAbility() {
        return true;
    }
    
    @Override
    public Element getElement() {
        return Element.FIRE;
    }
    
    @Override
    public void handleCollision(final Collision collision) {
        super.handleCollision(collision);
        if (collision.isRemovingFirst()) {
            final ParticleEffect.ParticleData particleData = new ParticleEffect.BlockData(Material.FIRE);
            ParticleEffect.BLOCK_CRACK.display(particleData, 1.0f, 1.0f, 1.0f, 0.1f, 10, collision.getLocationFirst(), 50.0);
        }
    }
    
    public double getDayFactor(final double value) {
        return (this.player != null) ? getDayFactor(value, this.player.getWorld()) : 1.0;
    }
    
    static {
        TEMP_FIRE = new ConcurrentHashMap<Location, Information>();
        IGNITABLE_MATERIALS = new HashSet<Material>(Arrays.asList(Material.BEDROCK, Material.BOOKSHELF, Material.BRICKS, Material.CLAY, Material.BRICK, Material.COAL_ORE, Material.COBBLESTONE, Material.DIAMOND_ORE, Material.DIAMOND_BLOCK, Material.DIRT, Material.END_STONE, Material.REDSTONE_ORE, Material.GOLD_BLOCK, Material.GRAVEL, Material.GRASS_BLOCK, Material.RED_MUSHROOM, Material.BROWN_MUSHROOM, Material.LAPIS_BLOCK, Material.LAPIS_ORE, Material.OAK_LOG, Material.MOSSY_COBBLESTONE, Material.MYCELIUM, Material.NETHER_BRICK, Material.NETHERRACK, Material.OBSIDIAN, Material.REDSTONE_ORE, Material.SAND, Material.SANDSTONE, Material.STONE, Material.SOUL_SAND, Material.OAK_WOOD, Material.WHITE_WOOL, Material.OAK_LEAVES, Material.ACACIA_LEAVES, Material.MELON, Material.PUMPKIN, Material.JACK_O_LANTERN, Material.NOTE_BLOCK, Material.GLOWSTONE, Material.IRON_BLOCK, Material.DISPENSER, Material.SPONGE, Material.IRON_ORE, Material.GOLD_ORE, Material.COAL_BLOCK, Material.CRAFTING_TABLE, Material.HAY_BLOCK, Material.REDSTONE_LAMP, Material.EMERALD_ORE, Material.EMERALD_BLOCK, Material.REDSTONE_BLOCK, Material.QUARTZ_BLOCK, Material.NETHER_QUARTZ_ORE, Material.TERRACOTTA, Material.WHITE_TERRACOTTA));
    }
}
