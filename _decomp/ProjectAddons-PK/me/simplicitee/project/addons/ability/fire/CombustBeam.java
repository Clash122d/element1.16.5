// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.fire;

import java.util.Iterator;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.Block;
import org.bukkit.Material;
import me.simplicitee.project.addons.util.HexColor;
import com.projectkorra.projectkorra.util.ActionBar;
import org.bukkit.ChatColor;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.CombustionAbility;

public class CombustBeam extends CombustionAbility implements AddonAbility
{
    private final ParticleEffect[] flames;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("MinChargeTime")
    private long minChargeTime;
    @Attribute("MaxChargeTime")
    private long maxChargeTime;
    @Attribute("Range")
    private double range;
    @Attribute("MinAngle")
    private double minAngle;
    @Attribute("MaxAngle")
    private double maxAngle;
    @Attribute("MinPower")
    private double minPower;
    @Attribute("MaxPower")
    private double maxPower;
    private double power;
    private double rotation;
    private double angleCheck;
    private double health;
    private long chargeTime;
    private long revertTime;
    private int counter;
    private boolean charging;
    private boolean charged;
    private Location curr;
    private Vector direction;
    
    public CombustBeam(final Player player) {
        super(player);
        this.flames = new ParticleEffect[] { ParticleEffect.FLAME, ParticleEffect.FLAME };
        if (hasAbility(player, (Class)CombustBeam.class)) {
            return;
        }
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.CombustBeam.Cooldown");
        this.minChargeTime = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.CombustBeam.Minimum.ChargeTime");
        this.maxChargeTime = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.CombustBeam.Maximum.ChargeTime");
        this.minAngle = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.CombustBeam.Minimum.Angle");
        this.maxAngle = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.CombustBeam.Maximum.Angle");
        this.minPower = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.CombustBeam.Minimum.Power");
        this.maxPower = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.CombustBeam.Maximum.Power");
        this.range = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.CombustBeam.Range");
        this.revertTime = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.CombustBeam.RevertTime");
        this.health = player.getHealth();
        this.charging = true;
        this.charged = false;
        this.rotation = 0.0;
        this.counter = 0;
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.charging) {
            if (!this.bPlayer.getBoundAbilityName().equalsIgnoreCase("CombustBeam")) {
                this.remove();
                return;
            }
            if (!this.charged && !this.player.isSneaking()) {
                this.remove();
                return;
            }
            if (this.charged && !this.player.isSneaking()) {
                this.charging = false;
                this.curr = this.player.getEyeLocation();
                this.direction = this.player.getEyeLocation().getDirection().clone().normalize();
                if (this.player.getHealth() < this.health) {
                    DamageHandler.damageEntity((Entity)this.player, ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.CombustBeam.InterruptedDamage"), (Ability)this);
                    this.explode();
                }
            }
            else {
                this.player.getWorld().playSound(this.player.getEyeLocation(), Sound.ENTITY_WITHER_AMBIENT, 0.01f, 0.6f);
                if (this.getStartTime() + this.maxChargeTime <= System.currentTimeMillis()) {
                    this.chargeTime = this.maxChargeTime;
                    this.angleCheck = this.minAngle;
                    this.power = this.maxPower;
                    this.charged = true;
                    GeneralMethods.displayColoredParticle(this.player.getEyeLocation().add(this.player.getEyeLocation().getDirection().normalize()), ParticleEffect.LAVA, "ff2424", 0.4f, 0.4f, 0.4f);
                    this.player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 10, 5));
                    ActionBar.sendActionBar(String.valueOf(ChatColor.RED) + "100%", new Player[] { this.player });
                }
                else if (this.getStartTime() + this.minChargeTime <= System.currentTimeMillis()) {
                    this.chargeTime = System.currentTimeMillis() - this.getStartTime() - this.minChargeTime;
                    final double percent = this.chargeTime / (double)(this.maxChargeTime - this.minChargeTime);
                    this.angleCheck = this.maxAngle - (this.maxAngle - this.minAngle) * percent;
                    this.power = this.minPower + (this.maxPower - this.minPower) * percent;
                    this.charged = true;
                    ActionBar.sendActionBar(new StringBuilder().append(ChatColor.RED).append(Math.round(percent * 100.0)).append("%").toString(), new Player[] { this.player });
                    final HexColor color = new HexColor((int)(255.0 * percent), 136, 136);
                    GeneralMethods.displayColoredParticle(this.player.getEyeLocation().add(this.player.getEyeLocation().getDirection().normalize()), ParticleEffect.LAVA, color.getHexcode(), 0.4f, 0.4f, 0.4f);
                    this.player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 10, (int)(5.0 * percent)));
                }
            }
        }
        else {
            if (this.player.isSneaking()) {
                final Vector to = this.player.getEyeLocation().getDirection().clone().normalize().multiply(0.3);
                if (Math.abs(this.direction.angle(to)) < this.angleCheck) {
                    this.direction.add(to);
                }
            }
            this.direction.normalize();
            for (int j = 0; j < this.power; ++j) {
                if (this.player.getEyeLocation().distance(this.curr) >= this.range) {
                    this.explode();
                    return;
                }
                this.curr.add(this.direction);
                if (!this.curr.getBlock().isLiquid() && this.curr.getBlock().getType() != Material.AIR) {
                    this.explode();
                    return;
                }
                if (this.curr.getBlock().getType() == Material.WATER) {
                    for (final Block b : GeneralMethods.getBlocksAroundPoint(this.curr, this.power)) {
                        if (b.getType() == Material.WATER) {
                            TempBlockManager.createTempBlock(b, Material.AIR).setRevertTime(100000L);
                        }
                    }
                    this.explode();
                    return;
                }
                GeneralMethods.displayColoredParticle(this.curr, ParticleEffect.LAVA, "fefefe", 0.1f, 0.1f, 0.1f);
                if (this.player.hasPermission("bending.ability.combustbeam.easteregg")) {
                    for (int i = 0; i < 2; ++i) {
                        final Vector v = GeneralMethods.getOrthogonalVector(this.direction, this.rotation + 180 * i, 0.4);
                        final Location p = this.curr.clone().add(v);
                        this.flames[i].display(v, 1.0f, p, 1.0);
                    }
                }
                else {
                    for (int i = 0; i < 2; ++i) {
                        final Vector v = GeneralMethods.getOrthogonalVector(this.direction, this.rotation + 180 * i, 0.4);
                        final Location p = this.curr.clone().add(v);
                        GeneralMethods.displayColoredParticle(p, "ededed");
                    }
                }
                this.rotation += 10.0;
                if (this.counter % 6 == 0) {
                    ParticleEffect.EXPLOSION_LARGE.display(this.curr, 0.0f, 0.0f, 0.0f, 1.0f, 1);
                    playCombustionSound(this.curr);
                }
                ++this.counter;
                for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.curr, 1.0)) {
                    if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                        this.explode();
                        return;
                    }
                }
            }
        }
    }
    
    public void explode() {
        if (!this.charging) {
            if (GeneralMethods.isRegionProtectedFromBuild(this.player, this.curr)) {
                return;
            }
            ParticleEffect.EXPLOSION_HUGE.display(this.curr, 0.0f, 0.0f, 0.0f, 1.0f, 1);
            this.player.getWorld().playSound(this.curr, Sound.ENTITY_GENERIC_EXPLODE, 1.0f, 0.0f);
            for (final Block block : GeneralMethods.getBlocksAroundPoint(this.curr, this.power)) {
                if (block.getType().getMaxDurability() < this.power) {
                    TempBlockManager.createTempBlock(block, Material.AIR).setRevertTime(this.revertTime);
                }
            }
            for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.curr, this.power)) {
                if (e instanceof LivingEntity) {
                    final double knockback = this.power / (0.3 + e.getLocation().distance(this.curr));
                    e.setVelocity(GeneralMethods.getDirection(this.curr, e.getLocation().add(0.0, 1.0, 0.0)).normalize().multiply(knockback));
                }
            }
            this.remove();
        }
    }
    
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown((Ability)this);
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
        return "CombustBeam";
    }
    
    public Location getLocation() {
        return this.curr;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Fire.CombustBeam.Enabled");
    }
    
    public String getDescription() {
        return "Fire a beam of concentrated energy from your forehead after charging. Longer charge times increase power, speed, and decrease how controllable the beam is. Explodes when hitting blocks and entities. Evaporates nearby water on explosion. Collides with some other abilities.";
    }
    
    public String getInstructions() {
        return "Hold sneak to begin charging. Release anytime you see particles in front of you to launch the beam. Hold sneak again to direct the beam to some degree.";
    }
}
