// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.energyblast;

import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import ru.bd.energy.Methods;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import ru.bd.energy.HeadsContainer;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.EulerAngle;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import ru.bd.energy.EnergyAbility;

public class EnergyCharge extends EnergyAbility
{
    private double damage;
    private double range;
    private double speed;
    private double hitboxradius;
    private Location origin;
    private Location loc;
    private Vector dir;
    private LivingEntity e;
    private ArmorStand head;
    private EulerAngle rotation;
    
    public EnergyCharge(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || this.bPlayer.isOnCooldown((Ability)this) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation())) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    private void setFields() {
        this.cooldown = this.config.getLong("Cooldown");
        this.damage = this.config.getDouble("Damage");
        this.range = this.config.getDouble("Range");
        this.speed = this.config.getDouble("Speed");
        this.hitboxradius = this.config.getDouble("HitboxRadius");
        this.origin = this.player.getLocation().add(0.0, 0.5, 0.0);
        this.dir = this.origin.getDirection();
        this.loc = this.origin.clone().add(this.dir.clone().multiply(this.hitboxradius));
        HeadsContainer.add(this.head = (ArmorStand)this.origin.getWorld().spawn(this.origin, (Class)ArmorStand.class, entity -> {
            entity.setInvulnerable(true);
            entity.getEquipment().setHelmet(this.getArmorstandHead());
            entity.setGravity(false);
            entity.setSmall(true);
            entity.setVisible(false);
            entity.setMetadata("ArmorStand", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
        }));
        this.rotation = new EulerAngle(0.0, 0.0, 0.0);
    }
    
    private ItemStack getArmorstandHead() {
        return new ItemStack(Material.PURPLE_GLAZED_TERRACOTTA);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.loc;
    }
    
    public String getName() {
        return "EnergyBlast";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
            return;
        }
        final Block blockHit = this.loc.getBlock();
        if (GeneralMethods.isSolid(blockHit) && !blockHit.getType().equals((Object)Material.GRASS) && !blockHit.getType().equals((Object)Material.TALL_GRASS)) {
            this.remove();
            return;
        }
        if (this.loc.getWorld() != this.origin.getWorld()) {
            this.remove();
            return;
        }
        if (this.loc.distanceSquared(this.origin) > this.range * this.range) {
            this.remove();
            return;
        }
        this.loc.add(this.dir.clone().multiply(this.speed));
        if (this.e == null) {
            this.head.teleport(this.loc);
            this.head.setHeadPose(this.rotation);
            this.e = Methods.getAffected(this.loc, this.hitboxradius, this.player);
            Methods.displayParticle(Methods.getRandomLocation(this.loc, 3.0), 0.7, 0.22, 1.0);
            Methods.spawnDarkPurpleParticles(Methods.getRandomLocation(this.loc, 3.0));
            Methods.displayParticle(Methods.getRandomLocation(this.loc, 3.0), 0.0, 0.0, 1.0);
            this.rotation = this.rotation.add(0.0, Math.toRadians(30.0), 0.0);
            return;
        }
        DamageHandler.damageEntity((Entity)this.e, this.damage, (Ability)this);
        this.e.setNoDamageTicks(0);
        this.e.setVelocity(this.dir.clone().multiply(this.speed));
        this.remove();
    }
    
    public void remove() {
        super.remove();
        this.head.remove();
        HeadsContainer.remove(this.head);
    }
    
    public String getDescription() {
        return "EnergyBlast";
    }
    
    public String getInstructions() {
        return "\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: \u043d\u0430\u0436\u0430\u0442\u044c \u041b\u041a\u041c";
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
}
