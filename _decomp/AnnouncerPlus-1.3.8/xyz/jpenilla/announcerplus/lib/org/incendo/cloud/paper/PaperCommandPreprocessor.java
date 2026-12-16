// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.entity.Entity;
import java.util.concurrent.Executor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitHelper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCommandManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCommandContextKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessingContext;
import org.bukkit.command.CommandSender;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.PluginHolder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessor;

final class PaperCommandPreprocessor<B, C> implements CommandPreprocessor<C>
{
    private static final boolean FOLIA;
    private final PluginHolder pluginHolder;
    private final SenderMapper<B, C> mapper;
    private final Function<B, CommandSender> senderExtractor;
    
    PaperCommandPreprocessor(final PluginHolder pluginHolder, final SenderMapper<B, C> mapper, final Function<B, CommandSender> senderExtractor) {
        this.pluginHolder = pluginHolder;
        this.mapper = mapper;
        this.senderExtractor = senderExtractor;
    }
    
    @Override
    public void accept(final CommandPreprocessingContext<C> ctx) {
        if (PaperCommandPreprocessor.FOLIA) {
            ctx.commandContext().store(BukkitCommandContextKeys.SENDER_SCHEDULER_EXECUTOR, this.foliaExecutorFor(ctx.commandContext().sender()));
        }
        else if (!(this.pluginHolder instanceof BukkitCommandManager)) {
            ctx.commandContext().store(BukkitCommandContextKeys.SENDER_SCHEDULER_EXECUTOR, BukkitHelper.mainThreadExecutor(this.pluginHolder));
        }
    }
    
    private Executor foliaExecutorFor(final C sender) {
        final CommandSender commandSender = this.senderExtractor.apply(this.mapper.reverse(sender));
        final Plugin plugin = this.pluginHolder.owningPlugin();
        if (commandSender instanceof Entity) {
            return task -> ((Entity)commandSender).getScheduler().run(plugin, handle -> task.run(), (Runnable)null);
        }
        if (commandSender instanceof BlockCommandSender) {
            final BlockCommandSender blockSender = (BlockCommandSender)commandSender;
            return task -> blockSender.getServer().getRegionScheduler().run(plugin, blockSender.getBlock().getLocation(), handle -> task.run());
        }
        return task -> plugin.getServer().getGlobalRegionScheduler().run(plugin, handle -> task.run());
    }
    
    static {
        FOLIA = CraftBukkitReflection.classExists("io.papermc.paper.threadedregions.RegionizedServer");
    }
}
