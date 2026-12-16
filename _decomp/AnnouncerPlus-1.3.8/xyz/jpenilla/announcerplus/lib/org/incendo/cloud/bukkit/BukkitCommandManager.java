// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Triplet;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import java.util.logging.Level;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import org.bukkit.ChatColor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.state.RegistrationState;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionProvider;
import org.bukkit.event.Listener;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CloudCapability;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandRegistrationHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.ExecutionCoordinator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapperHolder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.BrigadierManagerHolder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;

public abstract class BukkitCommandManager<C> extends CommandManager<C> implements BrigadierManagerHolder<C, Object>, SenderMapperHolder<CommandSender, C>, PluginHolder
{
    private final Plugin owningPlugin;
    private final SenderMapper<CommandSender, C> senderMapper;
    private boolean splitAliases;
    
    @API(status = API.Status.INTERNAL, since = "2.0.0")
    protected BukkitCommandManager(final Plugin owningPlugin, final ExecutionCoordinator<C> commandExecutionCoordinator, final SenderMapper<CommandSender, C> senderMapper) throws InitializationException {
        super(commandExecutionCoordinator, new BukkitPluginRegistrationHandler<C>());
        this.splitAliases = false;
        try {
            ((BukkitPluginRegistrationHandler)this.commandRegistrationHandler()).initialize(this);
        }
        catch (final ReflectiveOperationException exception) {
            throw new InitializationException("Failed to initialize command registration handler", exception);
        }
        this.owningPlugin = owningPlugin;
        this.senderMapper = senderMapper;
        CloudBukkitCapabilities.CAPABLE.forEach(x$0 -> rec$.registerCapability(x$0));
        this.registerCapability(CloudCapability.StandardCapabilities.ROOT_COMMAND_DELETION);
        this.registerCommandPreProcessor(new BukkitCommandPreprocessor<C>(this));
        BukkitParsers.register((CommandManager<Object>)this);
        this.owningPlugin.getServer().getPluginManager().registerEvents((Listener)new CloudBukkitListener((BukkitCommandManager<Object>)this), this.owningPlugin);
        this.registerDefaultExceptionHandlers();
        this.captionRegistry().registerProvider(new BukkitDefaultCaptionsProvider<C>());
    }
    
    @Override
    public final Plugin owningPlugin() {
        return this.owningPlugin;
    }
    
    @Override
    public final SenderMapper<CommandSender, C> senderMapper() {
        return this.senderMapper;
    }
    
    @Override
    public final boolean hasPermission(final C sender, final String permission) {
        return permission.isEmpty() || this.senderMapper.reverse(sender).hasPermission(permission);
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    protected final boolean splitAliases() {
        return this.splitAliases;
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    protected final void splitAliases(final boolean value) {
        this.requireState(RegistrationState.BEFORE_REGISTRATION);
        this.splitAliases = value;
    }
    
    protected final void checkBrigadierCompatibility() throws BrigadierInitializationException {
        if (!this.hasCapability(CloudBukkitCapabilities.BRIGADIER)) {
            throw new BrigadierInitializationException("Missing capability " + CloudBukkitCapabilities.class.getSimpleName() + "." + CloudBukkitCapabilities.BRIGADIER + " (Minecraft version too old? Brigadier was added in 1.13). See the Javadocs for more details");
        }
    }
    
    public synchronized void registerBrigadier() throws BrigadierInitializationException {
        this.requireState(RegistrationState.BEFORE_REGISTRATION);
        this.checkBrigadierCompatibility();
        if (!this.hasCapability(CloudBukkitCapabilities.COMMODORE_BRIGADIER)) {
            throw new BrigadierInitializationException("Missing capability " + CloudBukkitCapabilities.class.getSimpleName() + "." + CloudBukkitCapabilities.COMMODORE_BRIGADIER + " (Minecraft version too new). See the Javadocs for more details");
        }
        final CommandRegistrationHandler<C> handler = this.commandRegistrationHandler();
        if (handler instanceof CloudCommodoreManager) {
            throw new IllegalStateException("Brigadier is already registered! Holder: " + handler);
        }
        try {
            final CloudCommodoreManager<C> cloudCommodoreManager = new CloudCommodoreManager<C>(this);
            cloudCommodoreManager.initialize(this);
            this.commandRegistrationHandler(cloudCommodoreManager);
            this.splitAliases(true);
        }
        catch (final Exception e) {
            throw new BrigadierInitializationException("Unexpected exception initializing " + CloudCommodoreManager.class.getSimpleName(), e);
        }
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @Override
    public boolean hasBrigadierManager() {
        return this.commandRegistrationHandler() instanceof CloudCommodoreManager;
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @Override
    public CloudBrigadierManager<C, ?> brigadierManager() {
        if (this.commandRegistrationHandler() instanceof CloudCommodoreManager) {
            return ((CloudCommodoreManager)this.commandRegistrationHandler()).brigadierManager();
        }
        throw new BrigadierManagerNotPresent("The CloudBrigadierManager is either not supported in the current environment, or it is not enabled.");
    }
    
    private void registerDefaultExceptionHandlers() {
        this.registerDefaultExceptionHandlers(triplet -> this.senderMapper().reverse(triplet.first().sender()).sendMessage(ChatColor.RED + triplet.first().formatCaption(triplet.second(), triplet.third())), pair -> this.owningPlugin().getLogger().log(Level.SEVERE, pair.first(), pair.second()));
    }
    
    final void lockIfBrigadierCapable() {
        if (this.hasCapability(CloudBukkitCapabilities.BRIGADIER)) {
            this.lockRegistration();
        }
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static final class InitializationException extends IllegalStateException
    {
        @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
        public InitializationException(final String message, final Throwable cause) {
            super(message, cause);
        }
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static final class BrigadierInitializationException extends IllegalStateException
    {
        @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
        public BrigadierInitializationException(final String reason) {
            super(reason);
        }
        
        @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
        public BrigadierInitializationException(final String reason, final Throwable cause) {
            super(reason, cause);
        }
    }
}
