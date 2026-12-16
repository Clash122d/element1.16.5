// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.view;

import ru.elementcraft.clans.model.entity.PlayerData;
import ru.elementcraft.clans.model.PlayerDataSnapshot;
import ru.elementcraft.clans.model.exception.TargetNotInCallerClanException;
import ru.elementcraft.commons.paper.LocalOfflinePlayer;
import ru.elementcraft.clans.model.exception.NoPermissionException;
import ru.elementcraft.clans.model.MemberPermission;
import java.util.function.BiFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function0;
import ru.elementcraft.clans.model.result.ClanCreateResult;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.command.CommandSender;
import kotlin.Unit;
import ru.elementcraft.clans.model.BankTransaction;
import java.util.Collection;
import ru.elementcraft.clans.model.exception.NoClanFeatureException;
import ru.elementcraft.clans.model.ClanFeature;
import ru.elementcraft.clans.model.entity.ClanData;
import ru.elementcraft.clans.model.ClanDataSnapshot;
import ru.elementcraft.clans.model.exception.CallerNotInClanException;
import java.util.UUID;
import ru.elementcraft.clans.model.Faction;
import java.util.Map;
import kotlin.jvm.internal.Ref;
import ru.boomearo.menuinv.api.session.InventorySession;
import me.lucko.helper.promise.Promise;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.paper.NamelessPluginPage;
import ru.boomearo.menuinv.api.Menu;
import ru.boomearo.menuinv.api.PluginPage;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.clans.model.MemberRole;
import ru.elementcraft.commons.paper.ExtensionsKt;
import org.bukkit.entity.Player;
import java.util.Iterator;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.collections.SetsKt;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.clans.model.menu.ElementClansMenu;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.clans.model.menu.impl.ClanWarTargetSelectMenu;
import ru.elementcraft.clans.model.menu.impl.HelpLevelsMenu;
import ru.elementcraft.clans.model.menu.impl.HelpUpgradeMenu;
import ru.elementcraft.clans.model.menu.impl.BuyBoostMenu;
import ru.elementcraft.clans.model.menu.impl.MainMenuWithClan;
import ru.elementcraft.clans.model.menu.impl.MainMenuWithoutClan;
import ru.elementcraft.clans.model.menu.impl.ClanLeaderPanelMenu;
import ru.elementcraft.clans.model.menu.impl.ClanLevelsMenu;
import ru.elementcraft.clans.model.menu.impl.ConfirmationMenu;
import ru.elementcraft.clans.model.menu.impl.ClanMemberControlMenu;
import ru.elementcraft.clans.model.menu.impl.ClanMembersMenu;
import ru.elementcraft.clans.model.menu.impl.ClanExchangeMenu;
import org.slf4j.Logger;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.clans.model.menu.impl.FactionSelectMenu;
import ru.elementcraft.clans.model.menu.impl.ClanFactionsLeadersMenu;
import org.bukkit.Server;
import ru.elementcraft.clans.model.menu.impl.ClanBankMenu;
import ru.elementcraft.clans.controller.ClanController;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.controller.DataService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u00d4\u0001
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
                                                   \u0002\b\u0004
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u000b
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u00c5\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020"\u0012\u0006\u0010#\u001a\u00020$\u0012\u0006\u0010%\u001a\u00020&\u0012\u0006\u0010'\u001a\u00020(\u0012\u0006\u0010)\u001a\u00020*\u0012\u0006\u0010+\u001a\u00020,\u0012\u0006\u0010-\u001a\u00020.¢\u0006\u0004\b/\u00100J\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0016J\u0006\u0010=\u001a\u00020:J\u000e\u0010>\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u000e\u0010A\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u000e\u0010B\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010?\u001a\u00020@2\u0006\u0010F\u001a\u00020GJ\u000e\u0010H\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u000e\u0010I\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u000e\u0010J\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u000e\u0010K\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u000e\u0010L\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u000e\u0010M\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u000e\u0010N\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u000e\u0010O\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u000e\u0010P\u001a\u00020:2\u0006\u0010?\u001a\u00020@J\u0016\u0010Q\u001a\u00020:2\u0006\u0010?\u001a\u00020@2\u0006\u0010R\u001a\u00020SR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010
                                                   \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010!\u001a\u00020"X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0019\u00101\u001a
                                                    3*\u0004\u0018\u00010202¢\u0006\b
                                                   \u0000\u001a\u0004\b4\u00105R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020807X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006T""" }, d2 = { "Lru/elementcraft/clans/view/MenuService;", "Lme/lucko/helper/terminable/module/TerminableModule;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "clanBankMenu", "Lru/elementcraft/clans/model/menu/impl/ClanBankMenu;", "server", "Lorg/bukkit/Server;", "clanFactionsLeadersMenu", "Lru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu;", "factionSelectMenu", "Lru/elementcraft/clans/model/menu/impl/FactionSelectMenu;", "messages", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "config", "Lru/elementcraft/clans/configuration/Configuration;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "logger", "Lorg/slf4j/Logger;", "clanExchangeMenu", "Lru/elementcraft/clans/model/menu/impl/ClanExchangeMenu;", "clanMembersMenu", "Lru/elementcraft/clans/model/menu/impl/ClanMembersMenu;", "clanMemberControlMenu", "Lru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu;", "confirmationMenu", "Lru/elementcraft/clans/model/menu/impl/ConfirmationMenu;", "clanLevelsMenu", "Lru/elementcraft/clans/model/menu/impl/ClanLevelsMenu;", "clanLeaderPanelMenu", "Lru/elementcraft/clans/model/menu/impl/ClanLeaderPanelMenu;", "mainMenuWithoutClan", "Lru/elementcraft/clans/model/menu/impl/MainMenuWithoutClan;", "mainMenuWithClan", "Lru/elementcraft/clans/model/menu/impl/MainMenuWithClan;", "buyBoostMenu", "Lru/elementcraft/clans/model/menu/impl/BuyBoostMenu;", "helpUpgradeMenu", "Lru/elementcraft/clans/model/menu/impl/HelpUpgradeMenu;", "helpLevelsMenu", "Lru/elementcraft/clans/model/menu/impl/HelpLevelsMenu;", "clanWarTargetSelectMenu", "Lru/elementcraft/clans/model/menu/impl/ClanWarTargetSelectMenu;", "<init>", "(Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/clans/controller/ClanController;Lru/elementcraft/clans/model/menu/impl/ClanBankMenu;Lorg/bukkit/Server;Lru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu;Lru/elementcraft/clans/model/menu/impl/FactionSelectMenu;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/view/ViewService;Lorg/slf4j/Logger;Lru/elementcraft/clans/model/menu/impl/ClanExchangeMenu;Lru/elementcraft/clans/model/menu/impl/ClanMembersMenu;Lru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu;Lru/elementcraft/clans/model/menu/impl/ConfirmationMenu;Lru/elementcraft/clans/model/menu/impl/ClanLevelsMenu;Lru/elementcraft/clans/model/menu/impl/ClanLeaderPanelMenu;Lru/elementcraft/clans/model/menu/impl/MainMenuWithoutClan;Lru/elementcraft/clans/model/menu/impl/MainMenuWithClan;Lru/elementcraft/clans/model/menu/impl/BuyBoostMenu;Lru/elementcraft/clans/model/menu/impl/HelpUpgradeMenu;Lru/elementcraft/clans/model/menu/impl/HelpLevelsMenu;Lru/elementcraft/clans/model/menu/impl/ClanWarTargetSelectMenu;)V", "iconUpdateExecutorService", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getIconUpdateExecutorService", "()Ljava/util/concurrent/ExecutorService;", "menus", "", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "reload", "openMainMenu", "player", "Lorg/bukkit/entity/Player;", "openHelpUpgradeMenu", "openHelpLevelsMenu", "openConfirmationMenu", "Lme/lucko/helper/promise/Promise;", "", "title", "Lnet/kyori/adventure/text/Component;", "openClanLeaderPanel", "openClanLevelsMenu", "openBuyBoostsMenu", "openClanBank", "openClanExchangeMenu", "openClanMembersMenu", "openClanCreationMenu", "openFactionsLeadersMenu", "openClanWarMenu", "openMemberManagement", "targetPlayerUuid", "Ljava/util/UUID;", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        MenuService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MenuService.kt
                        ru/elementcraft/clans/view/MenuService
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,300:1
                        1863#2,2:301
                        1279#2,2:303
                        1293#2,2:305
                        1296#2:308
                        1279#2,2:309
                        1293#2,4:311
                        1#3:307
                        *S KotlinDebug
                        *F
                        + 1 MenuService.kt
                        ru/elementcraft/clans/view/MenuService
                        *L
                        71#1:301,2
                        200#1:303,2
                        200#1:305,2
                        200#1:308
                        243#1:309,2
                        243#1:311,4
                        *E
                        """ })
