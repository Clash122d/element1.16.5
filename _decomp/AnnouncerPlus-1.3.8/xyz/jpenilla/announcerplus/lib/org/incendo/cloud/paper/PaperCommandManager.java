// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper;

import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import org.bukkit.plugin.Plugin;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessingContext;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Triplet;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierManager;
import java.util.logging.Level;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.NamedTextColor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.bukkit.entity.Entity;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCommandContextKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitDefaultCaptionsProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitParsers;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CloudCapability;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.CloudBukkitCapabilities;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandRegistrationHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.ExecutionCoordinator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import io.papermc.paper.plugin.configuration.PluginMeta;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.BrigadierManagerHolder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.PluginHolder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapperHolder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;

@API(status = API.Status.EXPERIMENTAL)
public class PaperCommandManager<C> extends CommandManager<C> implements SenderMapperHolder<CommandSourceStack, C>, PluginMetaHolder, PluginHolder, BrigadierManagerHolder<C, CommandSourceStack>
{
    private final PluginMeta pluginMeta;
    private final SenderMapper<CommandSourceStack, C> senderMapper;
    
    public static <C> Builder<C> builder(final SenderMapper<CommandSourceStack, C> senderMapper) {
        return new Builder<C>((SenderMapper)senderMapper);
    }
    
    public static Builder<CommandSourceStack> builder() {
        return new Builder<CommandSourceStack>((SenderMapper)SenderMapper.identity());
    }
    
    private PaperCommandManager(final PluginMeta pluginMeta, final ExecutionCoordinator<C> executionCoordinator, final SenderMapper<CommandSourceStack, C> senderMapper) {
        super((ExecutionCoordinator<Object>)executionCoordinator, CommandRegistrationHandler.nullCommandRegistrationHandler());
        this.pluginMeta = pluginMeta;
        this.senderMapper = senderMapper;
        this.commandRegistrationHandler(new ModernPaperBrigadier<C, Object>(CommandSourceStack.class, this, senderMapper, () -> rec$.lockRegistration()));
        CloudBukkitCapabilities.CAPABLE.forEach(x$0 -> rec$.registerCapability(x$0));
        this.registerCapability(CloudCapability.StandardCapabilities.ROOT_COMMAND_DELETION);
        BukkitParsers.register((CommandManager<Object>)this);
        this.registerDefaultExceptionHandlers();
        this.captionRegistry().registerProvider(new BukkitDefaultCaptionsProvider<C>());
        this.registerCommandPreProcessor(ctx -> ctx.commandContext().store(BukkitCommandContextKeys.BUKKIT_COMMAND_SENDER, this.senderMapper().reverse(ctx.commandContext().sender()).getSender()));
        this.registerCommandPreProcessor(new PaperCommandPreprocessor<Object, C>(this, this.senderMapper(), commandSourceStack -> {
            final Entity executor = commandSourceStack.getExecutor();
            if (executor != null) {
                return executor;
            }
            else {
                return commandSourceStack.getSender();
            }
        }));
    }
    
    @Override
    public final boolean hasPermission(final C sender, final String permission) {
        return this.senderMapper().reverse(sender).getSender().hasPermission(permission);
    }
    
    @Override
    public final SenderMapper<CommandSourceStack, C> senderMapper() {
        return this.senderMapper;
    }
    
    private void registerDefaultExceptionHandlers() {
        this.registerDefaultExceptionHandlers(triplet -> this.senderMapper().reverse(triplet.first().sender()).getSender().sendMessage((Component)Component.text(triplet.first().formatCaption(triplet.second(), triplet.third()), NamedTextColor.RED)), pair -> this.owningPlugin().getLogger().log(Level.SEVERE, pair.first(), pair.second()));
    }
    
    @Override
    public final PluginMeta owningPluginMeta() {
        return this.pluginMeta;
    }
    
    @Override
    public final boolean hasBrigadierManager() {
        return true;
    }
    
    @Override
    public final CloudBrigadierManager<C, ? extends CommandSourceStack> brigadierManager() {
        return (CloudBrigadierManager<C, ? extends CommandSourceStack>)((BrigadierManagerHolder)this.commandRegistrationHandler()).brigadierManager();
    }
    
    public static final class Bootstrapped<C> extends PaperCommandManager<C>
    {
        private Bootstrapped(final PluginMeta pluginMeta, final ExecutionCoordinator<C> executionCoordinator, final SenderMapper<CommandSourceStack, C> senderMapper) {
            super(pluginMeta, executionCoordinator, senderMapper, null);
        }
        
        public void onEnable() {
        }
    }
    
    public static final class Builder<C>
    {
        private final SenderMapper<CommandSourceStack, C> senderMapper;
        
        private Builder(final SenderMapper<CommandSourceStack, C> senderMapper) {
            this.senderMapper = senderMapper;
        }
        
        public CoordinatedBuilder<C> executionCoordinator(final ExecutionCoordinator<C> executionCoordinator) {
            return new CoordinatedBuilder<C>((SenderMapper)this.senderMapper, (ExecutionCoordinator)executionCoordinator);
        }
    }
    
    public static final class CoordinatedBuilder<C>
    {
        private final SenderMapper<CommandSourceStack, C> senderMapper;
        private final ExecutionCoordinator<C> executionCoordinator;
        
        private CoordinatedBuilder(final SenderMapper<CommandSourceStack, C> senderMapper, final ExecutionCoordinator<C> executionCoordinator) {
            this.senderMapper = senderMapper;
            this.executionCoordinator = executionCoordinator;
        }
        
        public PaperCommandManager<C> buildOnEnable(final Plugin plugin) {
            final PaperCommandManager<C> mgr = new PaperCommandManager<C>(plugin.getPluginMeta(), this.executionCoordinator, this.senderMapper, null);
            ((ModernPaperBrigadier)mgr.commandRegistrationHandler()).registerPlugin(plugin);
            return mgr;
        }
        
        public Bootstrapped<C> buildBootstrapped(final BootstrapContext context) {
            final Bootstrapped<C> mgr = new Bootstrapped<C>(context.getPluginMeta(), (ExecutionCoordinator)this.executionCoordinator, (SenderMapper)this.senderMapper);
            ((ModernPaperBrigadier)mgr.commandRegistrationHandler()).registerBootstrap(context);
            return mgr;
        }
    }
}
