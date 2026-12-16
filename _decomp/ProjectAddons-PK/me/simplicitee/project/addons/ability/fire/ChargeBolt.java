// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.fire;

import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.FireAbility;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.ActionBar;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import java.util.Random;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashSet;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import java.util.Set;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LightningAbility;

public class ChargeBolt extends LightningAbility implements AddonAbility
{
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("ChargeTime")
    private long chargeTime;
    @Attribute("Damage")
    private double damage;
    @Attribute("Range")
    private double boltRange;
    @Attribute("Radius")
    private double blastRadius;
    @Attribute("Speed")
    private int speed;
    @Attribute("DischargeBoltCount")
    private int dischargeBolts;
    private Set<Bolt> bolts;
    
    public ChargeBolt(final Player player) {
        super(player);
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        this.chargeTime = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.ChargeBolt.ChargeTime");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.ChargeBolt.Damage");
        this.boltRange = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.ChargeBolt.BoltRange");
        this.blastRadius = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.ChargeBolt.BlastRadius");
        this.speed = ProjectAddons.instance.getConfig().getInt("Abilities.Fire.ChargeBolt.Speed");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.ChargeBolt.Cooldown");
        this.dischargeBolts = ProjectAddons.instance.getConfig().getInt("Abilities.Fire.ChargeBolt.DischargeBoltCount");
        this.bolts = new HashSet<Bolt>(this.dischargeBolts);
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.player.isSneaking() && System.currentTimeMillis() > this.getStartTime() + this.chargeTime) {
            ProjectAddons.instance.getMethods().playLightningParticles(this.player.getLocation(), 2, 0.1, 0.1, 0.1);
            if (Math.random() < 0.3) {
                playLightningbendingSound(this.player.getEyeLocation());
            }
        }
        else if (!this.player.isSneaking() && System.currentTimeMillis() > this.getStartTime() + this.chargeTime) {
            this.discharge();
        }
        else {
            if (!this.player.isSneaking() && System.currentTimeMillis() < this.getStartTime() + this.chargeTime) {
                this.remove();
                return;
            }
            if (System.currentTimeMillis() < this.getStartTime() + this.chargeTime) {
                return;
            }
        }
        final Set<Bolt> remove = new HashSet<Bolt>();
        for (final Bolt bolt : this.bolts) {
            for (int i = 0; i < this.speed; ++i) {
                if (!bolt.advance()) {
                    remove.add(bolt);
                    break;
                }
            }
        }
        this.bolts.removeAll(remove);
        if (this.bolts.isEmpty() && this.dischargeBolts < 1) {
            this.remove();
        }
    }
    
    private void discharge() {
        this.bPlayer.addCooldown((Ability)this);
        final Location loc = this.player.getLocation().add(0.0, 1.0, 0.0);
        final Random rand = new Random();
        for (int i = 0; i < this.dischargeBolts; ++i) {
            final float yaw = this.player.getEyeLocation().getYaw() + rand.nextInt(60) - 30.0f;
            final float pitch = this.player.getEyeLocation().getPitch() + rand.nextInt(46) - 23.0f;
            loc.setYaw(yaw);
            loc.setPitch(pitch);
            this.bolts.add(new Bolt(loc, this.blastRadius, this.speed));
        }
        this.dischargeBolts = 0;
    }
    
    public void bolt() {
        if (this.dischargeBolts < 1) {
            return;
        }
        if (System.currentTimeMillis() < this.getStartTime() + this.chargeTime) {
            return;
        }
        final Location loc = this.player.getLocation();
        loc.setDirection(this.player.getEyeLocation().getDirection());
        this.bolts.add(new Bolt(loc, this.boltRange, this.speed));
        --this.dischargeBolts;
        if (this.dischargeBolts < 1) {
            this.bPlayer.addCooldown((Ability)this);
        }
        else {
            ActionBar.sendActionBar(String.valueOf(ChatColor.DARK_RED) + this.dischargeBolts + " bolts remaining", new Player[] { this.player });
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
        return "ChargeBolt";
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
    
    public String getDescription() {
        return "Charge up your electricity and shoot bolts of lightning! They can be shot one at a time or discharged around you all at once.";
    }
    
    public String getInstructions() {
        return "Sneak to charge, click to shoot one at a time or release sneak to discharge.";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Fire.ChargeBolt.Enabled");
    }
    
    private class Bolt
    {
        private final Location loc;
        private final Location start;
        private final double range;
        private final Random rand;
        
        private Bolt(final Location start, final double range, final double speed) {
            this.start = start.clone();
            this.loc = start.clone();
            this.loc.getDirection().normalize();
            this.range = range * range;
            this.rand = new Random();
        }
        
        private boolean advance() {
            this.loc.setYaw(this.start.getYaw() + (this.rand.nextInt(16) - 8));
            this.loc.setPitch(this.start.getPitch() + (this.rand.nextInt(16) - 8));
            this.loc.add(this.loc.getDirection());
            if (this.loc.distanceSquared(this.start) >= this.range) {
                return false;
            }
            if (!this.loc.getBlock().isLiquid() && this.loc.getBlock().getType() != Material.AIR) {
                return false;
            }
            ProjectAddons.instance.getMethods().playLightningParticles(this.loc, 5, 0.1, 0.1, 0.1);
            FireAbility.playLightningbendingSound(this.loc);
            for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.loc, 0.62)) {
                if (e instanceof LivingEntity && e.getEntityId() != ChargeBolt.this.player.getEntityId()) {
                    DamageHandler.damageEntity(e, ChargeBolt.this.damage, (Ability)ChargeBolt.this);
                    ((LivingEntity)e).setNoDamageTicks(0);
                    return false;
                }
            }
            return true;
        }
    }
}
