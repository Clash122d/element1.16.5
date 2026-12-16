// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans;

import ru.elementcraft.clans.model.entity.PlayerData;
import java.util.UUID;
import ru.elementcraft.clans.model.ClanFeature;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.clans.model.MemberPermission;
import me.lucko.helper.terminable.module.TerminableModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import ru.elementcraft.commons.paper.SmartLifoCompositeTerminable;
import ru.elementcraft.clans.configuration.gui.WarTargetSelectMenuConfiguration;
import ru.elementcraft.clans.configuration.gui.BoostShopGuiConfiguration;
import ru.elementcraft.clans.configuration.gui.MainGuiWithClanConfiguration;
import ru.elementcraft.clans.controller.ClanWarController;
import ru.elementcraft.clans.controller.KillsAndDeathsListener;
import ru.elementcraft.clans.controller.ClanEffectsAndExperienceController;
import ru.elementcraft.clans.controller.PlaceholderService;
import ru.elementcraft.clans.view.MenuService;
import ru.elementcraft.clans.controller.PlayerDamageEventProvider;
import ru.elementcraft.clans.controller.TextInputService;
import ru.elementcraft.clans.view.BroadcastMessageDemonstrator;
import org.slf4j.Logger;
import ru.elementcraft.clans.commands.ClanChatCommand;
import ru.elementcraft.clans.controller.ClanController;
import ru.elementcraft.clans.controller.DataService;
import ru.elementcraft.clans.commands.ClanWarCommand;
import ru.elementcraft.clans.commands.ClanCommand;
import ru.elementcraft.commons.paper.command.CommandRegistrar;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import org.bukkit.event.Listener;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Modules;
import ru.elementcraft.commons.paper.modules.PaperModule;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.universal.bootstrap.modules.AssistedInjectModule;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.clans.assistedinject.WarProcessFactory;
import ru.elementcraft.commons.universal.bootstrap.modules.EntryPointModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.universal.bootstrap.Bootstrap;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.paper.PaperPlugin;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0014
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\u0018\u0000 \b2\u00020\u0001:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006	""" }, d2 = { "Lru/elementcraft/clans/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "API", "Companion", "element-clans" })
public final class Main extends PaperPlugin
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    public static final String NBT_WAR_REWARD_BOX_ID = "clanWarRewardBox";
    public static API api;
    
    @NotNull
    protected Bootstrap createBootstrap() {
        final Module[] array = { null };
        final int n = 0;
        final Module[] array3;
        final Module[] array2 = array3 = new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), null, null };
        final int n2 = 1;
        final String packageName = WarProcessFactory.class.getPackageName();
        Intrinsics.checkNotNullExpressionValue((Object)packageName, "getPackageName(...)");
        final ClassLoader classLoader = this.getClassLoader();
        Intrinsics.checkNotNullExpressionValue((Object)classLoader, "getClassLoader(...)");
        array3[n2] = (Module)new AssistedInjectModule(packageName, classLoader);
        array2[2] = (Module)new PaperModule((Plugin)this);
        array[n] = Modules.override(array2).with(new Module[] { (Module)new Main$createBootstrap.Main$createBootstrap$1(this) });
        return new Bootstrap(array);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Singleton
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000¦\u0001
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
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
                                                       \u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u00dd\u0001\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020	0\u0004\u0012\u0006\u0010
                                                       \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0004\u0012\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0004\u0012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0004\u0012\u0006\u0010.\u001a\u00020/¢\u0006\u0004\b0\u00101J\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u000205H\u0016J\b\u00107\u001a\u000205H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020	0\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010
                                                       \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010"\u001a\u00020#X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u00068""" }, d2 = { "Lru/elementcraft/clans/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "Lorg/bukkit/event/Listener;", "configuration", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/Configuration;", "messages", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "menus", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "commandRegistrar", "Lru/elementcraft/commons/paper/command/CommandRegistrar;", "clanCommand", "Lru/elementcraft/clans/commands/ClanCommand;", "clanWarCommand", "Lru/elementcraft/clans/commands/ClanWarCommand;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "clanChatCommand", "Lru/elementcraft/clans/commands/ClanChatCommand;", "logger", "Lorg/slf4j/Logger;", "broadcastMessageDemonstrator", "Lru/elementcraft/clans/view/BroadcastMessageDemonstrator;", "textInputService", "Lru/elementcraft/clans/controller/TextInputService;", "playerDamageEventProvider", "Lru/elementcraft/clans/controller/PlayerDamageEventProvider;", "menuService", "Lru/elementcraft/clans/view/MenuService;", "placeholderService", "Lru/elementcraft/clans/controller/PlaceholderService;", "clanEffectsAndExperienceController", "Lru/elementcraft/clans/controller/ClanEffectsAndExperienceController;", "killsAndDeathsListener", "Lru/elementcraft/clans/controller/KillsAndDeathsListener;", "clanWarController", "Lru/elementcraft/clans/controller/ClanWarController;", "mainGuiWithClanConfig", "Lru/elementcraft/clans/configuration/gui/MainGuiWithClanConfiguration;", "boostShopConfig", "Lru/elementcraft/clans/configuration/gui/BoostShopGuiConfiguration;", "clanSelectMenuConfig", "Lru/elementcraft/clans/configuration/gui/WarTargetSelectMenuConfiguration;", "api", "Lru/elementcraft/clans/Main$API;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/paper/command/CommandRegistrar;Lru/elementcraft/clans/commands/ClanCommand;Lru/elementcraft/clans/commands/ClanWarCommand;Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/clans/controller/ClanController;Lru/elementcraft/clans/commands/ClanChatCommand;Lorg/slf4j/Logger;Lru/elementcraft/clans/view/BroadcastMessageDemonstrator;Lru/elementcraft/clans/controller/TextInputService;Lru/elementcraft/clans/controller/PlayerDamageEventProvider;Lru/elementcraft/clans/view/MenuService;Lru/elementcraft/clans/controller/PlaceholderService;Lru/elementcraft/clans/controller/ClanEffectsAndExperienceController;Lru/elementcraft/clans/controller/KillsAndDeathsListener;Lru/elementcraft/clans/controller/ClanWarController;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/Main$API;)V", "terminableRegistry", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "enable", "", "disable", "printConfigurationWarnings", "element-clans" })
    @SourceDebugExtension({ """
                            SMAP
                            Main.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 Main.kt
                            ru/elementcraft/clans/Main$PluginEntryPoint
                            + 2 fake.kt
                            kotlin/jvm/internal/FakeKt
                            *L
                            1#1,232:1
                            1#2:233
                            *E
                            """ })
    public static final class PluginEntryPoint implements EntryPoint, Listener
    {
        @NotNull
        private final ConfigurationProvider<Configuration> configuration;
        @NotNull
        private final ConfigurationProvider<MessagesConfiguration> messages;
        @NotNull
        private final ConfigurationProvider<MenusConfiguration> menus;
        @NotNull
        private final CommandRegistrar commandRegistrar;
        @NotNull
        private final ClanCommand clanCommand;
        @NotNull
        private final ClanWarCommand clanWarCommand;
        @NotNull
        private final DataService dataService;
        @NotNull
        private final ClanController clanController;
        @NotNull
        private final ClanChatCommand clanChatCommand;
        @NotNull
        private final Logger logger;
        @NotNull
        private final BroadcastMessageDemonstrator broadcastMessageDemonstrator;
        @NotNull
        private final TextInputService textInputService;
        @NotNull
        private final PlayerDamageEventProvider playerDamageEventProvider;
        @NotNull
        private final MenuService menuService;
        @NotNull
        private final PlaceholderService placeholderService;
        @NotNull
        private final ClanEffectsAndExperienceController clanEffectsAndExperienceController;
        @NotNull
        private final KillsAndDeathsListener killsAndDeathsListener;
        @NotNull
        private final ClanWarController clanWarController;
        @NotNull
        private final ConfigurationProvider<MainGuiWithClanConfiguration> mainGuiWithClanConfig;
        @NotNull
        private final ConfigurationProvider<BoostShopGuiConfiguration> boostShopConfig;
        @NotNull
        private final ConfigurationProvider<WarTargetSelectMenuConfiguration> clanSelectMenuConfig;
        @NotNull
        private final API api;
        @NotNull
        private final SmartLifoCompositeTerminable terminableRegistry;
        
        @Inject
        public PluginEntryPoint(@NotNull final ConfigurationProvider<Configuration> configuration, @NotNull final ConfigurationProvider<MessagesConfiguration> messages, @NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final CommandRegistrar commandRegistrar, @NotNull final ClanCommand clanCommand, @NotNull final ClanWarCommand clanWarCommand, @NotNull final DataService dataService, @NotNull final ClanController clanController, @NotNull final ClanChatCommand clanChatCommand, @NotNull final Logger logger, @NotNull final BroadcastMessageDemonstrator broadcastMessageDemonstrator, @NotNull final TextInputService textInputService, @NotNull final PlayerDamageEventProvider playerDamageEventProvider, @NotNull final MenuService menuService, @NotNull final PlaceholderService placeholderService, @NotNull final ClanEffectsAndExperienceController clanEffectsAndExperienceController, @NotNull final KillsAndDeathsListener killsAndDeathsListener, @NotNull final ClanWarController clanWarController, @NotNull final ConfigurationProvider<MainGuiWithClanConfiguration> mainGuiWithClanConfig, @NotNull final ConfigurationProvider<BoostShopGuiConfiguration> boostShopConfig, @NotNull final ConfigurationProvider<WarTargetSelectMenuConfiguration> clanSelectMenuConfig, @NotNull final API api) {
            Intrinsics.checkNotNullParameter((Object)configuration, "configuration");
            Intrinsics.checkNotNullParameter((Object)messages, "messages");
            Intrinsics.checkNotNullParameter((Object)menus, "menus");
            Intrinsics.checkNotNullParameter((Object)commandRegistrar, "commandRegistrar");
            Intrinsics.checkNotNullParameter((Object)clanCommand, "clanCommand");
            Intrinsics.checkNotNullParameter((Object)clanWarCommand, "clanWarCommand");
            Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
            Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
            Intrinsics.checkNotNullParameter((Object)clanChatCommand, "clanChatCommand");
            Intrinsics.checkNotNullParameter((Object)logger, "logger");
            Intrinsics.checkNotNullParameter((Object)broadcastMessageDemonstrator, "broadcastMessageDemonstrator");
            Intrinsics.checkNotNullParameter((Object)textInputService, "textInputService");
            Intrinsics.checkNotNullParameter((Object)playerDamageEventProvider, "playerDamageEventProvider");
            Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
            Intrinsics.checkNotNullParameter((Object)placeholderService, "placeholderService");
            Intrinsics.checkNotNullParameter((Object)clanEffectsAndExperienceController, "clanEffectsAndExperienceController");
            Intrinsics.checkNotNullParameter((Object)killsAndDeathsListener, "killsAndDeathsListener");
            Intrinsics.checkNotNullParameter((Object)clanWarController, "clanWarController");
            Intrinsics.checkNotNullParameter((Object)mainGuiWithClanConfig, "mainGuiWithClanConfig");
            Intrinsics.checkNotNullParameter((Object)boostShopConfig, "boostShopConfig");
            Intrinsics.checkNotNullParameter((Object)clanSelectMenuConfig, "clanSelectMenuConfig");
            Intrinsics.checkNotNullParameter((Object)api, "api");
            this.configuration = configuration;
            this.messages = messages;
            this.menus = menus;
            this.commandRegistrar = commandRegistrar;
            this.clanCommand = clanCommand;
            this.clanWarCommand = clanWarCommand;
            this.dataService = dataService;
            this.clanController = clanController;
            this.clanChatCommand = clanChatCommand;
            this.logger = logger;
            this.broadcastMessageDemonstrator = broadcastMessageDemonstrator;
            this.textInputService = textInputService;
            this.playerDamageEventProvider = playerDamageEventProvider;
            this.menuService = menuService;
            this.placeholderService = placeholderService;
            this.clanEffectsAndExperienceController = clanEffectsAndExperienceController;
            this.killsAndDeathsListener = killsAndDeathsListener;
            this.clanWarController = clanWarController;
            this.mainGuiWithClanConfig = mainGuiWithClanConfig;
            this.boostShopConfig = boostShopConfig;
            this.clanSelectMenuConfig = clanSelectMenuConfig;
            this.api = api;
            final Logger logger2 = this.logger;
            final Duration.Companion companion = Duration.Companion;
            this.terminableRegistry = new SmartLifoCompositeTerminable(logger2, Duration.box-impl(DurationKt.toDuration(2, DurationUnit.MINUTES)), (DefaultConstructorMarker)null);
        }
        
        public void enable() {
            Main.Companion.setApi(this.api);
            this.configuration.get();
            this.messages.get();
            this.menus.get();
            this.mainGuiWithClanConfig.get();
            this.boostShopConfig.get();
            this.clanSelectMenuConfig.get();
            this.terminableRegistry.bindModule((TerminableModule)this.dataService);
            this.terminableRegistry.bindModule((TerminableModule)this.clanController);
            this.terminableRegistry.bindModule((TerminableModule)this.broadcastMessageDemonstrator);
            this.terminableRegistry.bindModule((TerminableModule)this.textInputService);
            this.terminableRegistry.bindModule((TerminableModule)this.playerDamageEventProvider);
            this.terminableRegistry.bindModule((TerminableModule)this.menuService);
            this.terminableRegistry.bindModule((TerminableModule)this.placeholderService);
            this.terminableRegistry.bindModule((TerminableModule)this.clanEffectsAndExperienceController);
            this.terminableRegistry.bindModule((TerminableModule)this.killsAndDeathsListener);
            this.terminableRegistry.bindModule((TerminableModule)this.clanWarController);
            this.commandRegistrar.builder().commandInstance(new Object[] { this.clanCommand, this.clanChatCommand, this.clanWarCommand }).register();
            this.printConfigurationWarnings();
        }
        
        public void disable() {
            this.terminableRegistry.closeAndReportException();
        }
        
        private final void printConfigurationWarnings() {
            String it = SequencesKt.joinToString$default(SequencesKt.map(SequencesKt.filterNot(CollectionsKt.asSequence((Iterable)MemberPermission.getEntries()), PluginEntryPoint::printConfigurationWarnings$lambda$0), PluginEntryPoint::printConfigurationWarnings$lambda$1), (CharSequence)",", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
            final int n = 0;
            final String s = (it.length() == 0) ? null : it;
            if (s != null) {
                it = s;
                final int n2 = 0;
                this.logger.warn("'No permission' messages for permissions '" + it + "' are missing");
            }
            it = SequencesKt.joinToString$default(SequencesKt.map(SequencesKt.filterNot(CollectionsKt.asSequence((Iterable)ClanFeature.getEntries()), PluginEntryPoint::printConfigurationWarnings$lambda$4), PluginEntryPoint::printConfigurationWarnings$lambda$5), (CharSequence)",", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
            final int n3 = 0;
            final String s2 = (it.length() == 0) ? null : it;
            if (s2 != null) {
                it = s2;
                final int n4 = 0;
                this.logger.warn("'No clan feature' messages for clan features '" + it + "' are missing");
            }
        }
        
        private static final boolean printConfigurationWarnings$lambda$0(final PluginEntryPoint this$0, final MemberPermission it) {
            Intrinsics.checkNotNullParameter((Object)it, "it");
            return ((MessagesConfiguration)this$0.messages.get()).getErrors().getNoPermission().containsKey(it);
        }
        
        private static final String printConfigurationWarnings$lambda$1(final MemberPermission it) {
            Intrinsics.checkNotNullParameter((Object)it, "it");
            return it.name();
        }
        
        private static final boolean printConfigurationWarnings$lambda$4(final PluginEntryPoint this$0, final ClanFeature it) {
            Intrinsics.checkNotNullParameter((Object)it, "it");
            return ((MessagesConfiguration)this$0.messages.get()).getErrors().getNoClanFeature().containsKey(it);
        }
        
        private static final String printConfigurationWarnings$lambda$5(final ClanFeature it) {
            Intrinsics.checkNotNullParameter((Object)it, "it");
            return it.name();
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001e
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006
                                                       """ }, d2 = { "Lru/elementcraft/clans/Main$API;", "", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "<init>", "(Lru/elementcraft/clans/controller/ClanController;)V", "getPlayerData", "Lru/elementcraft/clans/model/entity/PlayerData;", "playerUUID", "Ljava/util/UUID;", "element-clans" })
    public static final class API
    {
        @NotNull
        private final ClanController clanController;
        
        @Inject
        public API(@NotNull final ClanController clanController) {
            Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
            this.clanController = clanController;
        }
        
        @NotNull
        public final PlayerData getPlayerData(@NotNull final UUID playerUUID) {
            Intrinsics.checkNotNullParameter((Object)playerUUID, "playerUUID");
            return this.clanController.getPlayerData(playerUUID);
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001a
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002
                                                       \u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\b\u0010	"\u0004\b
                                                       \u0010\u000b¨\u0006\f""" }, d2 = { "Lru/elementcraft/clans/Main$Companion;", "", "<init>", "()V", "NBT_WAR_REWARD_BOX_ID", "", "api", "Lru/elementcraft/clans/Main$API;", "getApi", "()Lru/elementcraft/clans/Main$API;", "setApi", "(Lru/elementcraft/clans/Main$API;)V", "element-clans" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final API getApi() {
            final API api = Main.api;
            if (api != null) {
                return api;
            }
            Intrinsics.throwUninitializedPropertyAccessException("api");
            return null;
        }
        
        public final void setApi(@NotNull final API <set-?>) {
            Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
            Main.api = <set-?>;
        }
    }
}
