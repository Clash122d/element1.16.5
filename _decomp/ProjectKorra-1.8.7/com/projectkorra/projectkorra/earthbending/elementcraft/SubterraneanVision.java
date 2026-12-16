// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.elementcraft;

import java.lang.reflect.Field;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.earth.SubterraneanVisionConfig;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.Packet;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityMetadata;
import net.minecraft.server.v1_16_R3.DataWatcher;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftLivingEntity;
import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.util.EffectUtils;
import org.bukkit.Particle;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Sound;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.HashSet;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import java.util.Set;
import com.projectkorra.projectkorra.util.Expireable;
import org.bukkit.Location;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class SubterraneanVision extends EarthAbility implements Upgradeable
{
    int level;
    private static final DataWatcherObject<Byte> BYTE_DATA_WATCHER_OBJECT;
    private final Location origin;
    private final long cooldown;
    private final int duration;
    private final int radius;
    Expireable durationExpireable;
    private final Set<LivingEntity> affectedEntities;
    
    public SubterraneanVision(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.radius = this.getSkillConfig().getRange(this.level);
        this.affectedEntities = new HashSet<LivingEntity>();
        this.origin = this.player.getEyeLocation();
        if (GeneralMethods.isRegionProtectedFromBuild(player, "SubterraneanVision", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        if (CoreAbility.hasAbility(player, SubterraneanVision.class)) {
            return;
        }
        this.start();
    }
    
    @Override
    public long getProgressDelay() {
        return 250L;
    }
    
    @Override
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.player.getWorld() != this.origin.getWorld()) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "SubterraneanVision", this.player.getLocation())) {
            this.remove();
            return;
        }
        if (this.durationExpireable == null) {
            this.durationExpireable = new Expireable(this.duration, System.currentTimeMillis());
            this.onCharged();
            return;
        }
        if (this.durationExpireable.isExpired()) {
            this.remove();
            return;
        }
        this.handleSense();
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return "SubterraneanVision";
    }
    
    @Override
    public Location getLocation() {
        return this.origin;
    }
    
    @Override
    public void remove() {
        this.player.removePotionEffect(PotionEffectType.BLINDNESS);
        for (final LivingEntity livingEntity : this.affectedEntities) {
            sendEntityGlowing(livingEntity, this.player, false);
        }
        this.bPlayer.addCooldown(this);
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
                EffectUtils.spawnCircle(SubterraneanVision.this.player.getLocation(), this.count, Particle.VILLAGER_HAPPY);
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
            final byte prevValue = (byte)dataWatcher.get((DataWatcherObject)SubterraneanVision.BYTE_DATA_WATCHER_OBJECT);
            final byte newValue = (byte)(glowing ? (prevValue | 0x40) : (prevValue & 0xFFFFFFBF));
            final DataWatcher newDataWatcher = new DataWatcher(entity);
            newDataWatcher.register((DataWatcherObject)SubterraneanVision.BYTE_DATA_WATCHER_OBJECT, (Object)newValue);
            final PacketPlayOutEntityMetadata packet = new PacketPlayOutEntityMetadata(entity.getId(), newDataWatcher, true);
            final CraftPlayer craftPlayer = (CraftPlayer)target;
            craftPlayer.getHandle().playerConnection.sendPacket((Packet)packet);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public SubterraneanVisionConfig getSkillConfig() {
        return SubterraneanVisionConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.F;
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
