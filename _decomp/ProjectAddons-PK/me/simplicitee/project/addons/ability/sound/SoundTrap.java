// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Bukkit;
import java.util.HashMap;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.block.Block;
import java.util.Iterator;
import lombok.Generated;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import java.util.Map;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class SoundTrap extends SoundAbility implements AddonAbility
{
    private static final Map<Location, LocationTrap> TRAPS;
    protected final long duration;
    protected final long cooldown;
    protected final double damage;
    
    public SoundTrap(final Player player) {
        super(player);
        final String name = this.getName();
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Air." + name + ".Duration");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air." + name + ".Cooldown");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Air." + name + ".Damage");
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.start();
    }
    
    public void onTrapped(final Entity entity) {
        if (entity instanceof final LivingEntity livingEntity) {
            DamageHandler.damageEntity((Entity)livingEntity, this.damage, (Ability)this);
            livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 80, 0, true, false));
        }
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        final Location location = this.player.getLocation().getBlock().getLocation();
        SoundTrap.TRAPS.put(location, new LocationTrap(location, System.currentTimeMillis() + this.duration, this));
        this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.ENTITY_EVOKER_FANGS_ATTACK, 1.0f, 1.0f);
        this.remove();
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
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
        return "SoundTrap";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "BoomEaro";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air." + this.getName() + ".Enabled");
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    static {
        TRAPS = new HashMap<Location, LocationTrap>();
        Bukkit.getScheduler().runTaskTimer((Plugin)ProjectKorra.plugin, () -> {
            final Iterator<LocationTrap> iterator = SoundTrap.TRAPS.values().iterator();
            while (iterator.hasNext()) {
                final LocationTrap locationTrap = iterator.next();
                ParticleEffect.ENCHANTMENT_TABLE.display(locationTrap.getLocation().clone().add(0.5, 0.0, 0.5), 0.3f, 0.3f, 0.3f, 0.0f, 6);
                if (locationTrap.getCreated() < System.currentTimeMillis()) {
                    iterator.remove();
                }
            }
            return;
        }, 20L, 20L);
        Bukkit.getScheduler().runTaskTimer((Plugin)ProjectKorra.plugin, () -> {
            SoundTrap.TRAPS.values().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final LocationTrap value = iterator2.next();
                final Block trapBlock = value.getLocation().getBlock();
                value.getLocation().getChunk().getEntities();
                final Entity[] array;
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final Entity entity = array[i];
                    if (entity.getLocation().getBlock().equals(trapBlock)) {
                        if (!entity.getUniqueId().equals(value.getAbility().getPlayer().getUniqueId())) {
                            value.getAbility().onTrapped(entity);
                            SoundTrap.TRAPS.remove(value.getLocation());
                        }
                    }
                }
            }
        }, 5L, 5L);
    }
    
    private static final class LocationTrap
    {
        private final Location location;
        private final long created;
        private final SoundTrap ability;
        
        @Generated
        public LocationTrap(final Location location, final long created, final SoundTrap ability) {
            this.location = location;
            this.created = created;
            this.ability = ability;
        }
        
        @Generated
        public Location getLocation() {
            return this.location;
        }
        
        @Generated
        public long getCreated() {
            return this.created;
        }
        
        @Generated
        public SoundTrap getAbility() {
            return this.ability;
        }
        
        @Generated
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof LocationTrap)) {
                return false;
            }
            final LocationTrap other = (LocationTrap)o;
            if (this.getCreated() != other.getCreated()) {
                return false;
            }
            final Object this$location = this.getLocation();
            final Object other$location = other.getLocation();
            Label_0069: {
                if (this$location == null) {
                    if (other$location == null) {
                        break Label_0069;
                    }
                }
                else if (this$location.equals(other$location)) {
                    break Label_0069;
                }
                return false;
            }
            final Object this$ability = this.getAbility();
            final Object other$ability = other.getAbility();
            if (this$ability == null) {
                if (other$ability == null) {
                    return true;
                }
            }
            else if (this$ability.equals(other$ability)) {
                return true;
            }
            return false;
        }
        
        @Generated
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final long $created = this.getCreated();
            result = result * 59 + (int)($created >>> 32 ^ $created);
            final Object $location = this.getLocation();
            result = result * 59 + (($location == null) ? 43 : $location.hashCode());
            final Object $ability = this.getAbility();
            result = result * 59 + (($ability == null) ? 43 : $ability.hashCode());
            return result;
        }
        
        @Generated
        @Override
        public String toString() {
            return "SoundTrap.LocationTrap(location=" + String.valueOf(this.getLocation()) + ", created=" + this.getCreated() + ", ability=" + String.valueOf(this.getAbility());
        }
    }
}
