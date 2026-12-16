// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.util.HashMap;
import lombok.Generated;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Material;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.Map;

public enum ParticleEffect
{
    EXPLOSION_NORMAL("EXPLOSION_NORMAL", 0, -1), 
    EXPLODE("EXPLOSION_NORMAL", 0, -1), 
    EXPLOSION_LARGE("EXPLOSION_LARGE", 1, -1), 
    LARGE_EXPLODE("EXPLOSION_LARGE", 1, -1), 
    EXPLOSION_HUGE("EXPLOSION_HUGE", 2, -1), 
    HUGE_EXPLOSION("EXPLOSION_HUGE", 2, -1), 
    FIREWORKS_SPARK("FIREWORKS_SPARK", 3, -1), 
    WATER_BUBBLE("BUBBLE_POP", 4, -1, false, true), 
    BUBBLE("BUBBLE_POP", 4, -1, false, true), 
    WATER_SPLASH("WATER_SPLASH", 5, -1), 
    SPLASH("WATER_SPLASH", 5, -1), 
    WATER_WAKE("WATER_WAKE", 6, 7), 
    WAKE("WATER_WAKE", 6, 7), 
    SUSPENDED("SUSPENDED", 7, -1, false, true), 
    SUSPEND("SUSPENDED", 7, -1, false, true), 
    SUSPENDED_DEPTH("SUSPENDED_DEPTH", 8, -1), 
    DEPTH_SUSPEND("SUSPENDED_DEPTH", 8, -1), 
    CRIT("CRIT", 9, -1), 
    CRIT_MAGIC("CRIT_MAGIC", 10, -1), 
    MAGIC_CRIT("CRIT_MAGIC", 10, -1), 
    SMOKE_NORMAL("SMOKE_NORMAL", 11, -1), 
    SMOKE("SMOKE_NORMAL", 11, -1), 
    SMOKE_LARGE("SMOKE_LARGE", 12, -1), 
    LARGE_SMOKE("SMOKE_LARGE", 12, -1), 
    SPELL("SPELL", 13, -1), 
    SPELL_INSTANT("SPELL_INSTANT", 14, -1), 
    INSTANT_SPELL("SPELL_INSTANT", 14, -1), 
    SPELL_MOB("SPELL_MOB", 15, -1), 
    MOB_SPELL("SPELL_MOB", 15, -1), 
    SPELL_MOB_AMBIENT("SPELL_MOB_AMBIENT", 16, -1), 
    MOB_SPELL_AMBIENT("SPELL_MOB_AMBIENT", 16, -1), 
    SPELL_WITCH("SPELL_WITCH", 17, -1), 
    WITCH_MAGIC("SPELL_WITCH", 17, -1), 
    DRIP_WATER("DRIP_WATER", 18, -1), 
    DRIP_LAVA("DRIP_LAVA", 19, -1), 
    VILLAGER_ANGRY("VILLAGER_ANGRY", 20, -1), 
    ANGRY_VILLAGER("VILLAGER_ANGRY", 20, -1), 
    VILLAGER_HAPPY("VILLAGER_HAPPY", 21, -1), 
    HAPPY_VILLAGER("VILLAGER_HAPPY", 21, -1), 
    TOWN_AURA("TOWN_AURA", 22, -1), 
    NOTE("NOTE", 23, -1), 
    PORTAL("PORTAL", 24, -1), 
    ENCHANTMENT_TABLE("ENCHANTMENT_TABLE", 25, -1), 
    FLAME("FLAME", 26, -1), 
    LAVA("LAVA", 27, -1), 
    FOOTSTEP("FOOTSTEP", 28, -1), 
    CLOUD("CLOUD", 29, -1), 
    REDSTONE("REDSTONE", 30, -1, true), 
    RED_DUST("REDSTONE", 30, -1, true), 
    SNOWBALL("ITEM_SNOWBALL", 31, -1), 
    SNOWBALL_POOF("ITEM_SNOWBALL", 31, -1), 
    SNOW_SHOVEL("SNOW_SHOVEL", 32, -1), 
    SLIME("SLIME", 33, -1), 
    HEART("HEART", 34, -1), 
    BARRIER("BARRIER", 35, 8), 
    ITEM_CRACK("ITEM_CRACK", 36, -1, true), 
    BLOCK_CRACK("BLOCK_CRACK", 37, -1, true), 
    BLOCK_DUST("BLOCK_DUST", 38, 7, true), 
    WATER_DROP("WATER_DROP", 39, 8), 
    ITEM_TAKE("ITEM_TAKE", 40, 8), 
    MOB_APPEARANCE("MOB_APPEARANCE", 41, 8), 
    END_ROD("END_ROD", 43, 9), 
    DRAGON_BREATH("DRAGON_BREATH", 42, 9), 
    DAMAGE_INDICATOR("DAMAGE_INDICATOR", 44, 9), 
    SWEEP("SWEEP_ATTACK", 45, 9), 
    FALLING_DUST("FALLING_DUST", 46, 10, true), 
    TOTEM("TOTEM_OF_UNDYING", 47, 11), 
    SPIT("SPIT", 48, 11);
    
