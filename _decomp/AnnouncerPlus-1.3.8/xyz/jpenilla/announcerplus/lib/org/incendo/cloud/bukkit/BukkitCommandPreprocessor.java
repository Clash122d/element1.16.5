// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import java.util.concurrent.Executor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitHelper;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessingContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CloudCapability;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitBackwardsBrigadierSenderMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessor;

final class BukkitCommandPreprocessor<C> implements CommandPreprocessor<C>
{
    private final BukkitCommandManager<C> commandManager;
    private final BukkitBackwardsBrigadierSenderMapper<C, ?> mapper;
    
    BukkitCommandPreprocessor(final BukkitCommandManager<C> commandManager) {
        this.commandManager = commandManager;
        if (this.commandManager.hasCapability(CloudBukkitCapabilities.BRIGADIER)) {
            this.mapper = new BukkitBackwardsBrigadierSenderMapper<C, Object>(this.commandManager.senderMapper());
        }
        else {
            this.mapper = null;
        }
    }
    
    @Override
    public void accept(final CommandPreprocessingContext<C> context) {
        if (this.mapper != null && !context.commandContext().contains("_cloud_brigadier_native_sender")) {
            context.commandContext().store("_cloud_brigadier_native_sender", this.mapper.apply(context.commandContext().sender()));
        }
        context.commandContext().store(BukkitCommandContextKeys.BUKKIT_COMMAND_SENDER, this.commandManager.senderMapper().reverse(context.commandContext().sender()));
        context.commandContext().computeIfAbsent(BukkitCommandContextKeys.SENDER_SCHEDULER_EXECUTOR, $ -> BukkitHelper.mainThreadExecutor(this.commandManager));
    }
}
