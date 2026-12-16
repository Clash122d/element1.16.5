// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant;

import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ForkJoinPool;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.command.CommandRegistrar;
import ru.elementcraft.grant.commands.DonateCommand;
import ru.elementcraft.grant.configuration.DonateGiveGuiConfiguration;
import ru.elementcraft.grant.commands.ElementWrapperArgument;
import ru.elementcraft.grant.service.GivenElementUpdater;
import ru.elementcraft.grant.commands.ElementGrantCommand;
import ru.elementcraft.grant.commands.ElementCommand;
import ru.elementcraft.grant.service.PlayerJoinNotifier;
import ru.elementcraft.grant.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.grant.repository.GrantRepository;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Modules;
import ru.elementcraft.commons.paper.modules.PaperModule;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.universal.bootstrap.modules.EntryPointModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.universal.bootstrap.Bootstrap;
import kotlin.Metadata;
import ru.elementcraft.commons.paper.PaperPlugin;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0014
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/grant/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "element-grant" })
public final class Main extends PaperPlugin
{
    @NotNull
    protected Bootstrap createBootstrap() {
        return new Bootstrap(new Module[] { Modules.override(new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new PaperModule((Plugin)this) }).with(new Module[] { (Module)new Main$createBootstrap.Main$createBootstrap$1() }) });
    }
    
    @Singleton
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000T
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Be\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                       \u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010	\u001a\u00020
                                                       X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u001d""" }, d2 = { "Lru/elementcraft/grant/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "grantRepository", "Lru/elementcraft/grant/repository/GrantRepository;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/grant/configuration/Configuration;", "playerJoinNotifier", "Lru/elementcraft/grant/service/PlayerJoinNotifier;", "elementCommand", "Lru/elementcraft/grant/commands/ElementCommand;", "elementGrantCommand", "Lru/elementcraft/grant/commands/ElementGrantCommand;", "givenElementUpdater", "Lru/elementcraft/grant/service/GivenElementUpdater;", "elementWrapperArgument", "Lru/elementcraft/grant/commands/ElementWrapperArgument;", "donateGiveGuiConfiguration", "Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration;", "donateCommand", "Lru/elementcraft/grant/commands/DonateCommand;", "commandRegistrar", "Lru/elementcraft/commons/paper/command/CommandRegistrar;", "<init>", "(Lru/elementcraft/grant/repository/GrantRepository;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/grant/service/PlayerJoinNotifier;Lru/elementcraft/grant/commands/ElementCommand;Lru/elementcraft/grant/commands/ElementGrantCommand;Lru/elementcraft/grant/service/GivenElementUpdater;Lru/elementcraft/grant/commands/ElementWrapperArgument;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/grant/commands/DonateCommand;Lru/elementcraft/commons/paper/command/CommandRegistrar;)V", "enable", "", "disable", "registerCommands", "element-grant" })
    public static final class PluginEntryPoint implements EntryPoint
    {
        @NotNull
        private final GrantRepository grantRepository;
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        @NotNull
        private final PlayerJoinNotifier playerJoinNotifier;
        @NotNull
        private final ElementCommand elementCommand;
        @NotNull
        private final ElementGrantCommand elementGrantCommand;
        @NotNull
        private final GivenElementUpdater givenElementUpdater;
        @NotNull
        private final ElementWrapperArgument elementWrapperArgument;
        @NotNull
        private final ConfigurationProvider<DonateGiveGuiConfiguration> donateGiveGuiConfiguration;
        @NotNull
        private final DonateCommand donateCommand;
        @NotNull
        private final CommandRegistrar commandRegistrar;
        
        @Inject
        public PluginEntryPoint(@NotNull final GrantRepository grantRepository, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final PlayerJoinNotifier playerJoinNotifier, @NotNull final ElementCommand elementCommand, @NotNull final ElementGrantCommand elementGrantCommand, @NotNull final GivenElementUpdater givenElementUpdater, @NotNull final ElementWrapperArgument elementWrapperArgument, @NotNull final ConfigurationProvider<DonateGiveGuiConfiguration> donateGiveGuiConfiguration, @NotNull final DonateCommand donateCommand, @NotNull final CommandRegistrar commandRegistrar) {
            Intrinsics.checkNotNullParameter((Object)grantRepository, "grantRepository");
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter((Object)playerJoinNotifier, "playerJoinNotifier");
            Intrinsics.checkNotNullParameter((Object)elementCommand, "elementCommand");
            Intrinsics.checkNotNullParameter((Object)elementGrantCommand, "elementGrantCommand");
            Intrinsics.checkNotNullParameter((Object)givenElementUpdater, "givenElementUpdater");
            Intrinsics.checkNotNullParameter((Object)elementWrapperArgument, "elementWrapperArgument");
            Intrinsics.checkNotNullParameter((Object)donateGiveGuiConfiguration, "donateGiveGuiConfiguration");
            Intrinsics.checkNotNullParameter((Object)donateCommand, "donateCommand");
            Intrinsics.checkNotNullParameter((Object)commandRegistrar, "commandRegistrar");
            this.grantRepository = grantRepository;
            this.configurationProvider = configurationProvider;
            this.playerJoinNotifier = playerJoinNotifier;
            this.elementCommand = elementCommand;
            this.elementGrantCommand = elementGrantCommand;
            this.givenElementUpdater = givenElementUpdater;
            this.elementWrapperArgument = elementWrapperArgument;
            this.donateGiveGuiConfiguration = donateGiveGuiConfiguration;
            this.donateCommand = donateCommand;
            this.commandRegistrar = commandRegistrar;
        }
        
        public void enable() {
            this.configurationProvider.get();
            this.donateGiveGuiConfiguration.get();
            this.donateCommand.reload();
            this.grantRepository.setup();
            this.registerCommands();
            this.playerJoinNotifier.setup();
            this.givenElementUpdater.setup();
        }
        
        public void disable() {
            this.playerJoinNotifier.destroy();
            this.givenElementUpdater.destroy();
            ForkJoinPool.commonPool().awaitQuiescence(30L, TimeUnit.SECONDS);
            this.grantRepository.destroy();
        }
        
        private final void registerCommands() {
            this.commandRegistrar.builder().commandInstance(new Object[] { this.elementCommand, this.donateCommand, this.elementGrantCommand }).argument((Class)ElementWrapper.class, (OneArgument)this.elementWrapperArgument).register();
        }
    }
}
