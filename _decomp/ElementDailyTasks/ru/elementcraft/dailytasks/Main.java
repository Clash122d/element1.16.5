// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks;

import me.lucko.helper.terminable.module.TerminableModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import ru.elementcraft.commons.paper.SmartLifoCompositeTerminable;
import ru.elementcraft.dailytasks.service.MenuService;
import ru.elementcraft.dailytasks.service.DailyTasksService;
import ru.elementcraft.dailytasks.commands.DailyCommand;
import ru.elementcraft.dailytasks.commands.ElementDailyTasksCommand;
import ru.elementcraft.commons.paper.command.CommandRegistrar;
import ru.elementcraft.dailytasks.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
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
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/dailytasks/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "element-daily-tasks" })
public final class Main extends PaperPlugin
{
    @NotNull
    protected Bootstrap createBootstrap() {
        return new Bootstrap(new Module[] { Modules.override(new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new PaperModule((Plugin)this), (Module)new CommonsPaperAssistedInjectModule() }).with(new Module[] { (Module)new Main$createBootstrap.Main$createBootstrap$1() }) });
    }
    
    @Singleton
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000L
                                                       \u0002\u0018\u0002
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
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                       \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010
                                                       \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u0019""" }, d2 = { "Lru/elementcraft/dailytasks/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "Lorg/bukkit/event/Listener;", "logger", "Lorg/slf4j/Logger;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "commandRegistrar", "Lru/elementcraft/commons/paper/command/CommandRegistrar;", "elementDailyTasksCommand", "Lru/elementcraft/dailytasks/commands/ElementDailyTasksCommand;", "dailyCommand", "Lru/elementcraft/dailytasks/commands/DailyCommand;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "menuService", "Lru/elementcraft/dailytasks/service/MenuService;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/paper/command/CommandRegistrar;Lru/elementcraft/dailytasks/commands/ElementDailyTasksCommand;Lru/elementcraft/dailytasks/commands/DailyCommand;Lru/elementcraft/dailytasks/service/DailyTasksService;Lru/elementcraft/dailytasks/service/MenuService;)V", "compositeTerminable", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "enable", "", "disable", "element-daily-tasks" })
    public static final class PluginEntryPoint implements EntryPoint, Listener
    {
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        @NotNull
        private final CommandRegistrar commandRegistrar;
        @NotNull
        private final ElementDailyTasksCommand elementDailyTasksCommand;
        @NotNull
        private final DailyCommand dailyCommand;
        @NotNull
        private final DailyTasksService dailyTasksService;
        @NotNull
        private final MenuService menuService;
        @NotNull
        private final SmartLifoCompositeTerminable compositeTerminable;
        
        @Inject
        public PluginEntryPoint(@NotNull final Logger logger, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final CommandRegistrar commandRegistrar, @NotNull final ElementDailyTasksCommand elementDailyTasksCommand, @NotNull final DailyCommand dailyCommand, @NotNull final DailyTasksService dailyTasksService, @NotNull final MenuService menuService) {
            Intrinsics.checkNotNullParameter((Object)logger, "logger");
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter((Object)commandRegistrar, "commandRegistrar");
            Intrinsics.checkNotNullParameter((Object)elementDailyTasksCommand, "elementDailyTasksCommand");
            Intrinsics.checkNotNullParameter((Object)dailyCommand, "dailyCommand");
            Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
            Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
            this.configurationProvider = configurationProvider;
            this.commandRegistrar = commandRegistrar;
            this.elementDailyTasksCommand = elementDailyTasksCommand;
            this.dailyCommand = dailyCommand;
            this.dailyTasksService = dailyTasksService;
            this.menuService = menuService;
            final Duration.Companion companion = Duration.Companion;
            this.compositeTerminable = new SmartLifoCompositeTerminable(logger, Duration.box-impl(DurationKt.toDuration(120, DurationUnit.SECONDS)), (DefaultConstructorMarker)null);
        }
        
        public void enable() {
            this.configurationProvider.get();
            this.commandRegistrar.builder().commandInstance(new Object[] { this.elementDailyTasksCommand, this.dailyCommand }).register();
            this.compositeTerminable.bindModule((TerminableModule)this.dailyTasksService);
            this.compositeTerminable.bindModule((TerminableModule)this.menuService);
        }
        
        public void disable() {
            this.compositeTerminable.closeAndReportException();
        }
    }
}
