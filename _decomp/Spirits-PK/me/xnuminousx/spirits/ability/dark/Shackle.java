// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.dark;

import me.xnuminousx.spirits.Methods;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.DarkAbility;

public class Shackle extends DarkAbility implements AddonAbility
{
    private LivingEntity target;
    private Location targetLoc;
    private Location location;
    private int range;
    private long time;
    private long duration;
    private Location origin;
    private Vector direction;
    private double radius;
    private int currPoint;
    private boolean progress;
    private boolean registerLoc;
    private long cooldown;
    
    public Shackle(final Player player) {
        super(player);
        this.target = null;
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_ENDER_EYE_DEATH, 1.0f, -1.0f);
        this.start();
    }
    
    private void setFields() {
        this.cooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.DarkSpirit.Shackle.Cooldown");
        this.duration = Main.plugin.getConfig().getLong("Abilities.Spirits.DarkSpirit.Shackle.Duration");
        this.range = Main.plugin.getConfig().getInt("Abilities.Spirits.DarkSpirit.Shackle.Range");
        this.radius = Main.plugin.getConfig().getDouble("Abilities.Spirits.DarkSpirit.Shackle.Radius");
        this.origin = this.player.getLocation().clone().add(0.0, 1.0, 0.0);
        this.location = this.origin.clone();
        this.direction = this.player.getLocation().getDirection();
        this.progress = true;
        this.registerLoc = false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.origin)) {
            this.remove();
            return;
        }
        if (this.origin.distanceSquared(this.location) > this.range * this.range && this.target == null) {
            this.bPlayer.addCooldown((Ability)this, 1000L);
            this.remove();
            return;
        }
        this.bind();
    }
    
    public void bind() {
        this.bPlayer.addCooldown((Ability)this);
        if (this.progress) {
            this.location.add(this.direction.multiply(1));
            this.blastSpiral(200, 0.04f, this.location);
        }
        if (this.target == null) {
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, this.radius)) {
                if (entity instanceof LivingEntity && entity.getUniqueId() != this.player.getUniqueId()) {
                    this.target = (LivingEntity)entity;
                    this.registerLoc = true;
                }
            }
        }
        else {
            if (this.registerLoc) {
                this.targetLoc = this.target.getLocation();
                this.registerLoc = false;
            }
            if (this.target.isDead() || this.target.getWorld() != this.player.getWorld()) {
                this.remove();
                return;
            }
            if (System.currentTimeMillis() > this.time + this.duration) {
                ParticleEffect.CLOUD.display(this.targetLoc, 0.0f, 0.0f, 0.0f, 0.08f, 5);
                this.player.getWorld().playSound(this.targetLoc, Sound.BLOCK_IRON_TRAPDOOR_CLOSE, 0.5f, 1.5f);
                this.bPlayer.addCooldown((Ability)this);
                this.remove();
                return;
            }
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.targetLoc, 2.0)) {
                if (entity != this.target || entity == null) {
                    this.remove();
                    return;
                }
            }
            this.progress = false;
            final Vector vec = this.targetLoc.getDirection().normalize().multiply(0);
            this.target.setVelocity(vec);
            this.targetLoc.setPitch(this.targetLoc.getPitch());
            this.targetLoc.setYaw(this.targetLoc.getYaw());
            this.holdSpiral(30, 0.04f, this.targetLoc);
        }
    }
    
    public void blastSpiral(final int points, final float size, final Location location) {
        for (int i = 0; i < 6; ++i) {
            this.currPoint += 360 / points;
            if (this.currPoint > 360) {
                this.currPoint = 0;
            }
            final double angle = this.currPoint * 3.141592653589793 / 180.0 * Math.cos(3.141592653589793);
            final double x = size * (12.566370614359172 - angle) * Math.cos(angle + i);
            final double z = size * (12.566370614359172 - angle) * Math.sin(angle + i);
            location.add(x, 0.10000000149011612, z);
            ParticleEffect.WITCH_MAGIC.display(location, 0.0f, 0.0f, 0.0f, 0.0f, 1);
            location.subtract(x, 0.10000000149011612, z);
        }
    }
    
    public void holdSpiral(final int points, final float size, final Location location) {
        for (int t = 0; t < 2; ++t) {
            this.currPoint += 360 / points;
            if (this.currPoint > 360) {
                this.currPoint = 0;
            }
            final double angle2 = this.currPoint * 3.141592653589793 / 180.0 * Math.cos(3.141592653589793);
            final double x2 = size * (15.707963267948966 - angle2) * Math.cos(angle2 + t);
            final double z2 = size * (15.707963267948966 - angle2) * Math.sin(angle2 + t);
            location.add(x2, 0.10000000149011612, z2);
            ParticleEffect.WITCH_MAGIC.display(location, 0.0f, 0.0f, 0.0f, 0.0f, 1);
            location.subtract(x2, 0.10000000149011612, z2);
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Shackle";
    }
    
    public String getDescription() {
        return String.valueOf(Methods.setSpiritDescription(Methods.SpiritType.DARK, "Defense")) + Main.plugin.getConfig().getString("Langauge.Abilities.DarkSpirit.Shackle.Description");
    }
    
    public String getInstructions() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.DARK)) + Main.plugin.getConfig().getString("Language.Abilities.DarkSpirit.Shackle.Instructions");
    }
    
    public String getAuthor() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.DARK)) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.DARK)) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.DarkSpirit.Shackle.Enabled");
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
}