public final class MenuService implements TerminableModule
{
    @NotNull
    private final DataService dataService;
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final ClanBankMenu clanBankMenu;
    @NotNull
    private final Server server;
    @NotNull
    private final ClanFactionsLeadersMenu clanFactionsLeadersMenu;
    @NotNull
    private final FactionSelectMenu factionSelectMenu;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messages;
    @NotNull
    private final ConfigurationProvider<Configuration> config;
    @NotNull
    private final ViewService viewService;
    @NotNull
    private final Logger logger;
    @NotNull
    private final ClanExchangeMenu clanExchangeMenu;
    @NotNull
    private final ClanMembersMenu clanMembersMenu;
    @NotNull
    private final ClanMemberControlMenu clanMemberControlMenu;
    @NotNull
    private final ConfirmationMenu confirmationMenu;
    @NotNull
    private final ClanLevelsMenu clanLevelsMenu;
    @NotNull
    private final ClanLeaderPanelMenu clanLeaderPanelMenu;
    @NotNull
    private final MainMenuWithoutClan mainMenuWithoutClan;
    @NotNull
    private final MainMenuWithClan mainMenuWithClan;
    @NotNull
    private final BuyBoostMenu buyBoostMenu;
    @NotNull
    private final HelpUpgradeMenu helpUpgradeMenu;
    @NotNull
    private final HelpLevelsMenu helpLevelsMenu;
    @NotNull
    private final ClanWarTargetSelectMenu clanWarTargetSelectMenu;
    private final ExecutorService iconUpdateExecutorService;
    @NotNull
    private final Set<ElementClansMenu> menus;
    
