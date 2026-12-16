// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.util.HashMap;
import lombok.Generated;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Player;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import org.bukkit.scheduler.BukkitRunnable;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.LivingEntity;
import java.util.Map;

public class MovementHandler
{
    private static Map<LivingEntity, MovementHandler> HANDLERS;
    private final LivingEntity entity;
    private final CoreAbility ability;
    private BukkitRunnable runnable;
    private BukkitRunnable msg;
    private ResetTask reset;
    private boolean blockAbilities;
    
    public MovementHandler(final LivingEntity entity, final CoreAbility ability) {
        this.runnable = null;
        this.msg = null;
        this.reset = null;
        this.blockAbilities = true;
        this.entity = entity;
        this.ability = ability;
        MovementHandler.HANDLERS.put(entity, this);
    }
    
    public static boolean isStopped(final Entity entity) {
        return entity.hasMetadata("movement:stop");
    }
    
    public static void resetAll() {
        for (final MovementHandler handler : MovementHandler.HANDLERS.values()) {
            handler.reset();
        }
    }
    
    @Deprecated
    public static MovementHandler getFromEntityAndAbility(final Entity entity, final CoreAbility ability) {
        for (final MovementHandler handler : MovementHandler.HANDLERS.values()) {
            if (handler.getEntity().getEntityId() == entity.getEntityId() && handler.getAbility().equals(ability)) {
                return handler;
            }
        }
        return null;
    }
    
    public static MovementHandler getMovementHandlerByEntity(final LivingEntity livingEntity) {
        return MovementHandler.HANDLERS.get(livingEntity);
    }
    
    public void stopWithDuration(final long duration, final String message) {
        this.entity.setMetadata("movement:stop", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
        final LivingEntity entity = this.entity;
        if (entity instanceof final Player player) {
            final long start = System.currentTimeMillis();
            (this.runnable = new BukkitRunnable() {
                public void run() {
                    ActionBar.sendActionBar(message, player);
                    if (System.currentTimeMillis() >= start + duration / 20L * 1000L) {
                        MovementHandler.this.reset();
                    }
                }
            }).runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
        }
        else {
            this.runnable = new BukkitRunnable() {
                public void run() {
                    MovementHandler.this.reset();
                }
            };
            new BukkitRunnable() {
                public void run() {
                    final LivingEntity entity = MovementHandler.this.entity;
                    if (entity instanceof final Creeper creeper) {
                        creeper.setFuseTicks(0);
                    }
                    if (MovementHandler.this.entity.isOnGround()) {
                        MovementHandler.this.entity.setAI(false);
                        this.cancel();
                        MovementHandler.this.runnable.runTaskLater((Plugin)ProjectKorra.plugin, duration);
                    }
                }
            }.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
        }
    }
    
    public void stop(final String message) {
        this.entity.setMetadata("movement:stop", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
        final LivingEntity entity = this.entity;
        if (entity instanceof final Player player) {
            (this.msg = new BukkitRunnable() {
                public void run() {
                    ActionBar.sendActionBar(message, player);
                }
            }).runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
        }
        else {
            new BukkitRunnable() {
                public void run() {
                    if (MovementHandler.this.entity.isOnGround()) {
                        MovementHandler.this.entity.setAI(false);
                        this.cancel();
                    }
                }
            }.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
        }
        this.runnable = null;
    }
    
    public void reset() {
        if (this.runnable != null) {
            this.runnable.cancel();
            this.runnable = null;
        }
        if (this.msg != null) {
            this.msg.cancel();
            this.msg = null;
        }
        if (!(this.entity instanceof Player)) {
            this.entity.setAI(true);
        }
        if (this.reset != null) {
            this.reset.run();
            this.reset = null;
        }
        if (this.entity.hasMetadata("movement:stop")) {
            this.entity.removeMetadata("movement:stop", (Plugin)ProjectKorra.plugin);
        }
        MovementHandler.HANDLERS.remove(this.entity);
    }
    
    @Deprecated
    public void setResetTask(final ResetTask reset) {
        this.reset = reset;
    }
    
    @Generated
    public LivingEntity getEntity() {
        return this.entity;
    }
    
    @Generated
    public CoreAbility getAbility() {
        return this.ability;
    }
    
    @Generated
    public BukkitRunnable getRunnable() {
        return this.runnable;
    }
    
    @Generated
    public BukkitRunnable getMsg() {
        return this.msg;
    }
    
    @Generated
    public ResetTask getReset() {
        return this.reset;
    }
    
    @Generated
    public boolean isBlockAbilities() {
        return this.blockAbilities;
    }
    
    @Generated
    public void setRunnable(final BukkitRunnable runnable) {
        this.runnable = runnable;
    }
    
    @Generated
    public void setMsg(final BukkitRunnable msg) {
        this.msg = msg;
    }
    
    @Generated
    public void setReset(final ResetTask reset) {
        this.reset = reset;
    }
    
    @Generated
    public void setBlockAbilities(final boolean blockAbilities) {
        this.blockAbilities = blockAbilities;
    }
    
    static {
        MovementHandler.HANDLERS = new HashMap<LivingEntity, MovementHandler>();
    }
    
    public interface ResetTask
    {
        void run();
    }
}
