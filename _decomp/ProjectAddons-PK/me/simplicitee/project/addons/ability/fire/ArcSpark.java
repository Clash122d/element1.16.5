// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.fire;

import java.util.Iterator;
import com.projectkorra.projectkorra.ability.FireAbility;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.Location;
import org.bukkit.Sound;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import java.util.List;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LightningAbility;

public class ArcSpark extends LightningAbility implements AddonAbility
{
    @Attribute("Speed")
    private final int speed;
    @Attribute("Length")
    private final int length;
    @Attribute("Damage")
    private final double damage;
    @Attribute("Duration")
    private final long duration;
    @Attribute("Cooldown")
    private final long cooldown;
    private final long charge;
    private final List<String> attractive;
    private long chargedTill;
    private boolean shoot;
    private boolean charged;
    
    public ArcSpark(final Player player) {
        super(player);
        this.speed = ProjectAddons.instance.getConfig().getInt("Abilities.Fire.ArcSpark.Speed");
        this.length = ProjectAddons.instance.getConfig().getInt("Abilities.Fire.ArcSpark.Length");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.ArcSpark.Damage");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.ArcSpark.Cooldown");
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.ArcSpark.Duration");
        this.charge = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.ArcSpark.ChargeTime");
        this.attractive = ProjectAddons.instance.getConfig().getStringList("Properties.MetallicBlocks");
        this.charged = false;
        this.shoot = false;
        this.chargedTill = System.currentTimeMillis();
        this.start();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || !this.player.isSneaking() || !this.bPlayer.getBoundAbilityName().equalsIgnoreCase("ArcSpark")) {
            this.remove();
            return;
        }
        if (!this.charged) {
            final long checkTime = this.getStartTime() + this.charge - System.currentTimeMillis();
            if (checkTime <= 0L) {
                this.charged = true;
            }
            else {
                ProjectAddons.instance.getMethods().playLightningParticles(this.player.getLocation().add(0.0, 1.0, 0.0), 2, 0.36, 0.21, 0.36);
            }
            this.chargedTill = System.currentTimeMillis();
            this.player.getWorld().playSound(this.player.getEyeLocation(), Sound.ENTITY_CREEPER_PRIMED, 0.05f, 0.5f);
        }
        else if (!this.shoot) {
            ProjectAddons.instance.getMethods().playLightningParticles(this.getMainHandLocation(this.player), 1, 0.001, 0.001, 0.001);
            this.chargedTill = System.currentTimeMillis();
            this.player.getWorld().playSound(this.player.getEyeLocation(), Sound.ENTITY_CREEPER_PRIMED, 0.05f, 0.5f);
        }
        else {
            if (this.chargedTill + this.duration < System.currentTimeMillis()) {
                this.remove();
                return;
            }
            final Location hand = this.getMainHandLocation(this.player);
            final Arc arc = new Arc(hand);
            for (int i = 0; i < this.speed * this.length; ++i) {
                arc.run(this);
            }
        }
    }
    
    public void remove() {
        super.remove();
        if (this.charged && this.shoot) {
            this.bPlayer.addCooldown((Ability)this);
        }
    }
    
    public void shoot() {
        if (this.charged) {
            this.shoot = true;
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
        return "ArcSpark";
    }
    
    public Location getLocation() {
        return null;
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
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Fire.ArcSpark.Enabled");
    }
    
    public String getInstructions() {
        return "Hold sneak to charge up and click when charged to shoot, but keep holding sneak!";
    }
    
    public String getDescription() {
        return "Shoots arcs of electricity in the direction you are looking, and the arcs are attracted to some blocks and entities! Hitting a metallic block or water will cause it to become electrified!";
    }
    
    private Location getMainHandLocation(final Player player) {
        final Location origin = player.getLocation();
        origin.setDirection(player.getEyeLocation().getDirection());
        origin.add(origin.getDirection().multiply(0.3));
        origin.add(0.0, 1.3, 0.0);
        origin.setYaw(origin.getYaw() + 90.0f);
        origin.add(origin.getDirection().multiply(0.3));
        origin.setDirection(player.getEyeLocation().getDirection());
        return origin;
    }
    
    class Arc
    {
        private final Location loc;
        private boolean progressing;
        
        public Arc(final Location loc) {
            this.progressing = true;
            this.loc = loc;
        }
        
        public void run(final ArcSpark a) {
            if (!this.progressing) {
                return;
            }
            double shortest = Double.MAX_VALUE;
            Entity closest = null;
            Location to = null;
            for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.loc, 3.0)) {
                if (e instanceof LivingEntity) {
                    if (e.getEntityId() == ArcSpark.this.player.getEntityId()) {
                        continue;
                    }
                    final double dist = this.loc.distance(e.getLocation().clone().add(0.0, 1.0, 0.0));
                    if (dist <= 1.0) {
                        DamageHandler.damageEntity(e, ArcSpark.this.damage, (Ability)a);
                        this.progressing = false;
                        return;
                    }
                    if (dist >= shortest && closest != null) {
                        continue;
                    }
                    shortest = dist;
                    closest = e;
                    to = e.getLocation().clone().add(0.0, 1.0, 0.0);
                }
            }
            if (closest == null) {
                for (final Block b : GeneralMethods.getBlocksAroundPoint(this.loc, 2.0)) {
                    if (!b.isLiquid() && b.getType() != Material.AIR) {
                        if (!ArcSpark.this.attractive.contains(b.getType().toString())) {
                            continue;
                        }
                        final Location center = b.getLocation().add(0.5, 0.5, 0.5);
                        final double dist2 = this.loc.distance(center);
                        if (dist2 >= shortest) {
                            continue;
                        }
                        shortest = dist2;
                        to = center;
                    }
                }
            }
            Vector movement = null;
            if (to != null) {
                movement = GeneralMethods.getDirection(this.loc, to);
            }
            else {
                movement = new Vector(Math.random() / 5.0 - 0.1, Math.random() / 5.0 - 0.1, Math.random() / 5.0 - 0.1);
            }
            final double angle = movement.angle(this.loc.getDirection());
            if (angle < 60.0 && angle > -60.0) {
                this.loc.setDirection(this.loc.getDirection().add(movement));
            }
            this.loc.getDirection().normalize();
            this.loc.add(this.loc.getDirection().multiply(0.3));
            if (this.loc.getBlock().getType() == Material.WATER || ArcSpark.this.attractive.contains(this.loc.getBlock().getType().toString())) {
                if (Math.random() > 0.55) {
                    new Electrify(ArcSpark.this.player, this.loc.getBlock(), false);
                }
                this.progressing = false;
                return;
            }
            if (!this.loc.getBlock().isLiquid() && this.loc.getBlock().getType() != Material.AIR) {
                this.progressing = false;
                return;
            }
            ProjectAddons.instance.getMethods().playLightningParticles(this.loc, 1, 0.0, 0.0, 0.0);
            if (Math.random() < 0.15) {
                FireAbility.playLightningbendingSound(this.loc);
            }
        }
    }
}
