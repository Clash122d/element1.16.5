// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import com.projectkorra.projectkorra.Element;
import java.util.ArrayList;
import org.bukkit.util.Vector;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.object.HorizontalVelocityTracker;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import org.bukkit.entity.LivingEntity;
import java.util.List;
import com.projectkorra.projectkorra.ability.MultiAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.BloodAbility;

public class BloodGrip extends BloodAbility implements AddonAbility, MultiAbility
{
    private static final List<LivingEntity> TARGETS;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("MangleDamage")
    private double mangleDmg;
    @Attribute("Speed")
    private double dragSpeed;
    @Attribute("Range")
    private double range;
    @Attribute("SlamSpeed")
    private double slamSpeed;
    private LivingEntity target;
    private double health;
    
    public BloodGrip(final Player player, final boolean sneak) {
        super(player);
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        if (!MultiAbilityManager.hasMultiAbilityBound(player, this.getName()) && sneak) {
            this.range = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.BloodGrip.Range");
            final Entity e = GeneralMethods.getTargetedEntity(player, this.range);
            if (e == null || !(e instanceof LivingEntity)) {
                return;
            }
            if (ProjectAddons.instance.getConfig().getStringList("Abilities.Water.BloodGrip.EntityFilter").contains(e.getType().toString())) {
                return;
            }
            this.target = (LivingEntity)e;
            this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Water.BloodGrip.Cooldown");
            this.dragSpeed = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.BloodGrip.DragSpeed");
            this.mangleDmg = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.BloodGrip.MangleDamage");
            this.slamSpeed = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.BloodGrip.SlamSpeed");
            this.health = player.getHealth() - ProjectAddons.instance.getConfig().getDouble("Abilities.Water.BloodGrip.DamageThreshold");
            BloodGrip.TARGETS.add(this.target);
            MultiAbilityManager.bindMultiAbility(player, this.getName());
            this.start();
        }
        else if (MultiAbilityManager.hasMultiAbilityBound(player, this.getName())) {
            final BloodGrip grip = (BloodGrip)CoreAbility.getAbility(player, (Class)BloodGrip.class);
            switch (player.getInventory().getHeldItemSlot()) {
                case 0: {
                    grip.throwTarget();
                    break;
                }
                case 1: {
                    grip.mangleTarget();
                    break;
                }
                case 2: {
                    grip.puppetAttack();
                    break;
                }
                case 3: {
                    grip.slamAttack();
                    break;
                }
            }
        }
    }
    
    public static boolean isBloodbent(final LivingEntity entity) {
        return BloodGrip.TARGETS.contains(entity);
    }
    
    private Location getTargetLocation() {
        return this.target.getLocation().add(0.0, this.target.getHeight() / 2.0, 0.0);
    }
    
    public void throwTarget() {
        this.remove();
        new HorizontalVelocityTracker((Entity)this.target, this.player, 50L, (Ability)this);
    }
    
    public void mangleTarget() {
        DamageHandler.damageEntity((Entity)this.target, this.mangleDmg, (Ability)this);
    }
    
    public void puppetAttack() {
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.target.getLocation(), 1.0)) {
            if (e instanceof LivingEntity && e != this.target && e != this.player) {
                if (this.target instanceof final Player player) {
                    DamageHandler.damageEntity(e, player, 1.0, (Ability)this);
                }
                else {
                    DamageHandler.damageEntity(e, 1.0, (Ability)this);
                }
                ((LivingEntity)e).setNoDamageTicks(2);
            }
        }
    }
    
    public void slamAttack() {
        this.remove();
        this.target.setFallDistance(3.0f);
        this.target.setVelocity(new Vector(0.0, -this.slamSpeed, 0.0));
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead() || this.target.isDead()) {
            this.remove();
            return;
        }
        if (this.health > this.player.getHealth()) {
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (!this.target.getLocation().getWorld().equals(this.player.getLocation().getWorld())) {
            this.remove();
            return;
        }
        this.target.setVelocity(GeneralMethods.getDirection(this.getTargetLocation(), GeneralMethods.getTargetedLocation(this.player, this.range, getTransparentMaterials())).multiply(this.dragSpeed));
        this.target.setFallDistance(0.0f);
    }
    
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown((Ability)this);
        MultiAbilityManager.unbindMultiAbility(this.player);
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
        return "BloodGrip";
    }
    
    public Location getLocation() {
        return (this.target == null) ? null : this.target.getLocation();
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
    
    public ArrayList<MultiAbilityManager.MultiAbilityInfoSub> getMultiAbilities() {
        final ArrayList<MultiAbilityManager.MultiAbilityInfoSub> abils = new ArrayList<MultiAbilityManager.MultiAbilityInfoSub>();
        abils.add(new MultiAbilityManager.MultiAbilityInfoSub("Throw", (Element)Element.BLOOD));
        abils.add(new MultiAbilityManager.MultiAbilityInfoSub("Mangle", (Element)Element.BLOOD));
        abils.add(new MultiAbilityManager.MultiAbilityInfoSub("Puppet", (Element)Element.BLOOD));
        abils.add(new MultiAbilityManager.MultiAbilityInfoSub("Slam", (Element)Element.BLOOD));
        return abils;
    }
    
    public boolean isEnabled() {
        return false;
    }
    
    static {
        TARGETS = new ArrayList<LivingEntity>();
    }
}
