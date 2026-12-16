// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.timers;

import java.util.HashSet;
import main.java.me.dniym.util.TrackedProjectile;
import org.bukkit.entity.Entity;
import java.util.Set;
import main.java.me.dniym.IllegalStack;

public class syncTimer implements Runnable
{
    IllegalStack plugin;
    Long nextScan;
    int scanDelay;
    private static Set<Entity> entitiesToRemove;
    
    public syncTimer(final IllegalStack illegalStack) {
        this.nextScan = 0L;
        this.scanDelay = 3;
        this.plugin = illegalStack;
        this.nextScan = System.currentTimeMillis() + this.scanDelay * 1000;
    }
    
    @Override
    public void run() {
        if (System.currentTimeMillis() >= this.nextScan) {
            TrackedProjectile.manage();
        }
    }
    
    public static void removeEntity(final Entity ent) {
        getEntitiesToRemove().add(ent);
    }
    
    public static Set<Entity> getEntitiesToRemove() {
        return syncTimer.entitiesToRemove;
    }
    
    public static void setEntitiesToRemove(final Set<Entity> entitiesToRemove) {
        syncTimer.entitiesToRemove = entitiesToRemove;
    }
    
    static {
        syncTimer.entitiesToRemove = new HashSet<Entity>();
    }
}
