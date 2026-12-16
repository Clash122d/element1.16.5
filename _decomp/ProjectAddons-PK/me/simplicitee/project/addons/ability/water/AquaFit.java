// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import lombok.Generated;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.util.Vector;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.Ability;
import me.simplicitee.project.addons.ProjectAddons;
import java.util.Collections;
import java.util.HashSet;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import java.util.List;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Set;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class AquaFit extends WaterAbility implements AddonAbility
{
    private final long cooldown;
    private final int duration;
    private final int radius;
    private final double knockback;
    private final double damageProtection;
    private long started;
    private Block source;
    private final Set<TempBlock> shield;
    private List<Location> circle;
    private boolean waitSneaking;
    
    public AquaFit(final Player player) {
        super(player);
        this.started = System.currentTimeMillis();
        this.source = null;
        this.shield = new HashSet<TempBlock>();
        this.circle = Collections.emptyList();
        this.waitSneaking = true;
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Water.AquaFit.Cooldown");
        this.duration = ProjectAddons.instance.getConfig().getInt("Abilities.Water.AquaFit.Duration");
        this.radius = ProjectAddons.instance.getConfig().getInt("Abilities.Water.AquaFit.Radius");
        this.knockback = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.AquaFit.Knockback");
        this.damageProtection = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.AquaFit.DamageProtection");
        if (hasAbility(player, (Class)AquaFit.class)) {
            return;
        }
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        this.source = BlockSource.getWaterSourceBlock(this.player, 5.0, ClickType.LEFT_CLICK, true, false, false);
        if (this.source == null) {
            return;
        }
        playFocusWaterEffect(this.source);
        this.start();
    }
    
    public void progress() {
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.started > this.duration) {
            this.remove();
            return;
        }
        if (this.waitSneaking) {
            if (this.player.isSneaking()) {
                this.waitSneaking = false;
                this.started = System.currentTimeMillis();
            }
            playFocusWaterEffect(this.source);
            return;
        }
        this.handleKnockback();
        this.handleWaterDome();
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "AquaFit";
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "ElementCraft";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public boolean allowBreakPlants() {
        return false;
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        for (final TempBlock tempBlock : this.shield) {
            tempBlock.revertBlock();
        }
        super.remove();
    }
    
    private void handleKnockback() {
        final Location origin = this.player.getLocation();
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(origin, (double)this.radius)) {
            if (entity == this.player) {
                continue;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(this.player, "AquaFit", entity.getLocation())) {
                continue;
            }
            final double x = entity.getLocation().getX() - origin.getX();
            final double z = entity.getLocation().getZ() - origin.getZ();
            final Vector velocity = entity.getVelocity();
            velocity.setX(x);
            velocity.setZ(z);
            velocity.multiply(this.knockback);
            GeneralMethods.setVelocity(entity, velocity);
            entity.setFallDistance(0.0f);
        }
    }
    
    private void handleWaterDome() {
        if (!this.player.isSneaking()) {
            this.circle = Collections.emptyList();
            this.remove();
            return;
        }
        final List<Location> circle = GeneralMethods.getCircle(this.player.getLocation(), this.radius, 0, true, true, 0);
        if (circle.equals(this.circle)) {
            return;
        }
        this.circle = circle;
        if (!this.shield.isEmpty()) {
            for (final TempBlock tb : this.shield) {
                tb.revertBlock();
            }
            this.shield.clear();
        }
        for (final Location loc : circle) {
            if ((loc.getBlock().isLiquid() || loc.getBlock().getType().isAir()) && !TempBlockManager.isTempBlock(loc.getBlock())) {
                this.shield.add(GeneralMethods.createStaticLiquidBlock(loc.getBlock(), Material.WATER, 0, 0));
            }
        }
    }
    
    @Generated
    public double getDamageProtection() {
        return this.damageProtection;
    }
}
