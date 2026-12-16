// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import org.apiguardian.api.API;
import java.util.concurrent.Executor;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;

public final class BukkitCommandContextKeys
{
    public static final CloudKey<CommandSender> BUKKIT_COMMAND_SENDER;
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static final CloudKey<Executor> SENDER_SCHEDULER_EXECUTOR;
    
    private BukkitCommandContextKeys() {
    }
    
    static {
        BUKKIT_COMMAND_SENDER = CloudKey.of("BukkitCommandSender", (TypeToken<CommandSender>)TypeToken.get((Class<T>)CommandSender.class));
        SENDER_SCHEDULER_EXECUTOR = CloudKey.of("SenderSchedulerExecutor", Executor.class);
    }
}
