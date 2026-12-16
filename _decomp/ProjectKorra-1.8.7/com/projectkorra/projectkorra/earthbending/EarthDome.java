// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending;

import java.util.ArrayList;
import java.util.List;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockFace;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.HashSet;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.util.Set;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthDome extends EarthAbility
{
    public Location center;
    public double radius;
    public int height;
    public Set<Block> checked;
    public Set<Block> corners;
    
    public EarthDome(final Player player, final Location center) {
        super(player);
        this.checked = new HashSet<Block>();
        this.corners = new HashSet<Block>();
        if (this.bPlayer.isOnCooldown("EarthDome")) {
            return;
        }
        this.center = center;
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthDome.Radius");
        this.height = CoreAbility.getConfig().getInt("Abilities.Earth.EarthDome.Height");
        for (int i = 0; i < 2; ++i) {
            for (final Location check : this.getCircle(center, this.radius + i, 10.0)) {
                Block b = check.getBlock();
                if (this.checked.contains(b)) {
                    continue;
                }
                b = this.getAppropriateBlock(b);
                if (b == null) {
                    continue;
                }
                new RaiseEarth(player, b.getLocation(), Math.round((float)(this.height - i)));
                this.checked.add(b);
            }
        }
        this.bPlayer.addCooldown("EarthDome", this.getCooldown());
    }
    
    public EarthDome(final Player player) {
        this(player, player.getLocation().clone().subtract(0.0, 1.0, 0.0));
    }
    
    private Block getAppropriateBlock(final Block block) {
        if (!GeneralMethods.isSolid(block.getRelative(BlockFace.UP)) && GeneralMethods.isSolid(block)) {
            return block;
        }
        final Block top = GeneralMethods.getTopBlock(block.getLocation(), 2);
        if (GeneralMethods.isSolid(top.getRelative(BlockFace.UP))) {
            return null;
        }
        return top;
    }
    
    private List<Location> getCircle(final Location center, final double radius, double interval) {
        final List<Location> result = new ArrayList<Location>();
        interval = Math.toRadians(Math.abs(interval));
        for (double theta = 0.0; theta < 6.283185307179586; theta += interval) {
            final double x = Math.cos(theta) * (radius + Math.random() / 3.1);
            final double z = Math.sin(theta) * (radius + Math.random() / 3.1);
            result.add(center.clone().add(x, 0.0, z));
        }
        return result;
    }
    
    @Override
    public void progress() {
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return CoreAbility.getConfig().getLong("Abilities.Earth.EarthDome.Cooldown");
    }
    
    @Override
    public String getName() {
        return "EarthDomeHidden";
    }
    
    @Override
    public Location getLocation() {
        return this.center;
    }
    
    @Override
    public boolean isHiddenAbility() {
        return true;
    }
}
