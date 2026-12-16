// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import lombok.Generated;
import org.bukkit.util.Vector;
import org.bukkit.Sound;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.Location;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Particle;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.Ability;
import me.simplicitee.project.addons.ProjectAddons;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.awt.Color;
import java.util.List;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.IceAbility;

public class IceSpit extends IceAbility implements AddonAbility
{
    private final long cooldown;
    private final int chargeTime;
    private final int duration;
    private final int maxShots;
    private final int radius;
    private final double damage;
    private final double hitbox;
    private final double speed;
    private List<Color> gradient;
    private Color useColor;
    private boolean charging;
    private long chargeStartTime;
    private Block source;
    private final List<IceProjectile> projectiles;
    private int shots;
    private int ticks;
    
    public IceSpit(final Player player) {
        super(player);
        this.charging = true;
        this.source = null;
        this.projectiles = new ArrayList<IceProjectile>();
        this.shots = 0;
        this.ticks = 0;
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Ice.IceSpit.Cooldown");
        this.chargeTime = ProjectAddons.instance.getConfig().getInt("Abilities.Ice.IceSpit.ChargeTime");
        this.duration = ProjectAddons.instance.getConfig().getInt("Abilities.Ice.IceSpit.Duration");
        this.maxShots = ProjectAddons.instance.getConfig().getInt("Abilities.Ice.IceSpit.MaxShots");
        this.radius = ProjectAddons.instance.getConfig().getInt("Abilities.Ice.IceSpit.Radius");
        this.damage = ProjectAddons.instance.getConfig().getInt("Abilities.Ice.IceSpit.Damage");
        this.hitbox = ProjectAddons.instance.getConfig().getInt("Abilities.Ice.IceSpit.Hitbox");
        this.speed = ProjectAddons.instance.getConfig().getInt("Abilities.Ice.IceSpit.Speed");
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (hasAbility(player, (Class)IceSpit.class)) {
            return;
        }
        this.source = this.getCurrentWaterSource();
        if (this.source == null) {
            return;
        }
        playFocusWaterEffect(this.source);
        this.gradient = createGradient(Color.CYAN, Color.BLUE, this.chargeTime / 50);
        this.useColor = this.gradient.get(this.gradient.size() - 1);
        this.start();
    }
    
    public void progress() {
        ++this.ticks;
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.charging) {
            if (!this.player.isSneaking()) {
                super.remove();
                return;
            }
            if (this.getCurrentWaterSource() == null) {
                this.remove();
                return;
            }
            if (this.ticks >= this.chargeTime / 50) {
                this.charging = false;
                this.chargeStartTime = System.currentTimeMillis();
                final Location loc = this.getEyeLocation();
                loc.getWorld().spawnParticle(Particle.SNOWBALL, loc, 20);
                return;
            }
            playFocusWaterEffect(this.source);
            GeneralMethods.displayColoredParticle(this.getEyeLocation(), (Color)this.gradient.get(this.ticks));
        }
        else {
            if (System.currentTimeMillis() - this.chargeStartTime > this.duration) {
                this.remove();
                return;
            }
            if (this.shots < this.maxShots) {
                GeneralMethods.displayColoredParticle(this.getEyeLocation(), this.useColor);
            }
            this.handleProjectiles();
        }
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "IceSpit";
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
        super.remove();
    }
    
    private Block getCurrentWaterSource() {
        return BlockSource.getWaterSourceBlock(this.player, 5.0, ClickType.SHIFT_DOWN, true, false, false);
    }
    
    private Location getEyeLocation() {
        final Location eye = this.player.getEyeLocation();
        return eye.clone().add(eye.getDirection().clone().normalize().multiply(0.3));
    }
    
    private void handleProjectiles() {
        final Iterator<IceProjectile> iterator = this.projectiles.iterator();
        while (iterator.hasNext()) {
            final IceProjectile projectile = iterator.next();
            if (projectile.handle()) {
                continue;
            }
            iterator.remove();
        }
        if (this.shots >= this.maxShots && this.projectiles.isEmpty()) {
            this.remove();
        }
    }
    
    public void addProjectile() {
        if (this.charging) {
            return;
        }
        if (this.shots >= this.maxShots) {
            return;
        }
        ++this.shots;
        final Location location = this.player.getEyeLocation();
        final Vector direction = location.getDirection().clone().normalize().multiply(this.speed);
        this.projectiles.add(new IceProjectile(this, location.clone(), direction, location.clone()));
        this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_LLAMA_SPIT, 5.0f, 1.0f);
    }
    
    private static List<Color> createGradient(final Color first, final Color second, final int count) {
        final int firstRed = first.getRed();
        final int firstGreen = first.getGreen();
        final int firstBlue = first.getBlue();
        final int secondRed = second.getRed();
        final int secondGreen = second.getGreen();
        final int secondBlue = second.getBlue();
        final int redDiff = secondRed - firstRed;
        final int greenDiff = secondGreen - firstGreen;
        final int blueDiff = secondBlue - firstBlue;
        final int redIter = redDiff / count;
        final int greenIter = greenDiff / count;
        final int blueIter = blueDiff / count;
        final List<Color> colors = new ArrayList<Color>();
        for (int i = 0; i < count; ++i) {
            colors.add(new Color(firstRed + redIter * i, firstGreen + greenIter * i, firstBlue + blueIter * i));
        }
        return colors;
    }
    
    @Generated
    public int getRadius() {
        return this.radius;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public double getHitbox() {
        return this.hitbox;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    private static class IceProjectile
    {
        private final IceSpit where;
        private final Location origin;
        private final Vector direction;
        private final Location location;
        
        public boolean handle() {
            this.location.add(this.direction);
            final Player player = this.where.getPlayer();
            if (player.getLocation().getWorld() != this.location.getWorld()) {
                return false;
            }
            final int radius = this.where.getRadius();
            if (this.origin.distanceSquared(this.location) > radius * radius) {
                return false;
            }
            if (GeneralMethods.isRegionProtectedFromBuild((Ability)this.where, this.location)) {
                return false;
            }
            final Block block = this.location.getBlock();
            if (block.getType().isSolid()) {
                return false;
            }
            this.location.getWorld().spawnParticle(Particle.DRIP_WATER, this.location, 5, 0.1, 0.1, 0.1, 0.0);
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, this.where.getHitbox(), true)) {
                if (entity == player) {
                    continue;
                }
                if (entity instanceof final LivingEntity livingEntity) {
                    livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 60, 1));
                    DamageHandler.damageEntity((Entity)livingEntity, this.where.getDamage(), (Ability)this.where);
                    return false;
                }
            }
            return true;
        }
        
        @Generated
        public IceProjectile(final IceSpit where, final Location origin, final Vector direction, final Location location) {
            this.where = where;
            this.origin = origin;
            this.direction = direction;
            this.location = location;
        }
    }
}
