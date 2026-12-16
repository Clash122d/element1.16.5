// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import java.util.Set;
import java.util.List;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.Collection;
import java.util.HashSet;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import java.util.ArrayList;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.Block;
import java.util.Map;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterBubble extends WaterAbility
{
    private static long clickDuration;
    private static double maxRadius;
    private static double speed;
    private static boolean requireAir;
    private final Map<Block, BlockData> waterOrigins;
    private boolean isShift;
    private double radius;
    private boolean removing;
    private Location location;
    private long lastActivation;
    
    public WaterBubble(final Player player, final boolean isShift) {
        super(player);
        this.waterOrigins = new ConcurrentHashMap<Block, BlockData>();
        this.removing = false;
        this.setFields();
        if (CoreAbility.hasAbility(player, this.getClass())) {
            final WaterBubble bubble = CoreAbility.getAbility(player, this.getClass());
            if (bubble.location.getWorld().equals(player.getWorld()) && bubble.location.distanceSquared(player.getLocation()) < WaterBubble.maxRadius * WaterBubble.maxRadius) {
                if (bubble.removing) {
                    bubble.removing = false;
                }
                bubble.location = player.getLocation();
                bubble.isShift = isShift;
                bubble.lastActivation = System.currentTimeMillis();
                return;
            }
            bubble.removing = true;
        }
        else if (WaterBubble.requireAir && (player.getEyeLocation().getBlock().getType().isSolid() || player.getEyeLocation().getBlock().isLiquid())) {
            return;
        }
        if (!this.bPlayer.canBend(this)) {
            return;
        }
        this.radius = 0.0;
        this.isShift = isShift;
        this.location = player.getLocation();
        this.lastActivation = System.currentTimeMillis();
        this.start();
    }
    
    public static boolean isAir(final Block block) {
        for (final WaterBubble bubble : CoreAbility.getAbilities(WaterBubble.class)) {
            if (bubble.waterOrigins.containsKey(block)) {
                return false;
            }
        }
        return true;
    }
    
    public void setFields() {
        WaterBubble.clickDuration = ConfigManager.defaultConfig.get().getLong("Abilities.Water.WaterBubble.ClickDuration");
        WaterBubble.maxRadius = ConfigManager.defaultConfig.get().getDouble("Abilities.Water.WaterBubble.Radius");
        WaterBubble.speed = ConfigManager.defaultConfig.get().getDouble("Abilities.Water.WaterBubble.Speed");
        WaterBubble.requireAir = ConfigManager.defaultConfig.get().getBoolean("Abilities.Water.WaterBubble.MustStartAboveWater");
    }
    
    @Override
    public String getName() {
        return "WaterBubble";
    }
    
    @Override
    public void progress() {
        if (this.isRemoved()) {
            return;
        }
        if (!this.bPlayer.canBend(this) || (this.isShift && !this.player.isSneaking()) || !this.location.getWorld().equals(this.player.getWorld())) {
            this.removing = true;
        }
        if (System.currentTimeMillis() - this.lastActivation > WaterBubble.clickDuration && !this.isShift) {
            this.removing = true;
        }
        if (this.removing) {
            this.radius -= WaterBubble.speed;
            if (this.radius <= 0.1) {
                this.radius = 0.1;
                this.remove();
            }
        }
        else {
            this.radius += WaterBubble.speed;
            if (this.radius > WaterBubble.maxRadius) {
                this.radius = WaterBubble.maxRadius;
            }
        }
        final List<Block> list = new ArrayList<Block>();
        if (this.radius < WaterBubble.maxRadius || !this.location.getBlock().equals(this.player.getLocation().getBlock())) {
            for (double x = -this.radius; x < this.radius; x += 0.5) {
                for (double y = -this.radius; y < this.radius; y += 0.5) {
                    for (double z = -this.radius; z < this.radius; z += 0.5) {
                        if (x * x + y * y + z * z <= this.radius * this.radius) {
                            final Block b = this.location.add(x, y, z).getBlock();
                            if (!this.waterOrigins.containsKey(b) && (b.getType() == Material.WATER || b.getType() == Material.WATER)) {
                                if (!TempBlockManager.isTempBlock(b)) {
                                    this.waterOrigins.put(b, b.getBlockData());
                                }
                                b.setType(Material.AIR, false);
                            }
                            list.add(b);
                            this.location.subtract(x, y, z);
                        }
                    }
                }
            }
            final Set<Block> set = new HashSet<Block>(this.waterOrigins.keySet());
            final List<Block> list2 = list;
            final Set<Block> obj = set;
            Objects.requireNonNull(obj);
            list2.forEach(obj::remove);
            for (final Block b2 : set) {
                if (b2.getType() != Material.AIR) {
                    continue;
                }
                b2.setBlockData((BlockData)this.waterOrigins.remove(b2), false);
            }
        }
        this.location = this.player.getLocation();
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public void remove() {
        super.remove();
        for (final Block b : this.waterOrigins.keySet()) {
            if (b.getType() != Material.AIR) {
                continue;
            }
            b.setBlockData((BlockData)this.waterOrigins.get(b), false);
        }
    }
    
    static {
        WaterBubble.requireAir = false;
    }
}
