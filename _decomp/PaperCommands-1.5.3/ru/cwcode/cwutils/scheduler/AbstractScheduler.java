// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.scheduler;

import org.bukkit.plugin.java.JavaPlugin;

public class AbstractScheduler
{
    protected static int increment;
    protected final int id;
    protected int taskId;
    protected JavaPlugin registrant;
    protected volatile boolean asyncTask;
    protected volatile boolean infinite;
    protected volatile boolean blocked;
    protected volatile boolean running;
    
    public AbstractScheduler() {
        this.id = AbstractScheduler.increment++;
        this.registrant = null;
        this.asyncTask = false;
        this.infinite = false;
        this.blocked = false;
        this.running = false;
    }
    
    static {
        AbstractScheduler.increment = 0;
    }
}
