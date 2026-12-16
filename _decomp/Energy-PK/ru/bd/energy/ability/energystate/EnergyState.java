// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.energystate;

import org.bukkit.Location;
import org.bukkit.util.Vector;
import ru.bd.energy.Methods;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import ru.bd.energy.EnergyAbility;

public class EnergyState extends EnergyAbility
{
    private long prepareTime;
    private long actionTime;
    private long noMagicTime;
    private double particleDistance;
    private double eyesDistanceFromCenter;
    private double sneakParticleDistanceDifference;
    private long prepareStartTime;
    private long actionStartTime;
    private boolean isStarted;
    
    public EnergyState(final Player player) {
        super(player);
        if (!this.bPlayer.canBendIgnoreRegion((CoreAbility)this) || this.bPlayer.isOnCooldown((Ability)this) || CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    private void setFields() {
        this.cooldown = this.config.getLong("Cooldown");
        this.prepareTime = this.config.getLong("PrepareTime");
        this.actionTime = this.config.getLong("ActionTime");
        this.noMagicTime = this.config.getLong("NoMagicTime");
        this.particleDistance = this.config.getDouble("ParticleDistance");
        this.sneakParticleDistanceDifference = this.config.getDouble("SneakParticleDistanceDifference");
        this.eyesDistanceFromCenter = this.config.getDouble("EyesDistanceFromCenter");
        this.prepareStartTime = System.currentTimeMillis();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.prepareStartTime < this.prepareTime) {
            if (!this.player.isSneaking()) {
                this.remove();
            }
            return;
        }
        if (!this.isStarted) {
            this.actionStartTime = System.currentTimeMillis();
            EnergyStateListener.addPlayer(this.player, this.noMagicTime);
            Methods.playSound(Sound.ENTITY_WITHER_SPAWN, this.player.getLocation());
            this.isStarted = true;
        }
        if (System.currentTimeMillis() - this.actionStartTime > this.actionTime) {
            this.remove();
            this.bPlayer.addCooldown((Ability)this);
            return;
        }
        this.spawnParticles(this.player);
    }
    
    private void spawnParticles(final Player player) {
        final Vector direction = player.getEyeLocation().getDirection();
        final Location center = player.getEyeLocation().clone().add(direction.multiply(this.particleDistance));
        if (player.isSneaking()) {
            center.add(0.0, -this.sneakParticleDistanceDifference, 0.0);
        }
        this.spawnParticlesByYaw(center, 90);
        this.spawnParticlesByYaw(center, -90);
    }
    
    private void spawnParticlesByYaw(final Location location, final int plusYaw) {
        final Location center = location.clone();
        center.setYaw(center.getYaw() + plusYaw);
        center.add(center.getDirection().multiply(this.eyesDistanceFromCenter));
        Methods.spawnDarkPurpleParticles(center);
    }
    
    public void remove() {
        super.remove();
        this.player.setSneaking(false);
        EnergyStateListener.removePlayer(this.player);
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
    
    public String getName() {
        return "EnergyState";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public String getInstructions() {
        return "\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: \u043d\u0430\u0436\u0430\u0442\u044c Shift";
    }
}
