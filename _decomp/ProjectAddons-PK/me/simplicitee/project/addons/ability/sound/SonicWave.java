// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import com.projectkorra.projectkorra.ability.Ability;
import java.util.Iterator;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Note;
import org.bukkit.Instrument;
import org.bukkit.Particle;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.Material;
import java.util.HashMap;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import java.util.Map;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class SonicWave extends SoundAbility implements AddonAbility
{
    @Attribute("Width")
    private final double width;
    @Attribute("Duration")
    private final int duration;
    @Attribute("Nausea")
    private final int amp;
    @Attribute("Cooldown")
    private final long cooldown;
    @Attribute("Range")
    private final double maxRange;
    private final Map<Vector, Location> parts;
    private double range;
    
    public SonicWave(final Player player) {
        super(player);
        this.width = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.SonicWave.Width");
        this.duration = ProjectAddons.instance.getConfig().getInt("Abilities.Air.SonicWave.Nausea.Duration");
        this.amp = ProjectAddons.instance.getConfig().getInt("Abilities.Air.SonicWave.Nausea.Power") + 1;
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.SonicWave.Cooldown");
        this.maxRange = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.SonicWave.Range");
        this.range = 0.0;
        this.parts = new HashMap<Vector, Location>();
        this.launch();
        this.start();
    }
    
    public void progress() {
        for (int j = 0; j < 10; ++j) {
            if (!this.player.isOnline() || this.player.isDead()) {
                this.remove();
                return;
            }
            final Iterator<Vector> iterator = this.parts.keySet().iterator();
            while (iterator.hasNext()) {
                final Vector v = iterator.next();
                final Location loc = this.parts.get(v);
                loc.add(v);
                if (!loc.getBlock().isLiquid() && loc.getBlock().getType() != Material.AIR) {
                    iterator.remove();
                }
                else {
                    for (final Player p : this.player.getWorld().getPlayers()) {
                        final BendingPlayer bp = BendingPlayer.getBendingPlayer(p);
                        if (bp != null && bp.hasElement(ProjectAddons.instance.getSoundElement())) {
                            p.spawnParticle(Particle.SPELL_MOB_AMBIENT, loc, 1, 0.0, 0.0, 0.0);
                            p.playNote(loc, Instrument.FLUTE, Note.sharp(2, Note.Tone.F));
                        }
                    }
                    for (final Entity e : GeneralMethods.getEntitiesAroundPoint(loc, 0.8)) {
                        if (e instanceof final LivingEntity livingEntity) {
                            if (e.getEntityId() == this.player.getEntityId()) {
                                continue;
                            }
                            livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.CONFUSION, this.duration, this.amp));
                        }
                    }
                }
            }
            if (this.parts.isEmpty()) {
                this.remove();
                return;
            }
            this.range += 0.2;
            if (this.range > this.maxRange) {
                this.remove();
                return;
            }
        }
    }
    
    private void launch() {
        final Location origin = this.player.getLocation();
        for (double i = -this.width; i <= this.width; i += 2.0) {
            final double angle = Math.toRadians(i);
            final Vector direction = this.player.getEyeLocation().getDirection().clone();
            final double x = direction.getX();
            final double z = direction.getZ();
            final double vx = x * Math.cos(angle) - z * Math.sin(angle);
            final double vz = x * Math.sin(angle) + z * Math.cos(angle);
            direction.setX(vx);
            direction.setZ(vz);
            this.parts.put(direction.normalize().multiply(0.2), origin.clone());
        }
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "SonicWave";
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
        return "Create a blastwave of ultrasonic waves to cause nausea to any entities it hits! Soundbenders are able to see the sonic wave!";
    }
    
    public String getInstructions() {
        return "left click";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.SonicWave.Enabled");
    }
}
