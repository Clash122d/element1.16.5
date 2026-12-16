// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import java.lang.reflect.Field;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.Packet;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityMetadata;
import net.minecraft.server.v1_16_R3.DataWatcher;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftLivingEntity;
import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.EffectUtils;
import org.bukkit.Particle;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Sound;
import java.util.Iterator;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ability.Ability;
import me.simplicitee.project.addons.ProjectAddons;
import java.util.HashSet;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import java.util.Set;
import org.bukkit.Location;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthSense extends EarthAbility implements AddonAbility
{
    private static final DataWatcherObject<Byte> BYTE_DATA_WATCHER_OBJECT;
    private final Location origin;
    private final long cooldown;
    private final int chargeTime;
    private final int duration;
    private final int radius;
    private final long started;
    private boolean charging;
    private long chargeStartTime;
    private final Set<LivingEntity> affectedEntities;
    
    public EarthSense(final Player player) {
        super(player);
        this.started = System.currentTimeMillis();
        this.charging = true;
        this.affectedEntities = new HashSet<LivingEntity>();
        this.origin = this.player.getEyeLocation();
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.EarthSense.Cooldown");
        this.chargeTime = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.EarthSense.ChargeTime");
        this.duration = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.EarthSense.Duration");
        this.radius = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.EarthSense.Radius");
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (!this.isEarthbendable(player.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            return;
        }
        if (hasAbility(player, (Class)EarthSense.class)) {
            return;
        }
        this.start();
    }
    
    public long getProgressDelay() {
        return 250L;
    }
    
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.player.getWorld() != this.origin.getWorld()) {
            this.remove();
            return;
        }
        if (this.charging) {
            if (!this.player.isSneaking()) {
                super.remove();
                return;
            }
            if (System.currentTimeMillis() - this.started > this.chargeTime) {
                this.charging = false;
                this.chargeStartTime = System.currentTimeMillis();
                this.onCharged();
            }
        }
        else {
            if (System.currentTimeMillis() - this.chargeStartTime > this.duration) {
                this.remove();
                return;
            }
            this.handleSense();
        }
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "EarthSense";
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "ElementCraft";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public void remove() {
        this.player.removePotionEffect(PotionEffectType.BLINDNESS);
        for (final LivingEntity livingEntity : this.affectedEntities) {
            sendEntityGlowing(livingEntity, this.player, false);
        }
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    private void onCharged() {
        this.spawnSenseEffect();
        this.player.playSound(this.player.getLocation(), Sound.AMBIENT_CAVE, 10.0f, 1.0f);
    }
    
    private void spawnSenseEffect() {
        final BukkitRunnable task = new BukkitRunnable() {
            int count = 1;
            
            public void run() {
                EffectUtils.spawnCircle(EarthSense.this.player.getLocation(), (double)this.count, Particle.VILLAGER_HAPPY);
                ++this.count;
                if (this.count >= 10) {
                    this.cancel();
                }
            }
        };
        task.runTaskTimerAsynchronously((Plugin)ProjectKorra.plugin, 1L, 1L);
    }
    
    private void handleSense() {
        PrioritizedEffectApplier.apply(this.player, PotionEffectType.BLINDNESS, 40, 1, 80);
        final Set<LivingEntity> entitiesInRadius = this.getEntitiesInRadius();
        for (final LivingEntity livingEntity : entitiesInRadius) {
            if (this.affectedEntities.contains(livingEntity)) {
                continue;
            }
            this.affectedEntities.add(livingEntity);
            sendEntityGlowing(livingEntity, this.player, true);
        }
        final Iterator<LivingEntity> iterator = this.affectedEntities.iterator();
        while (iterator.hasNext()) {
            final LivingEntity livingEntity = iterator.next();
            if (entitiesInRadius.contains(livingEntity)) {
                continue;
            }
            iterator.remove();
            sendEntityGlowing(livingEntity, this.player, false);
        }
    }
    
    private Set<LivingEntity> getEntitiesInRadius() {
        final Set<LivingEntity> entitiesInRadius = new HashSet<LivingEntity>();
        if (!this.isEarthbendable(this.player.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            return entitiesInRadius;
        }
        for (final LivingEntity livingEntity : this.player.getWorld().getNearbyLivingEntities(this.player.getLocation(), (double)this.radius)) {
            if (livingEntity == this.player) {
                continue;
            }
            entitiesInRadius.add(livingEntity);
        }
        return entitiesInRadius;
    }
    
    private static void sendEntityGlowing(final LivingEntity livingEntity, final Player target, final boolean glowing) {
        try {
            final CraftLivingEntity craftLivingEntity = (CraftLivingEntity)livingEntity;
            final Entity entity = (Entity)craftLivingEntity.getHandle();
            final DataWatcher dataWatcher = entity.getDataWatcher();
            final byte prevValue = (byte)dataWatcher.get((DataWatcherObject)EarthSense.BYTE_DATA_WATCHER_OBJECT);
            final byte newValue = (byte)(glowing ? (prevValue | 0x40) : (prevValue & 0xFFFFFFBF));
            final DataWatcher newDataWatcher = new DataWatcher(entity);
            newDataWatcher.register((DataWatcherObject)EarthSense.BYTE_DATA_WATCHER_OBJECT, (Object)newValue);
            final PacketPlayOutEntityMetadata packet = new PacketPlayOutEntityMetadata(entity.getId(), newDataWatcher, true);
            final CraftPlayer craftPlayer = (CraftPlayer)target;
            craftPlayer.getHandle().playerConnection.sendPacket((Packet)packet);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static {
        DataWatcherObject<Byte> tmp = null;
        try {
            final Field field = Entity.class.getDeclaredField("S");
            field.setAccessible(true);
            tmp = (DataWatcherObject<Byte>)field.get(null);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        BYTE_DATA_WATCHER_OBJECT = tmp;
    }
}
