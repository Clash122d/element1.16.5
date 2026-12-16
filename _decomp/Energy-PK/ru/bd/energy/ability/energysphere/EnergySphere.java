// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.energysphere;

import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.bukkit.Location;
import java.util.HashMap;
import ru.bd.energy.Methods;
import org.bukkit.Sound;
import ru.bd.energy.listener.Handler;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import java.util.Map;
import ru.bd.energy.EnergyAbility;

public class EnergySphere extends EnergyAbility
{
    private double damage;
    private int sphereRadius;
    private double ringsDensityRatio;
    private double densityRatio;
    private long actionTime;
    private long damageInterval;
    private Map<Entity, Long> damageTimeMap;
    private long startTime;
    
    public EnergySphere(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || this.bPlayer.isOnCooldown((Ability)this) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation()) || CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFields();
        Handler.addNoMagicDamagePlayer(player);
        Methods.playSound(Sound.ENTITY_ENDERMAN_STARE, player.getLocation());
        this.start();
    }
    
    private void setFields() {
        this.damage = this.config.getDouble("Damage");
        this.sphereRadius = this.config.getInt("SphereRadius");
        this.cooldown = this.config.getLong("Cooldown");
        this.ringsDensityRatio = this.config.getDouble("RingsDensityRatio");
        this.densityRatio = this.config.getDouble("DensityRatio");
        this.actionTime = this.config.getLong("ActionTime");
        this.damageInterval = this.config.getLong("DamageInterval");
        this.startTime = System.currentTimeMillis();
        this.damageTimeMap = new HashMap<Entity, Long>();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
            return;
        }
        if (!this.player.isSneaking() || System.currentTimeMillis() - this.startTime >= this.actionTime) {
            this.remove();
            this.bPlayer.addCooldown((Ability)this);
            return;
        }
        final List<Location> sphere = this.getSphere(this.player.getLocation());
        for (final Location location : sphere) {
            if (GeneralMethods.isSolid(location.getBlock())) {
                continue;
            }
            this.spawnParticles(location);
        }
        this.damageEntities();
    }
    
    private void spawnParticles(final Location location) {
        if (Math.random() > 0.5) {
            Methods.displayParticle(location, 0.0, 0.0, 1.0);
        }
        else {
            Methods.displayParticle(location, 0.08, 0.26, 0.94);
        }
    }
    
    private List<Location> getSphere(final Location center) {
        final List<Location> result = new ArrayList<Location>();
        for (double phi = 0.0; phi <= 3.141592653589793; phi += 3.141592653589793 * this.ringsDensityRatio) {
            for (double theta = 0.0; theta <= 6.283185307179586; theta += 3.141592653589793 * this.densityRatio) {
                final double x = this.sphereRadius * Math.cos(theta) * Math.sin(phi);
                final double y = this.sphereRadius * Math.cos(phi) + 1.5;
                final double z = this.sphereRadius * Math.sin(theta) * Math.sin(phi);
                center.add(x, y, z);
                result.add(center.clone());
                center.subtract(x, y, z);
            }
        }
        return result;
    }
    
    private void damageEntities() {
        GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), (double)this.sphereRadius).stream().filter(entity -> entity instanceof LivingEntity && !entity.equals(this.player) && this.canDamage(entity)).forEach(entity -> {
            DamageHandler.damageEntity(entity, this.damage, (Ability)this);
            this.damageTimeMap.put(entity, System.currentTimeMillis());
        });
    }
    
    public void remove() {
        super.remove();
        Handler.removeNoMagicDamagePlayer(this.player);
        Methods.stopSound(Sound.ENTITY_ENDERMAN_STARE);
    }
    
    private boolean canDamage(final Entity entity) {
        if (!this.damageTimeMap.containsKey(entity)) {
            return true;
        }
        if (System.currentTimeMillis() - this.damageTimeMap.get(entity) >= this.damageInterval) {
            this.damageTimeMap.remove(entity);
            return true;
        }
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getInstructions() {
        return "\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: \u043d\u0430\u0436\u0430\u0442\u044c Shift";
    }
    
    public String getName() {
        return "EnergySphere";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
}
