// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.task;

import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.UUID;
import org.bukkit.entity.Player;
import org.bukkit.World;
import java.util.List;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ParticleUtils;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ReflectionUtils;
import org.bukkit.Bukkit;

public final class TaskManager
{
    private static final TaskManager INSTANCE;
    
    private TaskManager() {
    }
    
    public int startTask(final ParticleTask task) {
        final int taskId = Bukkit.getScheduler().runTaskTimerAsynchronously(ReflectionUtils.getPlugin(), () -> ParticleUtils.sendBulk(task.getPackets(), task.getTargetPlayers()), 0L, (long)task.getTickDelay()).getTaskId();
        return taskId;
    }
    
    public void stopTask(final int taskId) {
        Bukkit.getScheduler().cancelTask(taskId);
    }
    
    public static TaskManager getTaskManager() {
        return TaskManager.INSTANCE;
    }
    
    public static int startGlobalTask(final List<Object> packets, final int tickDelay) {
        return getTaskManager().startTask(new GlobalTask(packets, tickDelay));
    }
    
    public static int startWorldTask(final List<Object> packets, final int tickDelay, final World world) {
        return getTaskManager().startTask(new WorldTask(packets, tickDelay, world));
    }
    
    public static int startTargetedTask(final List<Object> packets, final int tickDelay, final Collection<Player> targets) {
        return getTaskManager().startTask(new TargetedTask(packets, tickDelay, targets));
    }
    
    public static int startSingularTask(final List<Object> packets, final int tickDelay, final UUID target) {
        return getTaskManager().startTask(new SingularTask(packets, tickDelay, target));
    }
    
    public static int startSingularTask(final List<Object> packets, final int tickDelay, final Player target) {
        return getTaskManager().startTask(new SingularTask(packets, tickDelay, target));
    }
    
    public static int startFilteredTask(final List<Object> packets, final int tickDelay, final Predicate<Player> filter) {
        return getTaskManager().startTask(new FilteredTask(packets, tickDelay, filter));
    }
    
    public static int startSuppliedTask(final List<Object> packets, final int tickDelay, final Supplier<Collection<Player>> supplier) {
        return getTaskManager().startTask(new SuppliedTask(packets, tickDelay, supplier));
    }
    
    static {
        INSTANCE = new TaskManager();
    }
}
