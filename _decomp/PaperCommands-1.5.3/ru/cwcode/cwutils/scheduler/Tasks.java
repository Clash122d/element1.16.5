// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.scheduler;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.concurrent.ConcurrentHashMap;

public class Tasks
{
    private static final ConcurrentHashMap<Integer, AbstractScheduler> tasks;
    
    public static void put(final int id, final AbstractScheduler AbstractScheduler) {
        Tasks.tasks.put(id, AbstractScheduler);
    }
    
    public static void cancelTasks(final JavaPlugin plugin) {
        Tasks.tasks.values().stream().filter(x -> plugin.equals((Object)x.registrant)).forEach(x -> cancelTask(x.taskId));
    }
    
    public static boolean cancelTask(final int id) {
        final AbstractScheduler abstractScheduler = get(id);
        if (has(id) && abstractScheduler.taskId != -1) {
            Bukkit.getScheduler().cancelTask(abstractScheduler.taskId);
            remove(id);
            return true;
        }
        return false;
    }
    
    public static AbstractScheduler get(final int id) {
        return Tasks.tasks.get(id);
    }
    
    public static boolean has(final int id) {
        return Tasks.tasks.containsKey(id);
    }
    
    public static void remove(final int id) {
        Tasks.tasks.remove(id);
    }
    
    static {
        tasks = new ConcurrentHashMap<Integer, AbstractScheduler>();
    }
}