    private static final Map<String, ParticleEffect> NAME_MAP;
    private static final Map<Integer, ParticleEffect> ID_MAP;
    private final String name;
    private final int id;
    private final int requiredVersion;
    private final boolean requiresData;
    private final boolean requiresWater;
    
    private ParticleEffect(final String name, final int id, final int requiredVersion, final boolean requiresData, final boolean requiresWater) {
        this.name = name;
        this.id = id;
        this.requiredVersion = requiredVersion;
        this.requiresData = requiresData;
        this.requiresWater = requiresWater;
    }
    
    private ParticleEffect(final String name, final int id, final int requiredVersion, final boolean requiresData) {
        this(name, id, requiredVersion, requiresData, false);
    }
    
    private ParticleEffect(final String name, final int id, final int requiredVersion) {
        this(name, id, requiredVersion, false);
    }
    
    public static ParticleEffect fromName(final String name) {
        for (final Map.Entry<String, ParticleEffect> entry : ParticleEffect.NAME_MAP.entrySet()) {
            if (!entry.getKey().equalsIgnoreCase(name)) {
                continue;
            }
            return entry.getValue();
        }
        return null;
    }
    
    public static ParticleEffect fromId(final int id) {
        for (final Map.Entry<Integer, ParticleEffect> entry : ParticleEffect.ID_MAP.entrySet()) {
            if (entry.getKey() != id) {
                continue;
            }
            return entry.getValue();
        }
        return null;
    }
    
    private static boolean isWater(final Location location) {
        return location.getBlock().getType() == Material.WATER;
    }
    
    public boolean isSupported() {
        return true;
    }
    
    public void display(final float red, final float green, final float blue, final float speed, final int amount, final Location center, final double range) {
        if (this.requiresWater && !isWater(center)) {
            throw new IllegalArgumentException("There is no water at the center location");
        }
        Particle.DustOptions dustOptions = null;
        final Particle particle = Particle.valueOf(this.name);
        if (particle == Particle.REDSTONE) {
            final int r = Math.min(255, (int)(red * 255.0f));
            final int g = Math.min(255, (int)(green * 255.0f));
            final int b = Math.min(255, (int)(blue * 255.0f));
            dustOptions = new Particle.DustOptions(Color.fromRGB(r, g, b), 1.0f);
        }
        for (final Player player : center.getWorld().getPlayers()) {
            if (player.getLocation().distance(center) <= range) {
                if (dustOptions == null) {
                    player.spawnParticle(particle, center, amount, (double)red, (double)green, (double)blue, (double)speed);
                }
                else {
                    player.spawnParticle(particle, center, amount, (Object)dustOptions);
                }
            }
        }
    }
    
    public void display(final Location center, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int amount) {
        this.display(offsetX, offsetY, offsetZ, speed, amount, center, 256.0);
    }
    
    public void display(final float red, final float green, final float blue, final float speed, final int amount, final Location center, final List<Player> players) {
        if (this.requiresWater && !isWater(center)) {
            throw new IllegalArgumentException("There is no water at the center location");
        }
        Particle.DustOptions dustOptions = null;
        final Particle particle = Particle.valueOf(this.name);
        if (particle == Particle.REDSTONE) {
            final int r = Math.min(255, (int)(red * 255.0f));
            final int g = Math.min(255, (int)(green * 255.0f));
            final int b = Math.min(255, (int)(blue * 255.0f));
            dustOptions = new Particle.DustOptions(Color.fromRGB(r, g, b), 1.0f);
        }
        for (final Player player : players) {
            if (dustOptions == null) {
                player.spawnParticle(particle, center, amount, (double)red, (double)green, (double)blue, (double)speed);
            }
            else {
                player.spawnParticle(particle, center, amount, (Object)dustOptions);
            }
        }
    }
    
    public void display(final Vector direction, final float speed, final Location center, final double range) {
        if (this.requiresWater && !isWater(center)) {
            throw new IllegalArgumentException("There is no water at the center location");
        }
        final Particle particle = Particle.valueOf(this.name);
        for (final Player player : center.getWorld().getPlayers()) {
            if (player.getLocation().distance(center) <= range) {
                player.spawnParticle(particle, center, 0, direction.getX(), direction.getY(), direction.getZ(), (double)speed);
            }
        }
    }
    
