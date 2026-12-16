// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest;

import me.lucko.helper.terminable.module.TerminableModule;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Level;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import ru.elementcraft.commons.paper.SmartLifoCompositeTerminable;
import ru.elementcraft.enderchest.command.SeeEnderChestCommand;
import ru.elementcraft.enderchest.command.MainCommand;
import ru.elementcraft.enderchest.economy.EconomyManager;
import ru.elementcraft.enderchest.service.StorageService;
import ru.elementcraft.enderchest.service.SlotService;
import ru.elementcraft.enderchest.service.ChestService;
import ru.elementcraft.enderchest.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.paper.command.CommandRegistrar;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import org.bukkit.event.Listener;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Modules;
import ru.elementcraft.commons.paper.modules.CommonsPaperAssistedInjectModule;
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
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/enderchest/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "element-ender-chest" })
public final class Main extends PaperPlugin
{
    @NotNull
    protected Bootstrap createBootstrap() {
        return new Bootstrap(new Module[] { Modules.override(new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new PaperModule((Plugin)this), (Module)new CommonsPaperAssistedInjectModule() }).with(new Module[] { (Module)new Main$createBootstrap.Main$createBootstrap$1() }) });
    }
    
    @Singleton
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000X
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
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
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BW\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\b\u0012\u0006\u0010
                                                       \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010
                                                       \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u001d""" }, d2 = { "Lru/elementcraft/enderchest/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "Lorg/bukkit/event/Listener;", "logger", "Lorg/slf4j/Logger;", "commandRegistrar", "Lru/elementcraft/commons/paper/command/CommandRegistrar;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/enderchest/configuration/Configuration;", "chestService", "Lru/elementcraft/enderchest/service/ChestService;", "slotService", "Lru/elementcraft/enderchest/service/SlotService;", "storageService", "Lru/elementcraft/enderchest/service/StorageService;", "economyManager", "Lru/elementcraft/enderchest/economy/EconomyManager;", "mainCommand", "Lru/elementcraft/enderchest/command/MainCommand;", "seeEnderChestCommand", "Lru/elementcraft/enderchest/command/SeeEnderChestCommand;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/commons/paper/command/CommandRegistrar;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/enderchest/service/ChestService;Lru/elementcraft/enderchest/service/SlotService;Lru/elementcraft/enderchest/service/StorageService;Lru/elementcraft/enderchest/economy/EconomyManager;Lru/elementcraft/enderchest/command/MainCommand;Lru/elementcraft/enderchest/command/SeeEnderChestCommand;)V", "compositeTerminable", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "enable", "", "disable", "element-ender-chest" })
    public static final class PluginEntryPoint implements EntryPoint, Listener
    {
        @NotNull
        private final CommandRegistrar commandRegistrar;
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        @NotNull
        private final ChestService chestService;
        @NotNull
        private final SlotService slotService;
        @NotNull
        private final StorageService storageService;
        @NotNull
        private final EconomyManager economyManager;
        @NotNull
        private final MainCommand mainCommand;
        @NotNull
        private final SeeEnderChestCommand seeEnderChestCommand;
        @NotNull
        private final SmartLifoCompositeTerminable compositeTerminable;
        
        @Inject
        public PluginEntryPoint(@NotNull final Logger logger, @NotNull final CommandRegistrar commandRegistrar, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ChestService chestService, @NotNull final SlotService slotService, @NotNull final StorageService storageService, @NotNull final EconomyManager economyManager, @NotNull final MainCommand mainCommand, @NotNull final SeeEnderChestCommand seeEnderChestCommand) {
            Intrinsics.checkNotNullParameter((Object)logger, "logger");
            Intrinsics.checkNotNullParameter((Object)commandRegistrar, "commandRegistrar");
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter((Object)chestService, "chestService");
            Intrinsics.checkNotNullParameter((Object)slotService, "slotService");
            Intrinsics.checkNotNullParameter((Object)storageService, "storageService");
            Intrinsics.checkNotNullParameter((Object)economyManager, "economyManager");
            Intrinsics.checkNotNullParameter((Object)mainCommand, "mainCommand");
            Intrinsics.checkNotNullParameter((Object)seeEnderChestCommand, "seeEnderChestCommand");
            this.commandRegistrar = commandRegistrar;
            this.configurationProvider = configurationProvider;
            this.chestService = chestService;
            this.slotService = slotService;
            this.storageService = storageService;
            this.economyManager = economyManager;
            this.mainCommand = mainCommand;
            this.seeEnderChestCommand = seeEnderChestCommand;
            final Duration.Companion companion = Duration.Companion;
            this.compositeTerminable = new SmartLifoCompositeTerminable(logger, Duration.box-impl(DurationKt.toDuration(120, DurationUnit.SECONDS)), (DefaultConstructorMarker)null);
        }
        
        public void enable() {
            ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger.setGlobalLogLevel(Level.OFF);
            this.configurationProvider.get();
            this.commandRegistrar.builder().commandInstance(new Object[] { this.mainCommand, this.seeEnderChestCommand }).register();
            this.compositeTerminable.bindModule((TerminableModule)this.economyManager);
            this.compositeTerminable.bindModule((TerminableModule)this.slotService);
            this.compositeTerminable.bindModule((TerminableModule)this.storageService);
            this.compositeTerminable.bindModule((TerminableModule)this.chestService);
        }
        
        public void disable() {
            this.compositeTerminable.closeAndReportException();
        }
    }
}
