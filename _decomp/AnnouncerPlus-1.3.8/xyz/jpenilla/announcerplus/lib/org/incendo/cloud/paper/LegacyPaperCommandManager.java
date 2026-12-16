// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.suggestion.SuggestionListener;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.suggestion.SuggestionListenerFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.BrigadierSetting;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandRegistrationHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CloudCapability;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.CloudBukkitCapabilities;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.state.RegistrationState;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.PluginHolder;
import java.util.function.Function;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.ExecutionCoordinator;
import org.bukkit.plugin.Plugin;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.BrigadierManagerHolder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCommandManager;

public class LegacyPaperCommandManager<C> extends BukkitCommandManager<C>
{
    private BrigadierManagerHolder<C, ?> brigadierManagerHolder;
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public LegacyPaperCommandManager(final Plugin owningPlugin, final ExecutionCoordinator<C> commandExecutionCoordinator, final SenderMapper<CommandSender, C> senderMapper) throws InitializationException {
        super(owningPlugin, commandExecutionCoordinator, senderMapper);
        this.brigadierManagerHolder = null;
        this.registerCommandPreProcessor(new PaperCommandPreprocessor<Object, C>(this, this.senderMapper(), (Function<?, CommandSender>)Function.identity()));
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static LegacyPaperCommandManager<CommandSender> createNative(final Plugin owningPlugin, final ExecutionCoordinator<CommandSender> commandExecutionCoordinator) throws InitializationException {
        return new LegacyPaperCommandManager<CommandSender>(owningPlugin, commandExecutionCoordinator, SenderMapper.identity());
    }
    
    @Override
    public synchronized void registerBrigadier() throws BrigadierInitializationException {
        this.registerBrigadier(true);
    }
    
    @Deprecated
    public synchronized void registerLegacyPaperBrigadier() throws BrigadierInitializationException {
        this.registerBrigadier(false);
    }
    
    private void registerBrigadier(final boolean allowModern) {
        this.requireState(RegistrationState.BEFORE_REGISTRATION);
        this.checkBrigadierCompatibility();
        if (this.brigadierManagerHolder != null) {
            throw new IllegalStateException("Brigadier is already registered! Holder: " + this.brigadierManagerHolder);
        }
        if (!this.hasCapability(CloudBukkitCapabilities.NATIVE_BRIGADIER)) {
            super.registerBrigadier();
        }
        else {
            if (allowModern && CraftBukkitReflection.classExists("io.papermc.paper.command.brigadier.CommandSourceStack")) {
                try {
                    final ModernPaperBrigadier<C, CommandSender> brig = new ModernPaperBrigadier<C, CommandSender>(CommandSender.class, this, this.senderMapper(), () -> rec$.lockRegistration());
                    ((ModernPaperBrigadier)(this.brigadierManagerHolder = brig)).registerPlugin(this.owningPlugin());
                    this.commandRegistrationHandler(brig);
                    return;
                }
                catch (final Exception e) {
                    throw new BrigadierInitializationException("Failed to register ModernPaperBrigadier", e);
                }
            }
            try {
                this.brigadierManagerHolder = new LegacyPaperBrigadier<C>(this);
                Bukkit.getPluginManager().registerEvents((Listener)this.brigadierManagerHolder, this.owningPlugin());
                this.brigadierManagerHolder.brigadierManager().settings().set(BrigadierSetting.FORCE_EXECUTABLE, true);
            }
            catch (final Exception e) {
                throw new BrigadierInitializationException("Failed to register LegacyPaperBrigadier", e);
            }
        }
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @Override
    public boolean hasBrigadierManager() {
        return this.brigadierManagerHolder != null || super.hasBrigadierManager();
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @Override
    public CloudBrigadierManager<C, ?> brigadierManager() {
        if (this.brigadierManagerHolder != null) {
            return this.brigadierManagerHolder.brigadierManager();
        }
        return super.brigadierManager();
    }
    
    public void registerAsynchronousCompletions() throws IllegalStateException {
        this.requireState(RegistrationState.BEFORE_REGISTRATION);
        if (!this.hasCapability(CloudBukkitCapabilities.ASYNCHRONOUS_COMPLETION)) {
            throw new IllegalStateException("Failed to register asynchronous command completion listener.");
        }
        final SuggestionListenerFactory<C> suggestionListenerFactory = SuggestionListenerFactory.create(this);
        final SuggestionListener<C> suggestionListener = suggestionListenerFactory.createListener();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)suggestionListener, this.owningPlugin());
    }
}