    public void display(final Vector direction, final float speed, final Location center, final List<Player> players) {
        if (this.requiresWater && !isWater(center)) {
            throw new IllegalArgumentException("There is no water at the center location");
        }
        final Particle particle = Particle.valueOf(this.name);
        for (final Player player : players) {
            player.spawnParticle(particle, center, 1, direction.getX(), direction.getY(), direction.getZ(), (double)speed);
        }
    }
    
    public void display(final ParticleData data, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int amount, final Location center, final double range) {
        if (!this.requiresData) {
            throw new IllegalArgumentException("This particle effect does not require additional data");
        }
        final Particle particle = Particle.valueOf(this.name);
        Object materialData = null;
        if (data instanceof ItemData) {
            materialData = new ItemStack(data.getMaterial());
        }
        else if (data instanceof BlockData) {
            materialData = data.getMaterial().createBlockData();
        }
        for (final Player player : center.getWorld().getPlayers()) {
            if (player.getLocation().distance(center) <= range) {
                player.spawnParticle(particle, center, amount, (double)offsetX, (double)offsetY, (double)offsetZ, (double)speed, materialData);
            }
        }
    }
    
    public void display(final ParticleData data, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int amount, final Location center, final List<Player> players) {
        if (!this.requiresData) {
            throw new IllegalArgumentException("This particle effect does not require additional data");
        }
        final Particle particle = Particle.valueOf(this.name);
        Object materialData = null;
        if (data instanceof ItemData) {
            materialData = new ItemStack(data.getMaterial());
        }
        else if (data instanceof BlockData) {
            materialData = data.getMaterial().createBlockData();
        }
        for (final Player player : players) {
            player.spawnParticle(particle, center, amount, (double)offsetX, (double)offsetY, (double)offsetZ, (double)speed, materialData);
        }
    }
    
    public void display(final ParticleData data, final Vector direction, final float speed, final Location center, final double range) {
        if (!this.requiresData) {
            throw new IllegalArgumentException("This particle effect does not require additional data");
        }
        final Particle particle = Particle.valueOf(this.name);
        Object materialData = null;
        if (data instanceof ItemData) {
            materialData = new ItemStack(data.getMaterial());
        }
        else if (data instanceof BlockData) {
            materialData = data.getMaterial().createBlockData();
        }
        for (final Player player : center.getWorld().getPlayers()) {
            if (player.getLocation().distance(center) <= range) {
                player.spawnParticle(particle, center, 0, direction.getX(), direction.getY(), direction.getZ(), (double)speed, materialData);
            }
        }
    }
    
    public void display(final ParticleData data, final Vector direction, final float speed, final Location center, final List<Player> players) {
        if (!this.requiresData) {
            throw new IllegalArgumentException("This particle effect does not require additional data");
        }
        final Particle particle = Particle.valueOf(this.name);
        Object materialData = null;
        if (data instanceof ItemData) {
            materialData = new ItemStack(data.getMaterial());
        }
        else if (data instanceof BlockData) {
            materialData = data.getMaterial().createBlockData();
        }
        for (final Player player : players) {
            player.spawnParticle(particle, center, 0, direction.getX(), direction.getY(), direction.getZ(), (double)speed, materialData);
        }
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public int getId() {
        return this.id;
    }
    
    @Generated
    public int getRequiredVersion() {
        return this.requiredVersion;
    }
    
    @Generated
    public boolean isRequiresData() {
        return this.requiresData;
    }
    
    @Generated
    public boolean isRequiresWater() {
        return this.requiresWater;
    }
    
    static {
        NAME_MAP = new HashMap<String, ParticleEffect>();
        ID_MAP = new HashMap<Integer, ParticleEffect>();
        for (final ParticleEffect effect : values()) {
            ParticleEffect.NAME_MAP.put(effect.name, effect);
            ParticleEffect.ID_MAP.put(effect.id, effect);
        }
    }
    
    public abstract static class ParticleData
    {
        private final Material material;
        
        public ParticleData(final Material material) {
            this.material = material;
        }
        
        public Material getMaterial() {
            return this.material;
        }
    }
    
    public static final class ItemData extends ParticleData
    {
        public ItemData(final Material material) {
            super(material);
        }
        
        public ItemData(final Material material, final byte data) {
            super(material);
        }
    }
    
    public static final class BlockData extends ParticleData
    {
        public BlockData(final Material material) throws IllegalArgumentException {
            super(material);
            if (!material.isBlock()) {
                throw new IllegalArgumentException("The material is not a block");
            }
        }
        
        public BlockData(final Material material, final byte data) {
            super(material);
            if (!material.isBlock()) {
                throw new IllegalArgumentException("The material is not a block");
            }
        }
    }
}
