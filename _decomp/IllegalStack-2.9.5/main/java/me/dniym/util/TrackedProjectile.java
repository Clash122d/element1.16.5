// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.util;

import org.bukkit.plugin.Plugin;
import main.java.me.dniym.utils.Scheduler;
import main.java.me.dniym.IllegalStack;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import org.bukkit.entity.ThrowableProjectile;
import org.bukkit.entity.Arrow;
import main.java.me.dniym.enums.Protections;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Entity;
import java.util.Set;

public class TrackedProjectile
{
    private static final Set<TrackedProjectile> trackedProjectiles;
    private Long despawnTimestamp;
    private Entity entity;
    
    public TrackedProjectile(final Projectile proj) {
        this.despawnTimestamp = 0L;
        if (alreadyTracked((Entity)proj) || !this.shouldTrack(proj)) {
            return;
        }
        this.entity = (Entity)proj;
        this.despawnTimestamp = System.currentTimeMillis() + Protections.ProjectileDespawnDelay.getIntValue() * 1000;
        TrackedProjectile.trackedProjectiles.add(this);
    }
    
    private boolean shouldTrack(final Projectile proj) {
        return proj != null && (proj instanceof Arrow || proj instanceof ThrowableProjectile);
    }
    
    public static boolean alreadyTracked(final Entity ent) {
        for (final TrackedProjectile tp : TrackedProjectile.trackedProjectiles) {
            if (ent.equals(tp.entity)) {
                return true;
            }
        }
        return false;
    }
    
    public static void manage() {
        final Set<TrackedProjectile> removed = new HashSet<TrackedProjectile>();
        for (final TrackedProjectile tp : TrackedProjectile.trackedProjectiles) {
            if (System.currentTimeMillis() > tp.despawnTimestamp && tp.entity != null) {
                removed.add(tp);
                tp.entity.remove();
            }
        }
        TrackedProjectile.trackedProjectiles.removeAll(removed);
    }
    
    public static void manageAsync() {
        final Set<TrackedProjectile> removed = new HashSet<TrackedProjectile>();
        for (final TrackedProjectile tp : TrackedProjectile.trackedProjectiles) {
            if (System.currentTimeMillis() > tp.despawnTimestamp && tp.entity != null) {
                removed.add(tp);
                final Entity remove = tp.entity;
                Scheduler.executeOrScheduleSync((Plugin)IllegalStack.getPlugin(), () -> remove.remove(), remove);
            }
        }
        TrackedProjectile.trackedProjectiles.removeAll(removed);
    }
    
    static {
        trackedProjectiles = new HashSet<TrackedProjectile>();
    }
}