    @Inject
    public MenuService(@NotNull final DataService dataService, @NotNull final ClanController clanController, @NotNull final ClanBankMenu clanBankMenu, @NotNull final Server server, @NotNull final ClanFactionsLeadersMenu clanFactionsLeadersMenu, @NotNull final FactionSelectMenu factionSelectMenu, @NotNull final ConfigurationProvider<MessagesConfiguration> messages, @NotNull final ConfigurationProvider<Configuration> config, @NotNull final ViewService viewService, @NotNull final Logger logger, @NotNull final ClanExchangeMenu clanExchangeMenu, @NotNull final ClanMembersMenu clanMembersMenu, @NotNull final ClanMemberControlMenu clanMemberControlMenu, @NotNull final ConfirmationMenu confirmationMenu, @NotNull final ClanLevelsMenu clanLevelsMenu, @NotNull final ClanLeaderPanelMenu clanLeaderPanelMenu, @NotNull final MainMenuWithoutClan mainMenuWithoutClan, @NotNull final MainMenuWithClan mainMenuWithClan, @NotNull final BuyBoostMenu buyBoostMenu, @NotNull final HelpUpgradeMenu helpUpgradeMenu, @NotNull final HelpLevelsMenu helpLevelsMenu, @NotNull final ClanWarTargetSelectMenu clanWarTargetSelectMenu) {
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)clanBankMenu, "clanBankMenu");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)clanFactionsLeadersMenu, "clanFactionsLeadersMenu");
        Intrinsics.checkNotNullParameter((Object)factionSelectMenu, "factionSelectMenu");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)config, "config");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)clanExchangeMenu, "clanExchangeMenu");
        Intrinsics.checkNotNullParameter((Object)clanMembersMenu, "clanMembersMenu");
        Intrinsics.checkNotNullParameter((Object)clanMemberControlMenu, "clanMemberControlMenu");
        Intrinsics.checkNotNullParameter((Object)confirmationMenu, "confirmationMenu");
        Intrinsics.checkNotNullParameter((Object)clanLevelsMenu, "clanLevelsMenu");
        Intrinsics.checkNotNullParameter((Object)clanLeaderPanelMenu, "clanLeaderPanelMenu");
        Intrinsics.checkNotNullParameter((Object)mainMenuWithoutClan, "mainMenuWithoutClan");
        Intrinsics.checkNotNullParameter((Object)mainMenuWithClan, "mainMenuWithClan");
        Intrinsics.checkNotNullParameter((Object)buyBoostMenu, "buyBoostMenu");
        Intrinsics.checkNotNullParameter((Object)helpUpgradeMenu, "helpUpgradeMenu");
        Intrinsics.checkNotNullParameter((Object)helpLevelsMenu, "helpLevelsMenu");
        Intrinsics.checkNotNullParameter((Object)clanWarTargetSelectMenu, "clanWarTargetSelectMenu");
        this.dataService = dataService;
        this.clanController = clanController;
        this.clanBankMenu = clanBankMenu;
        this.server = server;
        this.clanFactionsLeadersMenu = clanFactionsLeadersMenu;
        this.factionSelectMenu = factionSelectMenu;
        this.messages = messages;
        this.config = config;
        this.viewService = viewService;
        this.logger = logger;
        this.clanExchangeMenu = clanExchangeMenu;
        this.clanMembersMenu = clanMembersMenu;
        this.clanMemberControlMenu = clanMemberControlMenu;
        this.confirmationMenu = confirmationMenu;
        this.clanLevelsMenu = clanLevelsMenu;
        this.clanLeaderPanelMenu = clanLeaderPanelMenu;
        this.mainMenuWithoutClan = mainMenuWithoutClan;
        this.mainMenuWithClan = mainMenuWithClan;
        this.buyBoostMenu = buyBoostMenu;
        this.helpUpgradeMenu = helpUpgradeMenu;
        this.helpLevelsMenu = helpLevelsMenu;
        this.clanWarTargetSelectMenu = clanWarTargetSelectMenu;
        this.iconUpdateExecutorService = Executors.newWorkStealingPool();
        this.menus = SetsKt.setOf((Object[])new ElementClansMenu[] { this.clanBankMenu, this.clanFactionsLeadersMenu, this.factionSelectMenu, this.clanExchangeMenu, this.clanMembersMenu, this.clanMemberControlMenu, this.confirmationMenu, this.clanLevelsMenu, this.clanLeaderPanelMenu, this.mainMenuWithoutClan, this.mainMenuWithClan, this.buyBoostMenu, this.helpUpgradeMenu, this.helpLevelsMenu, this.clanWarTargetSelectMenu });
    }
    
    public final ExecutorService getIconUpdateExecutorService() {
        return this.iconUpdateExecutorService;
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        this.reload();
    }
    
    public final void reload() {
        final Iterable $this$forEach$iv = this.menus;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final ElementClansMenu it = (ElementClansMenu)element$iv;
            final int n = 0;
            it.reload();
        }
    }
    
    public final void openMainMenu(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        final MemberRole memberRole;
        final MemberRole role = memberRole = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends MemberRole>)MenuService::openMainMenu$lambda$1);
        Menu.open((PluginPage)switch ((memberRole == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[memberRole.ordinal()]) {
            case -1 -> this.mainMenuWithoutClan.getRoot();
            case 1 -> this.mainMenuWithClan.getDeputy();
            case 2 -> this.mainMenuWithClan.getLeader();
            default -> this.mainMenuWithClan.getDefault();
        }, player);
    }
    
    public final void openHelpUpgradeMenu(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Menu.open((PluginPage)this.helpUpgradeMenu.getRoot(), player);
    }
    
    public final void openHelpLevelsMenu(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Menu.open((PluginPage)this.helpLevelsMenu.getRoot(), player);
    }
    
    @NotNull
    public final Promise<Boolean> openConfirmationMenu(@NotNull final Player player, @NotNull final Component title) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)title, "title");
        final Promise empty = Promise.empty();
        Intrinsics.checkNotNullExpressionValue((Object)empty, "empty(...)");
        final Promise promise = empty;
        Menu.open((PluginPage)this.confirmationMenu.getRoot(), player, (InventorySession)new ConfirmationMenu.Session(title, (Promise<Boolean>)promise));
        return (Promise<Boolean>)promise;
    }
    
    public final void openClanLeaderPanel(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        final ClanLeaderPanelMenu.Session session = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ClanLeaderPanelMenu.Session>)MenuService::openClanLeaderPanel$lambda$2);
        Menu.open((PluginPage)this.clanLeaderPanelMenu.getRoot(), player, (InventorySession)session);
    }
    
    public final void openClanLevelsMenu(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ?>)MenuService::openClanLevelsMenu$lambda$3);
        Menu.open((PluginPage)this.clanLevelsMenu.getRoot(), player);
    }
    
    public final void openBuyBoostsMenu(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ?>)MenuService::openBuyBoostsMenu$lambda$4);
        Menu.open((PluginPage)this.buyBoostMenu.getRoot(), player);
    }
    
    public final void openClanBank(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        final ClanBankMenu.Session session = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ClanBankMenu.Session>)MenuService::openClanBank$lambda$5);
        Menu.open((PluginPage)this.clanBankMenu.getRoot(), player, (InventorySession)session);
    }
    
    public final void openClanExchangeMenu(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        final Ref.ObjectRef page = new Ref.ObjectRef();
        final ClanExchangeMenu.Session session = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ClanExchangeMenu.Session>)MenuService::openClanExchangeMenu$lambda$6);
        Menu.open((PluginPage)page.element, player, (InventorySession)session);
    }
    
    public final void openClanMembersMenu(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ?>)MenuService::openClanMembersMenu$lambda$7);
        Menu.open((PluginPage)this.clanMembersMenu.getRoot(), player);
    }
    
    public final void openClanCreationMenu(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        final Promise empty = Promise.empty();
        Intrinsics.checkNotNullExpressionValue((Object)empty, "empty(...)");
        final Promise promise = empty;
        final FactionSelectMenu.Session session = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends FactionSelectMenu.Session>)MenuService::openClanCreationMenu$lambda$11);
        Menu.open((PluginPage)this.factionSelectMenu.getRoot(), player, (InventorySession)session);
        promise.thenAcceptAsync(MenuService::openClanCreationMenu$lambda$16);
    }
    
    public final void openFactionsLeadersMenu(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        final ClanFactionsLeadersMenu.Session session = new ClanFactionsLeadersMenu.Session(this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends Map<Faction, ClanFactionsLeadersMenu.FactionData>>)MenuService::openFactionsLeadersMenu$lambda$21));
        Menu.open((PluginPage)this.clanFactionsLeadersMenu.getRoot(), player, (InventorySession)session);
    }
    
    public final void openClanWarMenu(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ?>)MenuService::openClanWarMenu$lambda$22);
        Menu.open((PluginPage)this.clanWarTargetSelectMenu.getRoot(), player);
    }
    
    public final void openMemberManagement(@NotNull final Player player, @NotNull final UUID targetPlayerUuid) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)targetPlayerUuid, "targetPlayerUuid");
        ExtensionsKt.asyncOnly();
        final ClanMemberControlMenu.Session session = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ClanMemberControlMenu.Session>)MenuService::openMemberManagement$lambda$23);
        Menu.open((PluginPage)this.clanMemberControlMenu.getRoot(), player, (InventorySession)session);
    }
    
    private static final MemberRole openMainMenu$lambda$1(final Player $player, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        return $this$read.player(uniqueId).getRole();
    }
    
    private static final ClanLeaderPanelMenu.Session openClanLeaderPanel$lambda$2(final Player $player, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        return new ClanLeaderPanelMenu.Session($this$read.createSnapshot(clan, new ClanDataSnapshot.Parameters[0]));
    }
    
    private static final ClanData openClanLevelsMenu$lambda$3(final Player $player, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan = $this$read.player(uniqueId).getClan();
        if (clan == null) {
            throw new CallerNotInClanException();
        }
        return clan;
    }
    
    private static final ClanData openBuyBoostsMenu$lambda$4(final Player $player, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan = $this$read.player(uniqueId).getClan();
        if (clan == null) {
            throw new CallerNotInClanException();
        }
        return clan;
    }
    
    private static final ClanBankMenu.Session openClanBank$lambda$5(final Player $player, final MenuService this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        if (!this$0.clanController.isClanFeatureAccessible(clan.getExperience(), ClanFeature.BANK)) {
            throw new NoClanFeatureException(ClanFeature.BANK);
        }
        final DataService dataService = this$0.dataService;
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        final Collection<BankTransaction> bankTransactions = dataService.getBankTransactions(id);
        final long balance = clan.getBalance();
        final Long clanBankLimit = this$0.clanController.getClanBankLimit(clan.getExperience());
        return new ClanBankMenu.Session(bankTransactions, balance, (clanBankLimit != null) ? clanBankLimit : 0L);
    }
    
    private static final ClanExchangeMenu.Session openClanExchangeMenu$lambda$6(final Player $player, final MenuService this$0, final Ref.ObjectRef $page, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        if (!this$0.clanController.isClanFeatureAccessible(clan.getExperience(), ClanFeature.EXCHANGE)) {
            throw new NoClanFeatureException(ClanFeature.EXCHANGE);
        }
        $page.element = (this$0.clanController.isClanFeatureAccessible(clan.getExperience(), ClanFeature.EXCHANGE_2) ? this$0.clanExchangeMenu.getLevel2() : ((PluginPage)this$0.clanExchangeMenu.getLevel1()));
        final Faction faction = clan.getFaction();
        Intrinsics.checkNotNull((Object)faction);
        return new ClanExchangeMenu.Session(faction);
    }
    
    private static final ClanData openClanMembersMenu$lambda$7(final Player $player, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan = $this$read.player(uniqueId).getClan();
        if (clan == null) {
            throw new CallerNotInClanException();
        }
        return clan;
    }
    
    private static final FactionSelectMenu.Session openClanCreationMenu$lambda$11(final Player $player, final Promise $promise, final MenuService this$0, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_3         /* $this$read */
        //     8: aload_0         /* $player */
        //     9: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    14: dup            
        //    15: ldc_w           "getUniqueId(...)"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.player:(Ljava/util/UUID;)Lru/elementcraft/clans/model/entity/PlayerData;
        //    24: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getClan:()Lru/elementcraft/clans/model/entity/ClanData;
        //    27: ifnull          38
        //    30: new             Lru/elementcraft/clans/model/exception/CallerInClanException;
        //    33: dup            
        //    34: invokespecial   ru/elementcraft/clans/model/exception/CallerInClanException.<init>:()V
        //    37: athrow         
        //    38: invokestatic    ru/elementcraft/clans/model/Faction.getEntries:()Lkotlin/enums/EnumEntries;
        //    41: checkcast       Ljava/lang/Iterable;
        //    44: astore          $this$associateWith$iv
        //    46: iconst_0       
        //    47: istore          $i$f$associateWith
        //    49: new             Ljava/util/LinkedHashMap;
        //    52: dup            
        //    53: aload           $this$associateWith$iv
        //    55: bipush          10
        //    57: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    60: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //    63: bipush          16
        //    65: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    68: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    71: astore          result$iv
        //    73: aload           $this$associateWith$iv
        //    75: astore          $this$associateWithTo$iv$iv
        //    77: iconst_0       
        //    78: istore          $i$f$associateWithTo
        //    80: aload           $this$associateWithTo$iv$iv
        //    82: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    87: astore          10
        //    89: aload           10
        //    91: invokeinterface java/util/Iterator.hasNext:()Z
        //    96: ifeq            286
        //    99: aload           10
        //   101: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   106: astore          element$iv$iv
        //   108: aload           result$iv
        //   110: checkcast       Ljava/util/Map;
        //   113: aload           element$iv$iv
        //   115: aload           element$iv$iv
        //   117: checkcast       Lru/elementcraft/clans/model/Faction;
        //   120: astore          12
        //   122: astore          23
        //   124: astore          22
        //   126: iconst_0       
        //   127: istore          $i$a$-associateWith-MenuService$openClanCreationMenu$session$1$factionLeaders$1
        //   129: aload_3         /* $this$read */
        //   130: aload           faction
        //   132: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.getFactionLeaderClan:(Lru/elementcraft/clans/model/Faction;)Lru/elementcraft/clans/model/entity/ClanData;
        //   135: astore          14
        //   137: aload           14
        //   139: ifnull          267
        //   142: aload           14
        //   144: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getPlayers:()Ljava/util/Set;
        //   147: astore          15
        //   149: aload           15
        //   151: ifnull          267
        //   154: aload           15
        //   156: checkcast       Ljava/lang/Iterable;
        //   159: astore          16
        //   161: aload           16
        //   163: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   168: astore          17
        //   170: aload           17
        //   172: invokeinterface java/util/Iterator.hasNext:()Z
        //   177: ifeq            223
        //   180: aload           17
        //   182: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   187: astore          18
        //   189: aload           18
        //   191: checkcast       Lru/elementcraft/clans/model/entity/PlayerData;
        //   194: astore          it
        //   196: iconst_0       
        //   197: istore          $i$a$-find-MenuService$openClanCreationMenu$session$1$factionLeaders$1$1
        //   199: aload           it
        //   201: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getRole:()Lru/elementcraft/clans/model/MemberRole;
        //   204: getstatic       ru/elementcraft/clans/model/MemberRole.LEADER:Lru/elementcraft/clans/model/MemberRole;
        //   207: if_acmpne       214
        //   210: iconst_1       
        //   211: goto            215
        //   214: iconst_0       
        //   215: ifeq            170
        //   218: aload           18
        //   220: goto            224
        //   223: aconst_null    
        //   224: checkcast       Lru/elementcraft/clans/model/entity/PlayerData;
        //   227: astore          21
        //   229: aload           21
        //   231: ifnull          267
        //   234: aload           21
        //   236: astore          it
        //   238: iconst_0       
        //   239: istore          $i$a$-let-MenuService$openClanCreationMenu$session$1$factionLeaders$1$2
        //   241: aload_2         /* this$0 */
        //   242: getfield        ru/elementcraft/clans/view/MenuService.server:Lorg/bukkit/Server;
        //   245: aload           it
        //   247: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getUuid:()Ljava/util/UUID;
        //   250: dup            
        //   251: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   254: invokeinterface org/bukkit/Server.getOfflinePlayer:(Ljava/util/UUID;)Lorg/bukkit/OfflinePlayer;
        //   259: invokeinterface org/bukkit/OfflinePlayer.getName:()Ljava/lang/String;
        //   264: goto            268
        //   267: aconst_null    
        //   268: nop            
        //   269: astore          24
        //   271: aload           22
        //   273: aload           23
        //   275: aload           24
        //   277: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   282: pop            
        //   283: goto            89
        //   286: aload           result$iv
        //   288: checkcast       Ljava/util/Map;
        //   291: nop            
        //   292: astore          factionLeaders
        //   294: new             Lru/elementcraft/clans/model/menu/impl/FactionSelectMenu$Session;
        //   297: dup            
        //   298: aload_1         /* $promise */
        //   299: aload           factionLeaders
        //   301: invokespecial   ru/elementcraft/clans/model/menu/impl/FactionSelectMenu$Session.<init>:(Lme/lucko/helper/promise/Promise;Ljava/util/Map;)V
        //   304: areturn        
        //    MethodParameters:
        //  Name        Flags      
        //  ----------  ---------
        //  $player     SYNTHETIC
        //  $promise    SYNTHETIC
        //  this$0      SYNTHETIC
        //  $this$read  
        //    StackMapTable: 00 0A 26 FF 00 32 00 0B 07 01 48 07 01 78 07 00 02 07 00 75 00 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 00 00 FF 00 50 00 18 07 01 48 07 01 78 07 00 02 07 00 75 00 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 07 00 04 07 02 94 01 07 02 39 07 02 B9 07 01 0E 07 01 14 00 00 00 00 07 01 FF 07 00 04 00 00 FF 00 2B 00 18 07 01 48 07 01 78 07 00 02 07 00 75 00 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 07 00 04 07 02 94 01 07 02 39 07 02 B9 07 01 0E 07 01 14 07 00 04 07 02 2B 01 00 07 01 FF 07 00 04 00 00 40 01 FF 00 07 00 18 07 01 48 07 01 78 07 00 02 07 00 75 00 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 07 00 04 07 02 94 01 07 02 39 07 02 B9 07 01 0E 07 01 14 00 00 00 00 07 01 FF 07 00 04 00 00 40 07 00 04 FF 00 2A 00 18 07 01 48 07 01 78 07 00 02 07 00 75 00 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 07 00 04 07 02 94 01 07 02 39 00 00 00 00 00 00 00 07 01 FF 07 00 04 00 00 40 07 02 CD FF 00 11 00 0B 07 01 48 07 01 78 07 00 02 07 00 75 00 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Unit openClanCreationMenu$lambda$15$lambda$13$lambda$12(final Throwable $exception, final MenuService this$0, final Player $player, final String $rawClanName, final Faction $faction) {
        if ($exception == null) {
            final ClanController clanController = this$0.clanController;
            Intrinsics.checkNotNull((Object)$rawClanName);
            Intrinsics.checkNotNull((Object)$faction);
            final ClanCreateResult result = clanController.createClan($player, $rawClanName, $faction);
            AdventureExtensionsKt.sendMessage((CommandSender)$player, ((MessagesConfiguration)this$0.messages.get()).getClanCreated(), new TagResolver[] { (TagResolver)Placeholder.component("name", (ComponentLike)result.getDisplayName()) });
            this$0.openMainMenu($player);
            return Unit.INSTANCE;
        }
        if ($exception instanceof CancellationException) {
            this$0.openMainMenu($player);
            return Unit.INSTANCE;
        }
        this$0.logger.error("", $exception);
        return Unit.INSTANCE;
    }
    
    private static final Boolean openClanCreationMenu$lambda$15$lambda$13(final MenuService this$0, final Player $player, final Faction $faction, final String rawClanName, final Throwable exception) {
        return this$0.viewService.handleException((CommandSender)$player, (Function0<Unit>)MenuService::openClanCreationMenu$lambda$15$lambda$13$lambda$12);
    }
    
    private static final Boolean openClanCreationMenu$lambda$15$lambda$14(final Function2 $tmp0, final Object p0, final Throwable p1) {
        return (Boolean)$tmp0.invoke(p0, (Object)p1);
    }
    
    private static final Unit openClanCreationMenu$lambda$15(final MenuService this$0, final Player $player, final Faction faction) {
        this$0.clanController.inputUniqueClanName($player, null).handleAsync((BiFunction<? super String, Throwable, ?>)MenuService::openClanCreationMenu$lambda$15$lambda$14);
        return Unit.INSTANCE;
    }
    
    private static final void openClanCreationMenu$lambda$16(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Map openFactionsLeadersMenu$lambda$21(final MenuService this$0, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: invokestatic    ru/elementcraft/clans/model/Faction.getEntries:()Lkotlin/enums/EnumEntries;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_2        /* $this$associateWith$iv */
        //    14: iconst_0       
        //    15: istore_3        /* $i$f$associateWith */
        //    16: new             Ljava/util/LinkedHashMap;
        //    19: dup            
        //    20: aload_2         /* $this$associateWith$iv */
        //    21: bipush          10
        //    23: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    26: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //    29: bipush          16
        //    31: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    34: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    37: astore          result$iv
        //    39: aload_2         /* $this$associateWith$iv */
        //    40: astore          $this$associateWithTo$iv$iv
        //    42: iconst_0       
        //    43: istore          $i$f$associateWithTo
        //    45: aload           $this$associateWithTo$iv$iv
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          7
        //    54: aload           7
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            342
        //    64: aload           7
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv
        //    73: aload           result$iv
        //    75: checkcast       Ljava/util/Map;
        //    78: aload           element$iv$iv
        //    80: aload           element$iv$iv
        //    82: checkcast       Lru/elementcraft/clans/model/Faction;
        //    85: astore          9
        //    87: astore          24
        //    89: astore          23
        //    91: iconst_0       
        //    92: istore          $i$a$-associateWith-MenuService$openFactionsLeadersMenu$session$1$1
        //    94: aload_1         /* $this$read */
        //    95: aload           faction
        //    97: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.getFactionLeaderClan:(Lru/elementcraft/clans/model/Faction;)Lru/elementcraft/clans/model/entity/ClanData;
        //   100: dup            
        //   101: ifnull          322
        //   104: astore          clan
        //   106: iconst_0       
        //   107: istore          $i$a$-let-MenuService$openFactionsLeadersMenu$session$1$1$1
        //   109: aload           clan
        //   111: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getDisplayName:()Lnet/kyori/adventure/text/Component;
        //   114: aload           clan
        //   116: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getExperience:()D
        //   119: d2i            
        //   120: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   123: aload           clan
        //   125: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getPlayers:()Ljava/util/Set;
        //   128: checkcast       Ljava/lang/Iterable;
        //   131: astore          13
        //   133: astore          14
        //   135: astore          15
        //   137: aload           13
        //   139: astore          16
        //   141: aload           16
        //   143: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   148: astore          17
        //   150: aload           17
        //   152: invokeinterface java/util/Iterator.hasNext:()Z
        //   157: ifeq            203
        //   160: aload           17
        //   162: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   167: astore          18
        //   169: aload           18
        //   171: checkcast       Lru/elementcraft/clans/model/entity/PlayerData;
        //   174: astore          it
        //   176: iconst_0       
        //   177: istore          $i$a$-find-MenuService$openFactionsLeadersMenu$session$1$1$1$1
        //   179: aload           it
        //   181: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getRole:()Lru/elementcraft/clans/model/MemberRole;
        //   184: getstatic       ru/elementcraft/clans/model/MemberRole.LEADER:Lru/elementcraft/clans/model/MemberRole;
        //   187: if_acmpne       194
        //   190: iconst_1       
        //   191: goto            195
        //   194: iconst_0       
        //   195: ifeq            150
        //   198: aload           18
        //   200: goto            204
        //   203: aconst_null    
        //   204: astore          21
        //   206: aload           15
        //   208: aload           14
        //   210: aload           21
        //   212: checkcast       Lru/elementcraft/clans/model/entity/PlayerData;
        //   215: astore          22
        //   217: aload           22
        //   219: ifnull          277
        //   222: aload           22
        //   224: astore          17
        //   226: astore          14
        //   228: astore          15
        //   230: iconst_0       
        //   231: istore          $i$a$-let-MenuService$openFactionsLeadersMenu$session$1$1$1$2
        //   233: aload_0         /* this$0 */
        //   234: getfield        ru/elementcraft/clans/view/MenuService.server:Lorg/bukkit/Server;
        //   237: aload           it
        //   239: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getUuid:()Ljava/util/UUID;
        //   242: dup            
        //   243: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   246: invokeinterface org/bukkit/Server.getOfflinePlayer:(Ljava/util/UUID;)Lorg/bukkit/OfflinePlayer;
        //   251: astore          21
        //   253: aload           15
        //   255: aload           14
        //   257: aload           21
        //   259: nop            
        //   260: astore          13
        //   262: aload           13
        //   264: ifnull          277
        //   267: aload           13
        //   269: invokeinterface org/bukkit/OfflinePlayer.getName:()Ljava/lang/String;
        //   274: goto            278
        //   277: aconst_null    
        //   278: aload_0         /* this$0 */
        //   279: getfield        ru/elementcraft/clans/view/MenuService.clanController:Lru/elementcraft/clans/controller/ClanController;
        //   282: aload           clan
        //   284: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getExperience:()D
        //   287: invokeinterface ru/elementcraft/clans/controller/ClanController.getClanLevel:(D)I
        //   292: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   295: astore          26
        //   297: astore          27
        //   299: astore          28
        //   301: astore          29
        //   303: new             Lru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$FactionData;
        //   306: dup            
        //   307: aload           29
        //   309: aload           28
        //   311: aload           27
        //   313: aload           26
        //   315: invokespecial   ru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$FactionData.<init>:(Lnet/kyori/adventure/text/Component;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V
        //   318: nop            
        //   319: goto            324
        //   322: pop            
        //   323: aconst_null    
        //   324: nop            
        //   325: astore          25
        //   327: aload           23
        //   329: aload           24
        //   331: aload           25
        //   333: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   338: pop            
        //   339: goto            54
        //   342: aload           result$iv
        //   344: checkcast       Ljava/util/Map;
        //   347: nop            
        //   348: areturn        
        //    MethodParameters:
        //  Name        Flags      
        //  ----------  ---------
        //  this$0      SYNTHETIC
        //  $this$read  
        //    StackMapTable: 00 0B FF 00 36 00 08 07 00 02 07 00 75 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 00 00 FF 00 5F 00 19 07 00 02 07 00 75 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 07 00 04 07 02 94 01 07 02 39 01 07 01 0E 07 02 61 07 03 6D 07 01 0E 07 01 14 00 00 00 00 00 07 01 FF 07 00 04 00 00 FF 00 2B 00 19 07 00 02 07 00 75 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 07 00 04 07 02 94 01 07 02 39 01 07 01 0E 07 02 61 07 03 6D 07 01 0E 07 01 14 07 00 04 07 02 2B 01 00 00 07 01 FF 07 00 04 00 00 40 01 FF 00 07 00 19 07 00 02 07 00 75 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 07 00 04 07 02 94 01 07 02 39 01 07 01 0E 07 02 61 07 03 6D 07 01 0E 07 01 14 00 00 00 00 00 07 01 FF 07 00 04 00 00 40 07 00 04 FF 00 48 00 19 07 00 02 07 00 75 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 07 00 04 07 02 94 01 07 02 39 01 07 00 04 07 02 61 07 03 6D 07 01 0E 07 00 04 00 00 00 07 00 04 07 02 2B 07 01 FF 07 00 04 00 02 07 03 6D 07 02 61 FF 00 00 00 19 07 00 02 07 00 75 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 07 00 04 07 02 94 01 07 02 39 01 07 00 04 07 02 61 07 03 6D 07 01 0E 07 00 04 00 00 00 07 00 04 07 02 2B 07 01 FF 07 00 04 00 03 07 03 6D 07 02 61 07 02 CD FF 00 2B 00 19 07 00 02 07 00 75 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 07 00 04 07 02 94 01 00 00 00 00 00 00 00 00 00 00 00 00 07 01 FF 07 00 04 00 01 07 02 39 41 07 00 8C FF 00 11 00 08 07 00 02 07 00 75 07 01 0E 01 07 02 9A 07 01 0E 01 07 01 14 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final int openClanWarMenu$lambda$22(final Player $player, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan = $this$read.player(uniqueId).getClan();
        if (clan != null) {
            final Integer id = clan.getId();
            if (id != null) {
                return id;
            }
        }
        throw new CallerNotInClanException();
    }
    
    private static final ClanMemberControlMenu.Session openMemberManagement$lambda$23(final Player $player, final UUID $targetPlayerUuid, final MenuService this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData callerData = $this$read.player(uniqueId);
        final MemberRole role = callerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.MEMBER_MANAGEMENT)) {
            throw new NoPermissionException(MemberPermission.MEMBER_MANAGEMENT);
        }
        final PlayerData targetData = $this$read.player($targetPlayerUuid);
        if (!Intrinsics.areEqual((Object)callerData.getClan(), (Object)targetData.getClan())) {
            throw new TargetNotInCallerClanException(new LocalOfflinePlayer(this$0.server, $targetPlayerUuid));
        }
        return new ClanMemberControlMenu.Session($this$read.createSnapshot(targetData, PlayerDataSnapshot.Parameters.FETCH_CLAN_ID, PlayerDataSnapshot.Parameters.FETCH_TOTAL_RATING, PlayerDataSnapshot.Parameters.FETCH_HEAD_TEXTURE, PlayerDataSnapshot.Parameters.FETCH_LUCK_PERMS_PREFIX));
    }
}
