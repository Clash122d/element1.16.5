// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.util.report;

import javax.annotation.Nullable;
import java.util.Set;
import com.google.common.reflect.TypeToken;
import java.util.Iterator;
import java.util.List;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.Bukkit;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import java.lang.reflect.Field;
import java.util.Optional;
import com.google.common.cache.LoadingCache;
import com.sk89q.worldedit.util.report.DataReport;

public class SchedulerReport extends DataReport
{
    private LoadingCache<Class<?>, Optional<Field>> taskFieldCache;
    
    public SchedulerReport() {
        super("Scheduler");
        this.taskFieldCache = (LoadingCache<Class<?>, Optional<Field>>)CacheBuilder.newBuilder().build((CacheLoader)new CacheLoader<Class<?>, Optional<Field>>() {
            public Optional<Field> load(final Class<?> clazz) throws Exception {
                try {
                    final Field field = clazz.getDeclaredField("task");
                    field.setAccessible(true);
                    return Optional.ofNullable(field);
                }
                catch (final NoSuchFieldException ignored) {
                    return Optional.empty();
                }
            }
        });
        final List<BukkitTask> tasks = Bukkit.getServer().getScheduler().getPendingTasks();
        this.append("Pending Task Count", tasks.size());
        for (final BukkitTask task : tasks) {
            final Class<?> taskClass = this.getTaskClass(task);
            final DataReport report = new DataReport("Task: #" + task.getTaskId());
            report.append("Owner", task.getOwner().getName());
            report.append("Runnable", (taskClass != null) ? taskClass.getName() : "<Unknown>");
            report.append("Synchronous?", task.isSync());
            this.append(report.getTitle(), (Object)report);
        }
    }
    
    @Nullable
    private Class<?> getTaskClass(final BukkitTask task) {
        try {
            final Class<?> clazz = task.getClass();
            final Set<Class<?>> classes = TypeToken.of((Class)clazz).getTypes().rawTypes();
            for (final Class<?> type : classes) {
                final Optional<Field> field = (Optional<Field>)this.taskFieldCache.getUnchecked((Object)type);
                if (field.isPresent()) {
                    final Object res = field.get().get(task);
                    return (res == null) ? null : res.getClass();
                }
            }
        }
        catch (final IllegalAccessException | NoClassDefFoundError illegalAccessException | NoClassDefFoundError) {}
        return null;
    }
}
