// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.scheduler.annotationRepeatable;

import java.lang.reflect.InvocationTargetException;
import ru.cwcode.cwutils.scheduler.Scheduler;
import org.bukkit.plugin.java.JavaPlugin;
import java.lang.reflect.Method;

@Deprecated
public class RepeatEntry
{
    Method method;
    long delay;
    boolean async;
    
    public RepeatEntry(final Method method, final Repeat annotation) {
        this.method = method;
        this.delay = annotation.delay();
        this.async = annotation.async();
    }
    
    public int schedule(final JavaPlugin plugin) {
        final Scheduler<Method> scheduler = Scheduler.create(this.method).infinite();
        if (this.async) {
            scheduler.async();
        }
        scheduler.perform(x -> {
            try {
                x.setAccessible(true);
                x.invoke(null, new Object[0]);
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
            }
            return;
        });
        return scheduler.register(plugin, (int)this.delay);
    }
}
