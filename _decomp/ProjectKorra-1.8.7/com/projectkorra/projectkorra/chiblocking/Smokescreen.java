// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking;

import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.entity.Snowball;
import org.bukkit.entity.Entity;
import org.bukkit.Effect;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import java.util.Map;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class Smokescreen extends ChiAbility
{
    private static final Map<Integer, Smokescreen> SNOWBALLS;
    private static final Map<String, Long> BLINDED_TIMES;
    private static final Map<String, Smokescreen> BLINDED_TO_ABILITY;
    @Attribute("Duration")
    private int duration;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Radius")
    private double radius;
    
    public Smokescreen(final Player player) {
        super(player);
        if (!this.bPlayer.canBend(this)) {
            return;
        }
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Chi.Smokescreen.Cooldown");
        this.duration = CoreAbility.getConfig().getInt("Abilities.Chi.Smokescreen.Duration");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Chi.Smokescreen.Radius");
        this.bPlayer.addCooldown(this);
        this.start();
    }
    
    public static void playEffect(final Location loc) {
        int z = -2;
        int x = -2;
        final int y = 0;
        for (int i = 0; i < 125; ++i) {
            final Location newLoc = new Location(loc.getWorld(), loc.getX() + x, loc.getY() + 0.0, loc.getZ() + z);
            for (int direction = 0; direction < 8; ++direction) {
                loc.getWorld().playEffect(newLoc, Effect.SMOKE, direction);
            }
            if (z == 2) {
                z = -2;
            }
            if (x == 2) {
                x = -2;
                ++z;
            }
            ++x;
        }
    }
    
    public static void removeFromHashMap(final Entity entity) {
        if (entity instanceof final Player p) {
            final Long value = Smokescreen.BLINDED_TIMES.get(p.getName());
            if (value != null) {
                final Smokescreen smokescreen = Smokescreen.BLINDED_TO_ABILITY.get(p.getName());
                if (value + smokescreen.duration >= System.currentTimeMillis()) {
                    Smokescreen.BLINDED_TIMES.remove(p.getName());
                    Smokescreen.BLINDED_TO_ABILITY.remove(p.getName());
                }
            }
        }
    }
    
    public static Map<Integer, Smokescreen> getSnowballs() {
        return Smokescreen.SNOWBALLS;
    }
    
    public static Map<String, Long> getBlindedTimes() {
        return Smokescreen.BLINDED_TIMES;
    }
    
    public static Map<String, Smokescreen> getBlindedToAbility() {
        return Smokescreen.BLINDED_TO_ABILITY;
    }
    
    @Override
    public void progress() {
        Smokescreen.SNOWBALLS.put(((Snowball)this.player.launchProjectile((Class)Snowball.class)).getEntityId(), this);
        this.bPlayer.addCooldown(this);
        this.remove();
    }
    
    public void applyBlindness(final Entity entity) {
        if (entity instanceof Player) {
            if (Commands.invincible.contains(entity.getName())) {
                return;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(this, entity.getLocation())) {
                return;
            }
            final Player p = (Player)entity;
            p.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, this.duration * 20, 2));
            Smokescreen.BLINDED_TIMES.put(p.getName(), System.currentTimeMillis());
            Smokescreen.BLINDED_TO_ABILITY.put(p.getName(), this);
        }
    }
    
    @Override
    public String getName() {
        return "Smokescreen";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public int getDuration() {
        return this.duration;
    }
    
    public void setDuration(final int duration) {
        this.duration = duration;
    }
    
    public double getRadius() {
        return this.radius;
    }
    
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    static {
        SNOWBALLS = new ConcurrentHashMap<Integer, Smokescreen>();
        BLINDED_TIMES = new ConcurrentHashMap<String, Long>();
        BLINDED_TO_ABILITY = new ConcurrentHashMap<String, Smokescreen>();
    }
}
