// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.powervines;

import java.util.Random;
import org.bukkit.Material;
import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Comparator;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import ru.bd.energy.Methods;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.List;
import ru.bd.energy.EnergyAbility;

public class PowerVines extends EnergyAbility
{
    private long actionTime;
    private long startTime;
    private List<Vine> vines;
    private double vineRadius;
    private double vineHeight;
    private double damagePerSecond;
    
    public PowerVines(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || this.bPlayer.isOnCooldown((Ability)this) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation()) || CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFileds();
        Methods.playSound(Sound.ENTITY_ENDERMITE_AMBIENT, player.getLocation());
        this.start();
    }
    
    private void setFileds() {
        this.cooldown = this.config.getLong("Cooldown");
        final int vinesCount = this.config.getInt("VinesCount");
        this.vineRadius = this.config.getDouble("VinesRadius");
        this.vineHeight = this.config.getDouble("VineHeight");
        final double spawnRadius = this.config.getDouble("SpawnRadius");
        this.damagePerSecond = this.config.getDouble("DamagePerSecond");
        this.actionTime = this.config.getLong("ActionTime");
        this.vines = new ArrayList<Vine>();
        this.spawnVines(vinesCount, spawnRadius);
        this.spawnParticles(this.player.getLocation(), spawnRadius);
        this.startTime = System.currentTimeMillis();
    }
    
    private void spawnVines(int vinesCount, final double spawnRadius) {
        Entity entity;
        final List<Entity> nearbyEntities = (List<Entity>)GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), spawnRadius).stream().filter(entity -> entity instanceof LivingEntity && !entity.equals(this.player)).sorted(Comparator.comparingDouble(o -> o.getLocation().distance(this.player.getLocation()))).collect(Collectors.toList());
        final Iterator<Entity> iterator = nearbyEntities.iterator();
        while (iterator.hasNext()) {
            entity = iterator.next();
            if (vinesCount == 0) {
                break;
            }
            this.vines.add(this.spawnVine(entity.getLocation().add(0.0, 0.001, 0.0)));
            --vinesCount;
        }
        for (int i = 0; i < vinesCount; ++i) {
            Location loc = Methods.getRandomLocation(this.player.getLocation(), spawnRadius, 0.0, spawnRadius);
            loc = this.getNormalLocation(loc, spawnRadius);
            if (loc != null) {
                this.vines.add(this.spawnVine(loc));
            }
        }
    }
    
    private Location getNormalLocation(final Location location, final double radius) {
        final Location loc = location.clone();
        while (loc.getBlock().getType().equals((Object)Material.AIR)) {
            if (loc.distance(this.player.getLocation()) > radius * Math.sqrt(3.0)) {
                return null;
            }
            loc.add(0.0, -1.0, 0.0);
        }
        return loc;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.startTime >= this.actionTime) {
            this.remove();
            this.bPlayer.addCooldown((Ability)this);
            return;
        }
        this.vines.forEach(Vine::update);
    }
    
    private void spawnParticles(final Location loc, final double radius) {
        for (double r = 0.0; r < radius; r += 0.2) {
            for (double angle = 0.0; angle < 180.0; ++angle) {
                final double x = r * Math.sin(angle);
                final double z = r * Math.cos(angle);
                final Location location = loc.clone().add(x, 0.0, z);
                final int rnd = new Random().nextInt(3);
                if (rnd == 1) {
                    Methods.spawnDarkPurpleParticles(location);
                }
                else {
                    Methods.displayParticle(location, 0.0, 0.0, 1.0);
                }
            }
        }
    }
    
    private Vine spawnVine(final Location location) {
        return new Vine(this, location, this.player, this.vineRadius, this.vineHeight, this.damagePerSecond);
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
        return "PowerVines";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
}
