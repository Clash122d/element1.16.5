// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.light;

import me.xnuminousx.spirits.Methods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Iterator;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.LightAbility;

public class Shelter extends LightAbility implements AddonAbility
{
    public ShelterType shelterType;
    private boolean isDamaged;
    private boolean removeOnDamage;
    private double startHealth;
    private Location location;
    private int range;
    private long time;
    private long duration;
    private Location origin;
    private Vector direction;
    private int currPoint;
    private boolean progress;
    private long othersCooldown;
    private long selfCooldown;
    private float shieldSize;
    private float selfShield;
    private long knockDis;
    private long selfKnockDis;
    private long clickDelay;
    private boolean removeIfFar;
    private int removeDistance;
    
    public Shelter(final Player player, final ShelterType shelterType) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        this.shelterType = shelterType;
        this.startHealth = player.getHealth();
        player.getWorld().playSound(player.getLocation(), Sound.BLOCK_PORTAL_TRAVEL, 0.1f, 2.0f);
        this.start();
    }
    
    private void setFields() {
        this.othersCooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Shelter.Others.Cooldown");
        this.selfCooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Shelter.Self.Cooldown");
        this.duration = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Shelter.Duration");
        this.range = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Shelter.Range");
        this.clickDelay = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Shelter.Others.ClickDelay");
        this.shieldSize = (float)Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Shelter.Others.ShieldSize");
        this.selfShield = (float)Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Shelter.Self.ShieldSize");
        this.knockDis = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Shelter.Others.KnockbackPower");
        this.selfKnockDis = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Shelter.Self.KnockbackPower");
        this.removeOnDamage = Main.plugin.getConfig().getBoolean("Abilities.Spirits.LightSpirits.Shelter.RemoveOnDamage");
        this.removeIfFar = Main.plugin.getConfig().getBoolean("Abilities.Spirits.LightSpirit.Shelter.RemoveIfFarAway.Enabled");
        this.removeDistance = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Shelter.RemoveIfFarAway.Distance");
        this.origin = this.player.getLocation().clone().add(0.0, 1.0, 0.0);
        this.location = this.origin.clone();
        this.direction = this.player.getLocation().getDirection();
        this.progress = true;
        this.isDamaged = false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.location) || this.origin.distanceSquared(this.location) > this.range * this.range) {
            this.remove();
            return;
        }
        if (this.removeOnDamage && this.player.getHealth() < this.startHealth) {
            this.isDamaged = true;
        }
        if (this.shelterType == ShelterType.CLICK) {
            this.shieldOther();
        }
        else if (this.shelterType == ShelterType.SHIFT) {
            if (!this.player.isSneaking()) {
                this.bPlayer.addCooldown((Ability)this, this.selfCooldown);
                this.remove();
                return;
            }
            this.shieldSelf();
        }
    }
    
    public void shieldSelf() {
        if (System.currentTimeMillis() > this.time + this.duration) {
            this.bPlayer.addCooldown((Ability)this, this.selfCooldown);
            this.remove();
            return;
        }
        this.rotateShield(this.player.getLocation(), 96, this.selfShield);
        for (final Entity target : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), (double)this.selfShield)) {
            if (target instanceof LivingEntity && !target.getUniqueId().equals(this.player.getUniqueId())) {
                final Vector vec = target.getLocation().getDirection().normalize().multiply((float)(-this.selfKnockDis));
                vec.setY(1);
                target.setVelocity(vec);
            }
        }
    }
    
    public void shieldOther() {
        if (this.progress) {
            this.location.add(this.direction.multiply(1));
            this.progressBlast(this.location, 100, 0.04f);
        }
        for (final Entity target : GeneralMethods.getEntitiesAroundPoint(this.location, 2.0)) {
            if (target instanceof LivingEntity && !target.getUniqueId().equals(this.player.getUniqueId())) {
                this.bPlayer.addCooldown((Ability)this, this.othersCooldown);
                if (System.currentTimeMillis() > this.time + this.duration) {
                    this.remove();
                    return;
                }
                this.progress = false;
                this.location = target.getLocation();
                if (this.isDamaged) {
                    this.remove();
                    return;
                }
                for (final Entity target2 : GeneralMethods.getEntitiesAroundPoint(this.location, (double)this.shieldSize)) {
                    if (target2 instanceof LivingEntity && !target2.getUniqueId().equals(target.getUniqueId()) && !target2.getUniqueId().equals(this.player.getUniqueId())) {
                        final Vector vec = target2.getLocation().getDirection().normalize().multiply((float)(-this.knockDis));
                        vec.setY(1);
                        target2.setVelocity(vec);
                    }
                }
                this.rotateShield(this.location, 100, this.shieldSize);
                if (this.removeIfFar && this.player.getLocation().distanceSquared(target.getLocation()) > this.removeDistance * this.removeDistance) {
                    this.remove();
                    return;
                }
                continue;
            }
            else {
                this.bPlayer.addCooldown((Ability)this, this.clickDelay);
            }
        }
    }
    
    public void rotateShield(final Location location, final int points, final float size) {
        for (int t = 0; t < 6; ++t) {
            this.currPoint += 360 / points;
            if (this.currPoint > 360) {
                this.currPoint = 0;
            }
            final double angle = this.currPoint * 3.141592653589793 / 180.0 * Math.cos(3.141592653589793);
            final double x2 = size * Math.cos(angle);
            final double y = 0.9 * (15.707963267948966 - t) - 10.0;
            final double z2 = size * Math.sin(angle);
            location.add(x2, y, z2);
            ParticleEffect.INSTANT_SPELL.display(location, 0.5f, 0.5f, 0.5f, 0.0f, 1);
            location.subtract(x2, y, z2);
        }
    }
    
    public void progressBlast(final Location location, final int points, final float size) {
        for (int i = 0; i < 6; ++i) {
            this.currPoint += 360 / points;
            if (this.currPoint > 360) {
                this.currPoint = 0;
            }
            final double angle = this.currPoint * 3.141592653589793 / 180.0 * Math.cos(3.141592653589793);
            final double x = size * (12.566370614359172 - angle) * Math.cos(angle + i);
            final double z = size * (12.566370614359172 - angle) * Math.sin(angle + i);
            location.add(x, 0.10000000149011612, z);
            ParticleEffect.INSTANT_SPELL.display(location, 0.0f, 0.0f, 0.0f, 0.0f, 1);
            location.subtract(x, 0.10000000149011612, z);
        }
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Shelter";
    }
    
    public String getDescription() {
        return String.valueOf(Methods.setSpiritDescription(Methods.SpiritType.LIGHT, "Defense")) + Main.plugin.getConfig().getString("Language.Abilities.LightSpirit.Shelter.Description");
    }
    
    public String getInstructions() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT)) + Main.plugin.getConfig().getString("Language.Abilities.LightSpirit.Shelter.Instructions");
    }
    
    public String getAuthor() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT)) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT)) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.LightSpirit.Shelter.Enabled");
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
    
    public enum ShelterType
    {
        CLICK("CLICK", 0), 
        SHIFT("SHIFT", 1);
        
        private ShelterType(final String name, final int ordinal) {
        }
    }
}
