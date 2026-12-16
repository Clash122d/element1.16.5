// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.commands;

import ru.elementcraft.clans.model.MemberPermission;
import ru.elementcraft.clans.model.MemberRole;
import java.util.Iterator;
import ru.elementcraft.clans.model.result.RecallResult;
import ru.elementcraft.clans.model.result.ToggleClanEffectsResult;
import org.bukkit.OfflinePlayer;
import ru.elementcraft.clans.model.entity.ClanData;
import ru.elementcraft.clans.model.ClanDataSnapshot;
import ru.elementcraft.clans.model.result.ClanLeaveResult;
import ru.elementcraft.clans.model.result.KickResult;
import ru.elementcraft.clans.model.result.ToggleFriendlyFireResult;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.clans.model.result.ClanBankWithdrawResult;
import ru.elementcraft.clans.model.result.ClanBankDepositResult;
import net.kyori.adventure.text.minimessage.tag.resolver.Formatter;
import ru.elementcraft.clans.model.result.InvitationRejectResult;
import ru.elementcraft.clans.model.result.InvitationAcceptResult;
import kotlin.jvm.functions.Function2;
import ru.elementcraft.clans.model.entity.PlayerData;
import ru.elementcraft.clans.model.result.InvitationSendResult;
import kotlin.text.StringsKt;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.universal.DateTimeFormatters;
import ru.elementcraft.clans.model.PlayerKill;
import java.util.UUID;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.JoinConfiguration;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import java.util.function.Predicate;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.clans.model.Faction;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.litecommands.argument.option.Opt;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.paper.LocalOfflinePlayer;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.argument.joiner.Joiner;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.paper.ExtensionsKt;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.clans.configuration.gui.WarTargetSelectMenuConfiguration;
import ru.elementcraft.clans.controller.ClanWarController;
import ru.elementcraft.clans.configuration.gui.BoostShopGuiConfiguration;
import ru.elementcraft.clans.configuration.gui.MainGuiWithClanConfiguration;
import org.bukkit.Server;
import ru.elementcraft.clans.controller.DataService;
import ru.elementcraft.clans.view.MenuService;
import ru.elementcraft.clans.view.ViewService;
import ru.elementcraft.clans.controller.ClanController;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "clan", aliases = { "c" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000®\u0001
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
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
                                                   \u0002\b	
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0010	
                                                   \u0002\b\b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0010
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0006
                                                   \u0002\b	
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u008d\u0001\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u0010'\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u0010(\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u001a\u0010)\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010*\u001a\u00020&H\u0007J\u001a\u0010+\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010,\u001a\u00020-H\u0007J\u001a\u0010.\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010,\u001a\u00020-H\u0007J\u001a\u0010/\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u00100\u001a\u000201H\u0007J\u001a\u00102\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u00100\u001a\u000201H\u0007J\u0010\u00103\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u00104\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u00105\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u001a\u00106\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u00107\u001a\u00020-H\u0007J\u0010\u00108\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u001a\u00109\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010*\u001a\u00020:H\u0007J\u0010\u0010;\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J \u0010<\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u000e\b\u0001\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>H\u0007J \u0010@\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u000e\b\u0001\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>H\u0007J\u0010\u0010A\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u001a\u0010B\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010*\u001a\u00020:H\u0007J\u001a\u0010C\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010D\u001a\u00020-H\u0007J \u0010%\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u000e\b\u0001\u0010*\u001a\b\u0012\u0004\u0012\u00020:0>H\u0007J\u0010\u0010E\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u001a\u0010F\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010G\u001a\u00020-H\u0007J\u001a\u0010H\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010*\u001a\u00020:H\u0007J\u001a\u0010I\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010*\u001a\u00020:H\u0007J\u0010\u0010J\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u0010K\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u0010L\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u001a\u0010M\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0001\u0010*\u001a\u00020:H\u0007J\u001a\u0010N\u001a\u00020$2\u0006\u0010O\u001a\u00020P2\b\b\u0001\u0010,\u001a\u00020-H\u0007J$\u0010Q\u001a\u00020$2\u0006\u0010O\u001a\u00020P2\b\b\u0001\u0010,\u001a\u00020-2\b\b\u0001\u0010R\u001a\u00020SH\u0007J$\u0010T\u001a\u00020$2\u0006\u0010O\u001a\u00020P2\b\b\u0001\u0010,\u001a\u00020-2\b\b\u0001\u0010U\u001a\u00020VH\u0007J\u0010\u0010W\u001a\u00020$2\u0006\u0010O\u001a\u00020PH\u0007J \u0010X\u001a\u00020$2\u0006\u0010O\u001a\u00020P2\u000e\b\u0001\u00100\u001a\b\u0012\u0004\u0012\u00020?0>H\u0007J\u0010\u0010Y\u001a\u00020$2\u0006\u0010O\u001a\u00020PH\u0007J\u0010\u0010Z\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u0010[\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u0010\\u001a\u00020$2\u0006\u0010O\u001a\u00020PH\u0007J\u001a\u0010]\u001a\u00020$2\u0006\u0010O\u001a\u00020P2\b\b\u0001\u0010%\u001a\u00020:H\u0007J\u0010\u0010^\u001a\u00020$2\u0006\u0010O\u001a\u00020PH\u0007J\u0010\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020bH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u001d\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010"¨\u0006c""" }, d2 = { "Lru/elementcraft/clans/commands/ClanCommand;", "", "messagesConfiguration", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "menusConfiguration", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "menuService", "Lru/elementcraft/clans/view/MenuService;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "server", "Lorg/bukkit/Server;", "mainGuiWithClanConfig", "Lru/elementcraft/clans/configuration/gui/MainGuiWithClanConfiguration;", "boostShopConfig", "Lru/elementcraft/clans/configuration/gui/BoostShopGuiConfiguration;", "clanWarController", "Lru/elementcraft/clans/controller/ClanWarController;", "warTargetSelectMenuConfiguration", "Lru/elementcraft/clans/configuration/gui/WarTargetSelectMenuConfiguration;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/controller/ClanController;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/clans/view/MenuService;Lru/elementcraft/clans/controller/DataService;Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/controller/ClanWarController;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "messages", "getMessages", "()Lru/elementcraft/clans/configuration/MessagesConfiguration;", "config", "getConfig", "()Lru/elementcraft/clans/configuration/Configuration;", "onCommand", "", "player", "Lorg/bukkit/entity/Player;", "create", "help", "invite", "target", "accept", "clan", "", "reject", "deposit", "amount", "", "withdraw", "sethome", "home", "ff", "broadcast", "message", "chest", "kick", "Lru/elementcraft/commons/paper/LocalOfflinePlayer;", "leave", "top exp", "page", "Lru/elementcraft/commons/__libraries__/panda_std/Option;", "", "top rating", "exchange", "manage", "info", "clanName", "bank", "chat", "content", "mute", "unmute", "buff", "recall", "recall accept", "transfer", "admin disband", "sender", "Lorg/bukkit/command/CommandSender;", "admin set faction", "faction", "Lru/elementcraft/clans/model/Faction;", "admin set exp", "exp", "", "admin reload", "admin create clan", "admin wipe redis", "admin cc on", "admin cc off", "admin update ratingtop", "admin debug kills", "admin debug roles", "format", "Lnet/kyori/adventure/text/Component;", "kill", "Lru/elementcraft/clans/model/PlayerKill;", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanCommand.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanCommand.kt
                        ru/elementcraft/clans/commands/ClanCommand
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,744:1
                        1053#2:745
                        1557#2:746
                        1628#2,3:747
                        1557#2:751
                        1628#2,3:752
                        1567#2:755
                        1598#2,4:756
                        1567#2:760
                        1598#2,4:761
                        1863#2,2:765
                        1#3:750
                        *S KotlinDebug
                        *F
                        + 1 ClanCommand.kt
                        ru/elementcraft/clans/commands/ClanCommand
                        *L
                        687#1:745
                        688#1:746
                        688#1:747,3
                        700#1:751
                        700#1:752,3
                        300#1:755
                        300#1:756,4
                        362#1:760
                        362#1:761,4
                        586#1:765,2
                        *E
                        """ })
public final class ClanCommand
{
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messagesConfiguration;
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menusConfiguration;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final ViewService viewService;
    @NotNull
    private final MenuService menuService;
    @NotNull
    private final DataService dataService;
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<MainGuiWithClanConfiguration> mainGuiWithClanConfig;
    @NotNull
    private final ConfigurationProvider<BoostShopGuiConfiguration> boostShopConfig;
    @NotNull
    private final ClanWarController clanWarController;
    @NotNull
    private final ConfigurationProvider<WarTargetSelectMenuConfiguration> warTargetSelectMenuConfiguration;
    
    @Inject
    public ClanCommand(@NotNull final ConfigurationProvider<MessagesConfiguration> messagesConfiguration, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ClanController clanController, @NotNull final ViewService viewService, @NotNull final MenuService menuService, @NotNull final DataService dataService, @NotNull final Server server, @NotNull final ConfigurationProvider<MainGuiWithClanConfiguration> mainGuiWithClanConfig, @NotNull final ConfigurationProvider<BoostShopGuiConfiguration> boostShopConfig, @NotNull final ClanWarController clanWarController, @NotNull final ConfigurationProvider<WarTargetSelectMenuConfiguration> warTargetSelectMenuConfiguration) {
        Intrinsics.checkNotNullParameter((Object)messagesConfiguration, "messagesConfiguration");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)mainGuiWithClanConfig, "mainGuiWithClanConfig");
        Intrinsics.checkNotNullParameter((Object)boostShopConfig, "boostShopConfig");
        Intrinsics.checkNotNullParameter((Object)clanWarController, "clanWarController");
        Intrinsics.checkNotNullParameter((Object)warTargetSelectMenuConfiguration, "warTargetSelectMenuConfiguration");
        this.messagesConfiguration = messagesConfiguration;
        this.menusConfiguration = menusConfiguration;
        this.configurationProvider = configurationProvider;
        this.clanController = clanController;
        this.viewService = viewService;
        this.menuService = menuService;
        this.dataService = dataService;
        this.server = server;
        this.mainGuiWithClanConfig = mainGuiWithClanConfig;
        this.boostShopConfig = boostShopConfig;
        this.clanWarController = clanWarController;
        this.warTargetSelectMenuConfiguration = warTargetSelectMenuConfiguration;
    }
    
    private final MessagesConfiguration getMessages() {
        return (MessagesConfiguration)this.messagesConfiguration.get();
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @Async
    @Execute(max = 0)
    public final void onCommand(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::onCommand$lambda$0);
    }
    
    @Async
    @Execute(route = "create")
    public final void create(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::create$lambda$1);
    }
    
    @Execute(route = "help")
    public final void help(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.dispatchCommand((CommandSender)player, "c");
    }
    
    @Async
    @Execute(route = "invite")
    public final void invite(@NotNull final Player player, @Arg @NotNull final Player target) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::invite$lambda$2);
    }
    
    @Async
    @Execute(route = "accept")
    public final void accept(@NotNull final Player player, @Arg @NotNull final String clan) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)clan, "clan");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::accept$lambda$4);
    }
    
    @Async
    @Execute(route = "reject")
    public final void reject(@NotNull final Player player, @Arg @NotNull final String clan) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)clan, "clan");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::reject$lambda$5);
    }
    
    @Async
    @Execute(route = "deposit")
    public final void deposit(@NotNull final Player player, @Arg final long amount) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        if (amount < 1L) {
            AdventureExtensionsKt.sendChatMiniMessage((CommandSender)player, this.getMessages().getNumericArgumentValueNotPositive());
            return;
        }
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::deposit$lambda$6);
    }
    
    @Async
    @Execute(route = "withdraw")
    public final void withdraw(@NotNull final Player player, @Arg final long amount) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        if (amount < 1L) {
            AdventureExtensionsKt.sendChatMiniMessage((CommandSender)player, this.getMessages().getNumericArgumentValueNotPositive());
            return;
        }
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::withdraw$lambda$7);
    }
    
    @Async
    @Execute(route = "sethome")
    public final void sethome(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::sethome$lambda$8);
    }
    
    @Async
    @Execute(route = "home")
    public final void home(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::home$lambda$11);
    }
    
    @Async
    @Execute(route = "ff")
    public final void ff(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::ff$lambda$13);
    }
    
    @Async
    @Execute(route = "broadcast", aliases = { "bc" })
    public final void broadcast(@NotNull final Player player, @Joiner(delimiter = " ") @NotNull final String message) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)message, "message");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::broadcast$lambda$14);
    }
    
    @Async
    @Permission({ "elementclans.chest" })
    @Execute(route = "chest")
    public final void chest(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::chest$lambda$15);
    }
    
    @Async
    @Execute(route = "kick")
    public final void kick(@NotNull final Player player, @Arg @NotNull final LocalOfflinePlayer target) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::kick$lambda$18);
    }
    
    @Async
    @Execute(route = "leave")
    public final void leave(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::leave$lambda$21);
    }
    
    @Async
    @Execute(route = "top exp")
    public final void top exp(@NotNull final Player player, @Opt @NotNull final Option<Integer> page) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::top_exp$lambda$26);
    }
    
    @Async
    @Execute(route = "top rating")
    public final void top rating(@NotNull final Player player, @Opt @NotNull final Option<Integer> page) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::top_rating$lambda$31);
    }
    
    @Async
    @Execute(route = "exchange")
    public final void exchange(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::exchange$lambda$32);
    }
    
    @Async
    @Execute(route = "manage")
    public final void manage(@NotNull final Player player, @Arg @NotNull final LocalOfflinePlayer target) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::manage$lambda$33);
    }
    
    @Async
    @Execute(route = "info")
    public final void info(@NotNull final Player player, @Arg @NotNull final String clanName) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::info$lambda$34);
    }
    
    @Async
    @Execute(route = "player")
    public final void player(@NotNull final Player player, @Opt @NotNull final Option<LocalOfflinePlayer> target) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        final LocalOfflinePlayer targetPlayer = (LocalOfflinePlayer)target.orElseGet((Supplier)ClanCommand::player$lambda$35);
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::player$lambda$38);
    }
    
    @Async
    @Execute(route = "bank")
    public final void bank(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::bank$lambda$39);
    }
    
    @Async
    @Execute(route = "chat")
    public final void chat(@NotNull final Player player, @Joiner @NotNull final String content) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)content, "content");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::chat$lambda$40);
    }
    
    @Async
    @Execute(route = "mute")
    public final void mute(@NotNull final Player player, @Arg @NotNull final LocalOfflinePlayer target) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::mute$lambda$41);
    }
    
    @Async
    @Execute(route = "unmute")
    public final void unmute(@NotNull final Player player, @Arg @NotNull final LocalOfflinePlayer target) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::unmute$lambda$42);
    }
    
    @Async
    @Execute(route = "buff")
    public final void buff(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::buff$lambda$43);
    }
    
    @Async
    @Execute(route = "recall", max = 0)
    public final void recall(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::recall$lambda$45);
    }
    
    @Async
    @Execute(route = "recall accept")
    public final void recall accept(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::recall_accept$lambda$46);
    }
    
    @Async
    @Execute(route = "transfer")
    public final void transfer(@NotNull final Player player, @Arg @NotNull final LocalOfflinePlayer target) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanCommand::transfer$lambda$51);
    }
    
    @Async
    @Execute(route = "admin disband")
    @Permission({ "elementclans.admin.disband" })
    public final void admin disband(@NotNull final CommandSender sender, @Arg @NotNull final String clan) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        Intrinsics.checkNotNullParameter((Object)clan, "clan");
        this.viewService.handleException(sender, (Function0<Unit>)ClanCommand::admin_disband$lambda$53);
    }
    
    @Async
    @Execute(route = "admin set faction")
    @Permission({ "elementclans.admin.set.faction" })
    public final void admin set faction(@NotNull final CommandSender sender, @Arg @NotNull final String clan, @Arg @NotNull final Faction faction) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        Intrinsics.checkNotNullParameter((Object)clan, "clan");
        Intrinsics.checkNotNullParameter((Object)faction, "faction");
        this.viewService.handleException(sender, (Function0<Unit>)ClanCommand::admin_set_faction$lambda$54);
    }
    
    @Async
    @Execute(route = "admin set exp")
    @Permission({ "elementclans.admin.set.exp" })
    public final void admin set exp(@NotNull final CommandSender sender, @Arg @NotNull final String clan, @Arg final double exp) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        Intrinsics.checkNotNullParameter((Object)clan, "clan");
        this.viewService.handleException(sender, (Function0<Unit>)ClanCommand::admin_set_exp$lambda$55);
    }
    
    @Async
    @Execute(route = "admin reload")
    @Permission({ "elementclans.admin.reload" })
    public final void admin reload(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        this.configurationProvider.reload();
        this.messagesConfiguration.reload();
        this.menusConfiguration.reload();
        this.mainGuiWithClanConfig.reload();
        this.boostShopConfig.reload();
        this.menuService.reload();
        this.clanWarController.reload();
        this.warTargetSelectMenuConfiguration.reload();
        AdventureExtensionsKt.sendChatMiniMessage(sender, this.getMessages().getAdminOperationSuccessful());
    }
    
    @Async
    @Execute(route = "admin create clan")
    @Permission({ "elementclans.admin.create.clan" })
    public final void admin create clan(@NotNull final CommandSender sender, @Opt @NotNull final Option<Integer> amount) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        Intrinsics.checkNotNullParameter((Object)amount, "amount");
        final List clanNames = new ArrayList();
        final Object orElseGet = amount.filter((Predicate)ClanCommand::admin_create_clan$lambda$56).orElseGet((Object)1);
        Intrinsics.checkNotNullExpressionValue(orElseGet, "orElseGet(...)");
        for (int intValue = ((Number)orElseGet).intValue(), i = 0; i < intValue; ++i) {
            final int it = i;
            final int n = 0;
            clanNames.add(this.clanController.createRandomClan().getDisplayName());
        }
        sender.sendMessage(ExtensionsKt.parseMiniMessage$default(this.getMessages().getAdminClansCreated(), new TagResolver[] { (TagResolver)Placeholder.component("names", (ComponentLike)Component.join(JoinConfiguration.separator((ComponentLike)Component.space()), (Iterable)clanNames)) }, (MiniMessage)null, 2, (Object)null));
    }
    
    @Async
    @Execute(route = "admin wipe redis")
    @Permission({ "elementclans.admin.wipe.redis" })
    public final void admin wipe redis(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        this.dataService.wipeRedis();
        sender.sendMessage(this.getMessages().getAdminOperationSuccessful());
    }
    
    @Async
    @Execute(route = "admin cc on")
    @Permission({ "elementclans.admin.cc" })
    public final void admin cc on(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final ClanController clanController = this.clanController;
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        clanController.enableClanChatSpy(uniqueId);
        player.sendMessage(this.getMessages().getAdminClanChatSpyEnabled());
    }
    
    @Async
    @Execute(route = "admin cc off")
    @Permission({ "elementclans.admin.cc" })
    public final void admin cc off(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final ClanController clanController = this.clanController;
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        clanController.disableClanChatSpy(uniqueId);
        player.sendMessage(this.getMessages().getAdminClanChatSpyDisabled());
    }
    
    @Async
    @Execute(route = "admin update ratingtop")
    @Permission({ "elementclans.update.ratingtop" })
    public final void admin update ratingtop(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        this.clanController.updateClanRatingTop();
        sender.sendMessage(this.getMessages().getAdminOperationSuccessful());
    }
    
    @Async
    @Execute(route = "admin debug kills")
    @Permission({ "elementclans.admin.debug.kills" })
    public final void admin debug kills(@NotNull final CommandSender sender, @Arg @NotNull final LocalOfflinePlayer player) {
        // 
        // This method could not be decompiled.
        // 
        // Could not show original bytecode, likely due to the same error.
        // 
        // The error that occurred was:
        // 
        // com.strobel.assembler.metadata.MethodBodyParseException: An error occurred while parsing the bytecode of method 'ru/elementcraft/clans/commands/ClanCommand.admin debug kills:(Lorg/bukkit/command/CommandSender;Lru/elementcraft/commons/paper/LocalOfflinePlayer;)V'.
        //     at com.strobel.assembler.metadata.MethodReader.readBody(MethodReader.java:67)
        //     at com.strobel.assembler.metadata.MethodDefinition.tryLoadBody(MethodDefinition.java:729)
        //     at com.strobel.assembler.metadata.MethodDefinition.getBody(MethodDefinition.java:83)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:194)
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
        // Caused by: java.lang.reflect.GenericSignatureFormatError
        //     at com.strobel.assembler.metadata.signatures.SignatureParser.error(SignatureParser.java:73)
        //     at com.strobel.assembler.metadata.signatures.SignatureParser.parseSimpleClassTypeSignature(SignatureParser.java:223)
        //     at com.strobel.assembler.metadata.signatures.SignatureParser.parseClassTypeSignatureSuffix(SignatureParser.java:232)
        //     at com.strobel.assembler.metadata.signatures.SignatureParser.parseClassTypeSignature(SignatureParser.java:194)
        //     at com.strobel.assembler.metadata.signatures.SignatureParser.parseFieldTypeSignature(SignatureParser.java:174)
        //     at com.strobel.assembler.metadata.signatures.SignatureParser.parseTypeSignature(SignatureParser.java:324)
        //     at com.strobel.assembler.metadata.signatures.SignatureParser.parseTypeSignature(SignatureParser.java:100)
        //     at com.strobel.assembler.metadata.MetadataParser.parseTypeSignature(MetadataParser.java:133)
        //     at com.strobel.assembler.metadata.MetadataParser.parseTypeDescriptor(MetadataParser.java:127)
        //     at com.strobel.assembler.metadata.ClassFileReader$Scope.lookupType(ClassFileReader.java:1493)
        //     at com.strobel.assembler.metadata.MethodReader.readBodyCore(MethodReader.java:187)
        //     at com.strobel.assembler.metadata.MethodReader.readBody(MethodReader.java:63)
        //     ... 16 more
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Async
    @Execute(route = "admin debug roles")
    @Permission({ "elementclans.admin.debug.roles" })
    public final void admin debug roles(@NotNull final CommandSender sender) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "sender"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* sender */
        //     8: invokestatic    net/kyori/adventure/text/JoinConfiguration.newlines:()Lnet/kyori/adventure/text/JoinConfiguration;
        //    11: invokestatic    ru/elementcraft/clans/model/MemberRole.getEntries:()Lkotlin/enums/EnumEntries;
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: astore_2       
        //    18: astore          13
        //    20: astore          12
        //    22: iconst_0       
        //    23: istore_3        /* $i$f$map */
        //    24: aload_2         /* $this$map$iv */
        //    25: astore          4
        //    27: new             Ljava/util/ArrayList;
        //    30: dup            
        //    31: aload_2         /* $this$map$iv */
        //    32: bipush          10
        //    34: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    37: invokespecial   java/util/ArrayList.<init>:(I)V
        //    40: checkcast       Ljava/util/Collection;
        //    43: astore          destination$iv$iv
        //    45: iconst_0       
        //    46: istore          $i$f$mapTo
        //    48: aload           $this$mapTo$iv$iv
        //    50: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    55: astore          7
        //    57: aload           7
        //    59: invokeinterface java/util/Iterator.hasNext:()Z
        //    64: ifeq            268
        //    67: aload           7
        //    69: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    74: astore          item$iv$iv
        //    76: aload           destination$iv$iv
        //    78: aload           item$iv$iv
        //    80: checkcast       Lru/elementcraft/clans/model/MemberRole;
        //    83: astore          9
        //    85: astore          14
        //    87: iconst_0       
        //    88: istore          $i$a$-map-ClanCommand$admin debug roles$1
        //    90: ldc_w           "<green><raw> <gray>'<reset><display-name><gray>'<reset> = <permissions>"
        //    93: iconst_3       
        //    94: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //    97: astore          11
        //    99: aload           11
        //   101: iconst_0       
        //   102: ldc_w           "raw"
        //   105: aload           role
        //   107: invokevirtual   ru/elementcraft/clans/model/MemberRole.name:()Ljava/lang/String;
        //   110: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   113: aastore        
        //   114: aload           11
        //   116: iconst_1       
        //   117: ldc_w           "display-name"
        //   120: aload_0         /* this */
        //   121: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   124: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getRoles:()Ljava/util/Map;
        //   127: aload           role
        //   129: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   134: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   137: dup            
        //   138: ifnull          147
        //   141: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   144: goto            164
        //   147: pop            
        //   148: ldc_w           "<red>\u041d\u0435 \u043f\u0435\u0440\u0435\u0432\u0435\u0434\u0435\u043d\u043e"
        //   151: iconst_0       
        //   152: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   155: aconst_null    
        //   156: iconst_2       
        //   157: aconst_null    
        //   158: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   161: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   164: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   167: aastore        
        //   168: aload           11
        //   170: iconst_2       
        //   171: ldc_w           "permissions"
        //   174: ldc_w           "<gray>, </gray>"
        //   177: iconst_0       
        //   178: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   181: aconst_null    
        //   182: iconst_2       
        //   183: aconst_null    
        //   184: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   187: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   190: invokestatic    net/kyori/adventure/text/JoinConfiguration.separator:(Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/JoinConfiguration;
        //   193: invokestatic    ru/elementcraft/clans/model/MemberPermission.getEntries:()Lkotlin/enums/EnumEntries;
        //   196: checkcast       Ljava/lang/Iterable;
        //   199: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   202: aload           role
        //   204: invokedynamic   BootstrapMethod #33, invoke:(Lru/elementcraft/clans/model/MemberRole;)Lkotlin/jvm/functions/Function1;
        //   209: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   212: invokedynamic   BootstrapMethod #34, invoke:()Lkotlin/jvm/functions/Function1;
        //   217: invokestatic    kotlin/sequences/SequencesKt.map:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   220: invokestatic    kotlin/sequences/SequencesKt.sorted:(Lkotlin/sequences/Sequence;)Lkotlin/sequences/Sequence;
        //   223: invokedynamic   BootstrapMethod #35, invoke:()Lkotlin/jvm/functions/Function1;
        //   228: invokestatic    kotlin/sequences/SequencesKt.map:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   231: invokestatic    kotlin/sequences/SequencesKt.toList:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //   234: checkcast       Ljava/lang/Iterable;
        //   237: invokestatic    net/kyori/adventure/text/Component.join:(Lnet/kyori/adventure/text/JoinConfiguration;Ljava/lang/Iterable;)Lnet/kyori/adventure/text/Component;
        //   240: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   243: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   246: aastore        
        //   247: aload           11
        //   249: aconst_null    
        //   250: iconst_2       
        //   251: aconst_null    
        //   252: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   255: nop            
        //   256: aload           14
        //   258: swap           
        //   259: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   264: pop            
        //   265: goto            57
        //   268: aload           destination$iv$iv
        //   270: checkcast       Ljava/util/List;
        //   273: nop            
        //   274: astore          14
        //   276: aload           12
        //   278: aload           13
        //   280: aload           14
        //   282: checkcast       Ljava/lang/Iterable;
        //   285: invokestatic    net/kyori/adventure/text/Component.join:(Lnet/kyori/adventure/text/JoinConfiguration;Ljava/lang/Iterable;)Lnet/kyori/adventure/text/Component;
        //   288: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   293: return         
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  sender  
        //    StackMapTable: 00 04 FF 00 39 00 0E 07 00 02 07 00 E9 07 02 58 01 07 02 58 07 02 AE 01 07 02 B4 00 00 00 00 07 00 E9 07 02 52 00 00 FF 00 59 00 0F 07 00 02 07 00 E9 07 02 58 01 07 02 58 07 02 AE 01 07 02 B4 07 00 04 07 02 D4 01 07 02 F0 07 00 E9 07 02 52 07 02 AE 00 05 07 02 F2 07 02 F0 01 07 02 F2 07 02 EE FF 00 10 00 0F 07 00 02 07 00 E9 07 02 58 01 07 02 58 07 02 AE 01 07 02 B4 07 00 04 07 02 D4 01 07 02 F0 07 00 E9 07 02 52 07 02 AE 00 05 07 02 F2 07 02 F0 01 07 02 F2 07 02 50 FF 00 67 00 0E 07 00 02 07 00 E9 07 02 58 01 07 02 58 07 02 AE 01 07 02 B4 00 00 00 00 07 00 E9 07 02 52 00 00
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
    
    private final Component format(final PlayerKill kill) {
        final String dateFormatted = ru.elementcraft.commons.universal.ExtensionsKt.format(kill.getDate(), DateTimeFormatters.Companion.getYearMouthDayHourMinuteSecond());
        final TextComponent.Builder builder = (TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)Component.text().append((Component)Component.text(dateFormatted, (TextColor)NamedTextColor.AQUA))).append((Component)Component.text(" | "))).append((Component)Component.text(kill.getType().name(), (TextColor)NamedTextColor.RED))).append((Component)Component.text(" | "));
        String name;
        if ((name = new LocalOfflinePlayer(this.server, kill.getVictimUuid()).getName()) == null) {
            name = "?";
        }
        final BuildableComponent build = ((TextComponent.Builder)builder.append((Component)Component.text(name, (TextColor)NamedTextColor.GRAY))).build();
        Intrinsics.checkNotNullExpressionValue((Object)build, "build(...)");
        return (Component)build;
    }
    
    private static final Unit onCommand$lambda$0(final ClanCommand this$0, final Player $player) {
        this$0.menuService.openMainMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit create$lambda$1(final ClanCommand this$0, final Player $player) {
        this$0.menuService.openClanCreationMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit invite$lambda$2(final ClanCommand this$0, final Player $player, final Player $target) {
        final InvitationSendResult result = this$0.clanController.invite($player, $target);
        AdventureExtensionsKt.sendMessage((CommandSender)$target, StringsKt.replace$default(this$0.getMessages().getInviteReceive(), "%clan%", result.getCallerClanName(), false, 4, (Object)null), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()), (TagResolver)Placeholder.component("clan", (ComponentLike)result.getCallerClanDisplayName()) });
        AdventureExtensionsKt.sendMessage((CommandSender)$player, this$0.getMessages().getInviteSent(), new TagResolver[] { (TagResolver)Placeholder.unparsed("target", $target.getName()) });
        return Unit.INSTANCE;
    }
    
    private static final Unit accept$lambda$4$lambda$3(final Component $message, final PlayerData <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        player.sendMessage($message);
        return Unit.INSTANCE;
    }
    
    private static final Unit accept$lambda$4(final ClanCommand this$0, final Player $player, final String $clan) {
        final InvitationAcceptResult result = this$0.clanController.acceptInvitation($player, $clan);
        AdventureExtensionsKt.sendMessage((CommandSender)$player, this$0.getMessages().getInviteAccepted(), new TagResolver[] { (TagResolver)Placeholder.component("clan", (ComponentLike)result.getJoinedClanDisplayName()) });
        final Component message = ExtensionsKt.parseMiniMessage$default(this$0.getMessages().getNewMember(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) }, (MiniMessage)null, 2, (Object)null);
        this$0.clanController.forEachOnlineMember(result.getJoinedClanId(), (Function2<? super PlayerData, ? super Player, Unit>)ClanCommand::accept$lambda$4$lambda$3);
        return Unit.INSTANCE;
    }
    
    private static final Unit reject$lambda$5(final ClanCommand this$0, final Player $player, final String $clan) {
        final InvitationRejectResult result = this$0.clanController.rejectInvitation($player, $clan);
        AdventureExtensionsKt.sendMessage((CommandSender)$player, this$0.getMessages().getInviteRejected(), new TagResolver[] { (TagResolver)Placeholder.component("clan", (ComponentLike)result.getRejectedClanDisplayName()) });
        return Unit.INSTANCE;
    }
    
    private static final Unit deposit$lambda$6(final ClanCommand this$0, final Player $player, final long $amount) {
        final ClanBankDepositResult result = this$0.clanController.depositToClanBank($player, $amount);
        AdventureExtensionsKt.sendMessage((CommandSender)$player, this$0.getMessages().getBankDepositSuccess(), new TagResolver[] { Formatter.number("amount", (Number)$amount), Formatter.number("new_balance", (Number)result.getNewBalance()) });
        return Unit.INSTANCE;
    }
    
    private static final Unit withdraw$lambda$7(final ClanCommand this$0, final Player $player, final long $amount) {
        final ClanBankWithdrawResult result = this$0.clanController.withdrawFromClanBank($player, $amount);
        AdventureExtensionsKt.sendMessage((CommandSender)$player, this$0.getMessages().getBankWithdrawSuccess(), new TagResolver[] { Formatter.number("amount", (Number)$amount), Formatter.number("new_balance", (Number)result.getNewBalance()) });
        return Unit.INSTANCE;
    }
    
    private static final Unit sethome$lambda$8(final ClanCommand this$0, final Player $player) {
        this$0.clanController.setClanHome($player);
        AdventureExtensionsKt.sendChatMiniMessage((CommandSender)$player, this$0.getMessages().getSetHomeSuccess());
        return Unit.INSTANCE;
    }
    
    private static final Unit home$lambda$11$lambda$9(final Player $player, final ClanCommand this$0, final Boolean it) {
        AdventureExtensionsKt.sendChatMiniMessage((CommandSender)$player, ((boolean)it) ? this$0.getMessages().getHomeTeleportSuccess() : this$0.getMessages().getErrors().getTeleportationAborted());
        return Unit.INSTANCE;
    }
    
    private static final void home$lambda$11$lambda$10(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit home$lambda$11(final ClanCommand this$0, final Player $player) {
        this$0.clanController.teleportToClanHome($player).thenAcceptAsync(ClanCommand::home$lambda$11$lambda$10);
        return Unit.INSTANCE;
    }
    
    private static final Unit ff$lambda$13$lambda$12(final String $message, final PlayerData <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        AdventureExtensionsKt.sendChatMiniMessage((CommandSender)player, $message);
        return Unit.INSTANCE;
    }
    
    private static final Unit ff$lambda$13(final ClanCommand this$0, final Player $player) {
        final ToggleFriendlyFireResult result = this$0.clanController.toggleFriendlyFire($player);
        final String message = result.getNewState() ? this$0.getMessages().getFriendlyFireIsNowEnabled() : this$0.getMessages().getFriendlyFireIsNowDisabled();
        this$0.clanController.forEachOnlineMember(result.getClanId(), (Function2<? super PlayerData, ? super Player, Unit>)ClanCommand::ff$lambda$13$lambda$12);
        return Unit.INSTANCE;
    }
    
    private static final Unit broadcast$lambda$14(final ClanCommand this$0, final Player $player, final String $message) {
        this$0.clanController.broadcastClanMessage($player, $message);
        return Unit.INSTANCE;
    }
    
    private static final Unit chest$lambda$15(final ClanCommand this$0, final Player $player) {
        this$0.clanController.openClanChest($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit kick$lambda$18$lambda$17$lambda$16(final Component $message, final PlayerData <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        player.sendMessage($message);
        return Unit.INSTANCE;
    }
    
    private static final Unit kick$lambda$18(final ClanCommand this$0, final Player $player, final LocalOfflinePlayer $target) {
        final ClanController clanController = this$0.clanController;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final KickResult result = clanController.kick(uniqueId, $target.getUniqueId());
        final Player onlinePlayer = $target.getOnlinePlayer();
        if (onlinePlayer != null) {
            AdventureExtensionsKt.sendMessage((CommandSender)onlinePlayer, this$0.getMessages().getKickTarget(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) });
        }
        final String kickEveryone = this$0.getMessages().getKickEveryone();
        final TagResolver[] array = { (TagResolver)Placeholder.unparsed("player", $player.getName()), null };
        final int n = 1;
        final String s = "target";
        String name;
        if ((name = $target.getName()) == null) {
            name = "?";
        }
        array[n] = (TagResolver)Placeholder.unparsed(s, name);
        final Component message = ExtensionsKt.parseMiniMessage$default(kickEveryone, array, (MiniMessage)null, 2, (Object)null);
        final int n2 = 0;
        this$0.clanController.forEachOnlineMember(result.getClanId(), (Function2<? super PlayerData, ? super Player, Unit>)ClanCommand::kick$lambda$18$lambda$17$lambda$16);
        return Unit.INSTANCE;
    }
    
    private static final Unit leave$lambda$21$lambda$20$lambda$19(final Component $message, final PlayerData <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        player.sendMessage($message);
        return Unit.INSTANCE;
    }
    
    private static final Unit leave$lambda$21(final ClanCommand this$0, final Player $player) {
        final ClanController clanController = this$0.clanController;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanLeaveResult result = clanController.leaveClan(uniqueId);
        $player.sendMessage(this$0.getMessages().getLeaveSender());
        final Component message = ExtensionsKt.parseMiniMessage$default(this$0.getMessages().getLeaveEveryone(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) }, (MiniMessage)null, 2, (Object)null);
        final int n = 0;
        this$0.clanController.forEachOnlineMember(result.getClanId(), (Function2<? super PlayerData, ? super Player, Unit>)ClanCommand::leave$lambda$21$lambda$20$lambda$19);
        return Unit.INSTANCE;
    }
    
    private static final ClanDataSnapshot top_exp$lambda$26$lambda$23(final Player $player, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan = $this$read.player(uniqueId).getClan();
        ClanDataSnapshot snapshot;
        if (clan != null) {
            final ClanData it = clan;
            final int n = 0;
            snapshot = $this$read.createSnapshot(it, ClanDataSnapshot.Parameters.FETCH_MEMBERS_COUNT);
        }
        else {
            snapshot = null;
        }
        return snapshot;
    }
    
    private static final Unit top_exp$lambda$26(final ClanCommand this$0, final Option $page, final Player $player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //     4: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByExperience:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience;
        //     7: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience.getPageSize:()I
        //    10: istore_3        /* pageSize */
        //    11: aload_1         /* $page */
        //    12: iconst_1       
        //    13: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    16: invokevirtual   ru/elementcraft/commons/__libraries__/panda_std/Option.orElseGet:(Ljava/lang/Object;)Ljava/lang/Object;
        //    19: dup            
        //    20: ldc_w           "orElseGet(...)"
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    26: checkcast       Ljava/lang/Number;
        //    29: invokevirtual   java/lang/Number.intValue:()I
        //    32: iconst_1       
        //    33: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    36: iconst_1       
        //    37: isub           
        //    38: istore          currentPage
        //    40: aload_0         /* this$0 */
        //    41: getfield        ru/elementcraft/clans/commands/ClanCommand.clanController:Lru/elementcraft/clans/controller/ClanController;
        //    44: iload           currentPage
        //    46: iload_3         /* pageSize */
        //    47: imul           
        //    48: iload_3         /* pageSize */
        //    49: iconst_1       
        //    50: iadd           
        //    51: iconst_1       
        //    52: anewarray       Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    55: astore          6
        //    57: aload           6
        //    59: iconst_0       
        //    60: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_MEMBERS_COUNT:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    63: aastore        
        //    64: aload           6
        //    66: invokeinterface ru/elementcraft/clans/controller/ClanController.getClanTopByExperience:(II[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Ljava/util/List;
        //    71: astore          top
        //    73: aload_0         /* this$0 */
        //    74: getfield        ru/elementcraft/clans/commands/ClanCommand.dataService:Lru/elementcraft/clans/controller/DataService;
        //    77: aload_2         /* $player */
        //    78: invokedynamic   BootstrapMethod #42, invoke:(Lorg/bukkit/entity/Player;)Lkotlin/jvm/functions/Function1;
        //    83: invokevirtual   ru/elementcraft/clans/controller/DataService.read:(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
        //    86: checkcast       Lru/elementcraft/clans/model/ClanDataSnapshot;
        //    89: astore          playerClanSnapshot
        //    91: iload           currentPage
        //    93: ifne            119
        //    96: aload_0         /* this$0 */
        //    97: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   100: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByExperience:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience;
        //   103: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience.getNoPreviousPage:()Ljava/lang/String;
        //   106: iconst_0       
        //   107: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   110: aconst_null    
        //   111: iconst_2       
        //   112: aconst_null    
        //   113: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   116: goto            153
        //   119: aload_0         /* this$0 */
        //   120: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   123: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByExperience:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience;
        //   126: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience.getPreviousPage:()Ljava/lang/String;
        //   129: ldc_w           "%previousPage%"
        //   132: iload           currentPage
        //   134: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   137: iconst_0       
        //   138: iconst_4       
        //   139: aconst_null    
        //   140: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
        //   143: iconst_0       
        //   144: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   147: aconst_null    
        //   148: iconst_2       
        //   149: aconst_null    
        //   150: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   153: astore          previousPageComponent
        //   155: aload           top
        //   157: invokeinterface java/util/List.size:()I
        //   162: iload_3         /* pageSize */
        //   163: if_icmpgt       189
        //   166: aload_0         /* this$0 */
        //   167: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   170: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByExperience:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience;
        //   173: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience.getNoNextPage:()Ljava/lang/String;
        //   176: iconst_0       
        //   177: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   180: aconst_null    
        //   181: iconst_2       
        //   182: aconst_null    
        //   183: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   186: goto            225
        //   189: aload_0         /* this$0 */
        //   190: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   193: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByExperience:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience;
        //   196: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience.getNextPage:()Ljava/lang/String;
        //   199: ldc_w           "%nextPage%"
        //   202: iload           currentPage
        //   204: iconst_2       
        //   205: iadd           
        //   206: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   209: iconst_0       
        //   210: iconst_4       
        //   211: aconst_null    
        //   212: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
        //   215: iconst_0       
        //   216: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   219: aconst_null    
        //   220: iconst_2       
        //   221: aconst_null    
        //   222: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   225: astore          nextPageComponent
        //   227: invokestatic    net/kyori/adventure/text/JoinConfiguration.newlines:()Lnet/kyori/adventure/text/JoinConfiguration;
        //   230: aload           top
        //   232: checkcast       Ljava/lang/Iterable;
        //   235: iload_3         /* pageSize */
        //   236: invokestatic    kotlin/collections/CollectionsKt.take:(Ljava/lang/Iterable;I)Ljava/util/List;
        //   239: checkcast       Ljava/lang/Iterable;
        //   242: astore          11
        //   244: astore          23
        //   246: iconst_0       
        //   247: istore          $i$f$mapIndexed
        //   249: aload           $this$mapIndexed$iv
        //   251: astore          13
        //   253: new             Ljava/util/ArrayList;
        //   256: dup            
        //   257: aload           $this$mapIndexed$iv
        //   259: bipush          10
        //   261: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   264: invokespecial   java/util/ArrayList.<init>:(I)V
        //   267: checkcast       Ljava/util/Collection;
        //   270: astore          destination$iv$iv
        //   272: iconst_0       
        //   273: istore          $i$f$mapIndexedTo
        //   275: iconst_0       
        //   276: istore          index$iv$iv
        //   278: aload           $this$mapIndexedTo$iv$iv
        //   280: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   285: astore          17
        //   287: aload           17
        //   289: invokeinterface java/util/Iterator.hasNext:()Z
        //   294: ifeq            370
        //   297: aload           17
        //   299: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   304: astore          item$iv$iv
        //   306: aload           destination$iv$iv
        //   308: iload           index$iv$iv
        //   310: iinc            index$iv$iv, 1
        //   313: istore          19
        //   315: iload           19
        //   317: ifge            323
        //   320: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   323: iload           19
        //   325: aload           item$iv$iv
        //   327: checkcast       Lru/elementcraft/clans/model/ClanDataSnapshot;
        //   330: astore          20
        //   332: istore          21
        //   334: astore          24
        //   336: iconst_0       
        //   337: istore          $i$a$-mapIndexed-ClanCommand$top exp$1$lines$1
        //   339: aload_0         /* this$0 */
        //   340: getfield        ru/elementcraft/clans/commands/ClanCommand.viewService:Lru/elementcraft/clans/view/ViewService;
        //   343: iload           currentPage
        //   345: iload_3         /* pageSize */
        //   346: imul           
        //   347: iload           index
        //   349: iadd           
        //   350: iconst_1       
        //   351: iadd           
        //   352: i2l            
        //   353: aload           clan
        //   355: invokevirtual   ru/elementcraft/clans/view/ViewService.formatExpTopLine:(JLru/elementcraft/clans/model/ClanDataSnapshot;)Lnet/kyori/adventure/text/Component;
        //   358: aload           24
        //   360: swap           
        //   361: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   366: pop            
        //   367: goto            287
        //   370: aload           destination$iv$iv
        //   372: checkcast       Ljava/util/List;
        //   375: nop            
        //   376: aload           23
        //   378: swap           
        //   379: checkcast       Ljava/lang/Iterable;
        //   382: invokestatic    net/kyori/adventure/text/Component.join:(Lnet/kyori/adventure/text/JoinConfiguration;Ljava/lang/Iterable;)Lnet/kyori/adventure/text/Component;
        //   385: dup            
        //   386: ldc_w           "join(...)"
        //   389: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   392: astore          lines
        //   394: aload           playerClanSnapshot
        //   396: ifnull          433
        //   399: aload           playerClanSnapshot
        //   401: astore          it
        //   403: iconst_0       
        //   404: istore          $i$a$-let-ClanCommand$top exp$1$callerClanLine$1
        //   406: aload_0         /* this$0 */
        //   407: getfield        ru/elementcraft/clans/commands/ClanCommand.viewService:Lru/elementcraft/clans/view/ViewService;
        //   410: aload           it
        //   412: invokevirtual   ru/elementcraft/clans/model/ClanDataSnapshot.getExperienceTopPosition:()J
        //   415: aload           it
        //   417: invokevirtual   ru/elementcraft/clans/view/ViewService.formatExpTopLine:(JLru/elementcraft/clans/model/ClanDataSnapshot;)Lnet/kyori/adventure/text/Component;
        //   420: nop            
        //   421: astore          11
        //   423: aload           11
        //   425: ifnull          433
        //   428: aload           11
        //   430: goto            453
        //   433: aload_0         /* this$0 */
        //   434: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   437: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByExperience:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience;
        //   440: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience.getNoCallerClanLine:()Ljava/lang/String;
        //   443: iconst_0       
        //   444: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   447: aconst_null    
        //   448: iconst_2       
        //   449: aconst_null    
        //   450: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   453: astore          callerClanLine
        //   455: aload_2         /* $player */
        //   456: aload_0         /* this$0 */
        //   457: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   460: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByExperience:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience;
        //   463: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience.getTemplate:()Ljava/lang/String;
        //   466: iconst_4       
        //   467: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   470: astore          11
        //   472: aload           11
        //   474: iconst_0       
        //   475: ldc_w           "lines"
        //   478: aload           lines
        //   480: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   483: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   486: aastore        
        //   487: aload           11
        //   489: iconst_1       
        //   490: ldc_w           "caller_clan_line"
        //   493: aload           callerClanLine
        //   495: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   498: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   501: aastore        
        //   502: aload           11
        //   504: iconst_2       
        //   505: ldc_w           "previous_page"
        //   508: aload           previousPageComponent
        //   510: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   513: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   516: aastore        
        //   517: aload           11
        //   519: iconst_3       
        //   520: ldc_w           "next_page"
        //   523: aload           nextPageComponent
        //   525: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   528: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   531: aastore        
        //   532: aload           11
        //   534: aconst_null    
        //   535: iconst_2       
        //   536: aconst_null    
        //   537: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   540: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   545: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   548: areturn        
        //    MethodParameters:
        //  Name     Flags      
        //  -------  ---------
        //  this$0   SYNTHETIC
        //  $page    SYNTHETIC
        //  $player  SYNTHETIC
        //    StackMapTable: 00 09 FF 00 77 00 07 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 00 00 61 07 02 4A FC 00 23 07 02 4A 63 07 02 4A FF 00 3D 00 18 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 07 02 4A 07 02 4A 00 00 07 02 58 01 07 02 58 07 02 AE 01 01 07 02 B4 00 00 00 00 00 07 02 52 00 00 FF 00 23 00 18 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 07 02 4A 07 02 4A 00 00 07 02 58 01 07 02 58 07 02 AE 01 01 07 02 B4 07 00 04 01 00 00 00 07 02 52 00 01 07 02 AE FF 00 2E 00 18 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 07 02 4A 07 02 4A 00 00 07 02 58 01 07 02 58 07 02 AE 01 01 07 02 B4 00 00 00 00 00 07 02 52 00 00 FF 00 3E 00 18 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 07 02 4A 07 02 4A 07 02 4A 00 07 00 04 01 07 00 04 00 01 01 07 02 B4 00 00 00 00 00 07 02 52 00 00 53 07 02 4A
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
    
    private static final ClanDataSnapshot top_rating$lambda$31$lambda$28(final Player $player, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan = $this$read.player(uniqueId).getClan();
        ClanDataSnapshot snapshot;
        if (clan != null) {
            final ClanData it = clan;
            final int n = 0;
            snapshot = $this$read.createSnapshot(it, ClanDataSnapshot.Parameters.FETCH_MEMBERS_COUNT, ClanDataSnapshot.Parameters.FETCH_TOTAL_RATING);
        }
        else {
            snapshot = null;
        }
        return snapshot;
    }
    
    private static final Unit top_rating$lambda$31(final ClanCommand this$0, final Option $page, final Player $player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //     4: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByRating:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating;
        //     7: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating.getPageSize:()I
        //    10: istore_3        /* pageSize */
        //    11: aload_1         /* $page */
        //    12: iconst_1       
        //    13: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    16: invokevirtual   ru/elementcraft/commons/__libraries__/panda_std/Option.orElseGet:(Ljava/lang/Object;)Ljava/lang/Object;
        //    19: dup            
        //    20: ldc_w           "orElseGet(...)"
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    26: checkcast       Ljava/lang/Number;
        //    29: invokevirtual   java/lang/Number.intValue:()I
        //    32: iconst_1       
        //    33: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    36: iconst_1       
        //    37: isub           
        //    38: istore          currentPage
        //    40: aload_0         /* this$0 */
        //    41: getfield        ru/elementcraft/clans/commands/ClanCommand.clanController:Lru/elementcraft/clans/controller/ClanController;
        //    44: iload           currentPage
        //    46: iload_3         /* pageSize */
        //    47: imul           
        //    48: iload_3         /* pageSize */
        //    49: iconst_1       
        //    50: iadd           
        //    51: iconst_2       
        //    52: anewarray       Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    55: astore          6
        //    57: aload           6
        //    59: iconst_0       
        //    60: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_MEMBERS_COUNT:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    63: aastore        
        //    64: aload           6
        //    66: iconst_1       
        //    67: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_TOTAL_RATING:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    70: aastore        
        //    71: aload           6
        //    73: invokeinterface ru/elementcraft/clans/controller/ClanController.getRatingTop:(II[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Ljava/util/List;
        //    78: astore          top
        //    80: aload_0         /* this$0 */
        //    81: getfield        ru/elementcraft/clans/commands/ClanCommand.dataService:Lru/elementcraft/clans/controller/DataService;
        //    84: aload_2         /* $player */
        //    85: invokedynamic   BootstrapMethod #43, invoke:(Lorg/bukkit/entity/Player;)Lkotlin/jvm/functions/Function1;
        //    90: invokevirtual   ru/elementcraft/clans/controller/DataService.read:(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
        //    93: checkcast       Lru/elementcraft/clans/model/ClanDataSnapshot;
        //    96: astore          playerClanSnapshot
        //    98: iload           currentPage
        //   100: ifne            126
        //   103: aload_0         /* this$0 */
        //   104: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   107: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByRating:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating;
        //   110: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating.getNoPreviousPage:()Ljava/lang/String;
        //   113: iconst_0       
        //   114: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   117: aconst_null    
        //   118: iconst_2       
        //   119: aconst_null    
        //   120: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   123: goto            160
        //   126: aload_0         /* this$0 */
        //   127: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   130: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByRating:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating;
        //   133: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating.getPreviousPage:()Ljava/lang/String;
        //   136: ldc_w           "%previousPage%"
        //   139: iload           currentPage
        //   141: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   144: iconst_0       
        //   145: iconst_4       
        //   146: aconst_null    
        //   147: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
        //   150: iconst_0       
        //   151: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   154: aconst_null    
        //   155: iconst_2       
        //   156: aconst_null    
        //   157: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   160: astore          previousPageComponent
        //   162: aload           top
        //   164: invokeinterface java/util/List.size:()I
        //   169: iload_3         /* pageSize */
        //   170: if_icmpgt       196
        //   173: aload_0         /* this$0 */
        //   174: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   177: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByRating:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating;
        //   180: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating.getNoNextPage:()Ljava/lang/String;
        //   183: iconst_0       
        //   184: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   187: aconst_null    
        //   188: iconst_2       
        //   189: aconst_null    
        //   190: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   193: goto            232
        //   196: aload_0         /* this$0 */
        //   197: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   200: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByRating:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating;
        //   203: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating.getNextPage:()Ljava/lang/String;
        //   206: ldc_w           "%nextPage%"
        //   209: iload           currentPage
        //   211: iconst_2       
        //   212: iadd           
        //   213: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   216: iconst_0       
        //   217: iconst_4       
        //   218: aconst_null    
        //   219: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
        //   222: iconst_0       
        //   223: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   226: aconst_null    
        //   227: iconst_2       
        //   228: aconst_null    
        //   229: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   232: astore          nextPageComponent
        //   234: invokestatic    net/kyori/adventure/text/JoinConfiguration.newlines:()Lnet/kyori/adventure/text/JoinConfiguration;
        //   237: aload           top
        //   239: checkcast       Ljava/lang/Iterable;
        //   242: iload_3         /* pageSize */
        //   243: invokestatic    kotlin/collections/CollectionsKt.take:(Ljava/lang/Iterable;I)Ljava/util/List;
        //   246: checkcast       Ljava/lang/Iterable;
        //   249: astore          11
        //   251: astore          23
        //   253: iconst_0       
        //   254: istore          $i$f$mapIndexed
        //   256: aload           $this$mapIndexed$iv
        //   258: astore          13
        //   260: new             Ljava/util/ArrayList;
        //   263: dup            
        //   264: aload           $this$mapIndexed$iv
        //   266: bipush          10
        //   268: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   271: invokespecial   java/util/ArrayList.<init>:(I)V
        //   274: checkcast       Ljava/util/Collection;
        //   277: astore          destination$iv$iv
        //   279: iconst_0       
        //   280: istore          $i$f$mapIndexedTo
        //   282: iconst_0       
        //   283: istore          index$iv$iv
        //   285: aload           $this$mapIndexedTo$iv$iv
        //   287: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   292: astore          17
        //   294: aload           17
        //   296: invokeinterface java/util/Iterator.hasNext:()Z
        //   301: ifeq            379
        //   304: aload           17
        //   306: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   311: astore          item$iv$iv
        //   313: aload           destination$iv$iv
        //   315: iload           index$iv$iv
        //   317: iinc            index$iv$iv, 1
        //   320: istore          19
        //   322: iload           19
        //   324: ifge            330
        //   327: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   330: iload           19
        //   332: aload           item$iv$iv
        //   334: checkcast       Lru/elementcraft/clans/model/ClanDataSnapshot;
        //   337: astore          20
        //   339: istore          21
        //   341: astore          24
        //   343: iconst_0       
        //   344: istore          $i$a$-mapIndexed-ClanCommand$top rating$1$lines$1
        //   346: aload_0         /* this$0 */
        //   347: getfield        ru/elementcraft/clans/commands/ClanCommand.viewService:Lru/elementcraft/clans/view/ViewService;
        //   350: iload           currentPage
        //   352: iload_3         /* pageSize */
        //   353: imul           
        //   354: iload           index
        //   356: iadd           
        //   357: iconst_1       
        //   358: iadd           
        //   359: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   362: aload           clan
        //   364: invokevirtual   ru/elementcraft/clans/view/ViewService.formatRatingTopLine:(Ljava/lang/Integer;Lru/elementcraft/clans/model/ClanDataSnapshot;)Lnet/kyori/adventure/text/Component;
        //   367: aload           24
        //   369: swap           
        //   370: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   375: pop            
        //   376: goto            294
        //   379: aload           destination$iv$iv
        //   381: checkcast       Ljava/util/List;
        //   384: nop            
        //   385: aload           23
        //   387: swap           
        //   388: checkcast       Ljava/lang/Iterable;
        //   391: invokestatic    net/kyori/adventure/text/Component.join:(Lnet/kyori/adventure/text/JoinConfiguration;Ljava/lang/Iterable;)Lnet/kyori/adventure/text/Component;
        //   394: dup            
        //   395: ldc_w           "join(...)"
        //   398: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   401: astore          lines
        //   403: aload           playerClanSnapshot
        //   405: ifnull          457
        //   408: aload           playerClanSnapshot
        //   410: astore          it
        //   412: iconst_0       
        //   413: istore          $i$a$-let-ClanCommand$top rating$1$callerClanLine$1
        //   415: aload_0         /* this$0 */
        //   416: getfield        ru/elementcraft/clans/commands/ClanCommand.viewService:Lru/elementcraft/clans/view/ViewService;
        //   419: aload           it
        //   421: invokevirtual   ru/elementcraft/clans/model/ClanDataSnapshot.getRatingTopPosition:()Ljava/lang/Integer;
        //   424: dup            
        //   425: ifnull          434
        //   428: invokevirtual   java/lang/Integer.intValue:()I
        //   431: goto            436
        //   434: pop            
        //   435: iconst_0       
        //   436: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   439: aload           it
        //   441: invokevirtual   ru/elementcraft/clans/view/ViewService.formatRatingTopLine:(Ljava/lang/Integer;Lru/elementcraft/clans/model/ClanDataSnapshot;)Lnet/kyori/adventure/text/Component;
        //   444: nop            
        //   445: astore          11
        //   447: aload           11
        //   449: ifnull          457
        //   452: aload           11
        //   454: goto            477
        //   457: aload_0         /* this$0 */
        //   458: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   461: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByRating:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating;
        //   464: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating.getNoCallerClanLine:()Ljava/lang/String;
        //   467: iconst_0       
        //   468: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   471: aconst_null    
        //   472: iconst_2       
        //   473: aconst_null    
        //   474: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   477: astore          callerClanLine
        //   479: aload_2         /* $player */
        //   480: aload_0         /* this$0 */
        //   481: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   484: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getTopClansByRating:()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating;
        //   487: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating.getTemplate:()Ljava/lang/String;
        //   490: iconst_4       
        //   491: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   494: astore          11
        //   496: aload           11
        //   498: iconst_0       
        //   499: ldc_w           "lines"
        //   502: aload           lines
        //   504: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   507: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   510: aastore        
        //   511: aload           11
        //   513: iconst_1       
        //   514: ldc_w           "caller_clan_line"
        //   517: aload           callerClanLine
        //   519: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   522: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   525: aastore        
        //   526: aload           11
        //   528: iconst_2       
        //   529: ldc_w           "previous_page"
        //   532: aload           previousPageComponent
        //   534: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   537: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   540: aastore        
        //   541: aload           11
        //   543: iconst_3       
        //   544: ldc_w           "next_page"
        //   547: aload           nextPageComponent
        //   549: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   552: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   555: aastore        
        //   556: aload           11
        //   558: aconst_null    
        //   559: iconst_2       
        //   560: aconst_null    
        //   561: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   564: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   569: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   572: areturn        
        //    MethodParameters:
        //  Name     Flags      
        //  -------  ---------
        //  this$0   SYNTHETIC
        //  $page    SYNTHETIC
        //  $player  SYNTHETIC
        //    StackMapTable: 00 0B FF 00 7E 00 07 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 00 00 61 07 02 4A FC 00 23 07 02 4A 63 07 02 4A FF 00 3D 00 18 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 07 02 4A 07 02 4A 00 00 07 02 58 01 07 02 58 07 02 AE 01 01 07 02 B4 00 00 00 00 00 07 02 52 00 00 FF 00 23 00 18 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 07 02 4A 07 02 4A 00 00 07 02 58 01 07 02 58 07 02 AE 01 01 07 02 B4 07 00 04 01 00 00 00 07 02 52 00 01 07 02 AE FF 00 30 00 18 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 07 02 4A 07 02 4A 00 00 07 02 58 01 07 02 58 07 02 AE 01 01 07 02 B4 00 00 00 00 00 07 02 52 00 00 FF 00 36 00 18 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 07 02 4A 07 02 4A 07 02 4A 00 07 02 58 01 07 00 94 01 01 01 07 02 B4 00 00 00 00 00 07 02 52 00 02 07 00 FE 07 02 24 FF 00 01 00 18 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 07 02 4A 07 02 4A 07 02 4A 00 07 02 58 01 07 00 94 01 01 01 07 02 B4 00 00 00 00 00 07 02 52 00 02 07 00 FE 01 FF 00 14 00 18 07 00 02 07 01 A3 07 02 79 01 01 07 02 12 07 00 94 07 02 4A 07 02 4A 07 02 4A 00 07 00 04 01 07 00 04 00 01 01 07 02 B4 00 00 00 00 00 07 02 52 00 00 53 07 02 4A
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
    
    private static final Unit exchange$lambda$32(final ClanCommand this$0, final Player $player) {
        this$0.menuService.openClanExchangeMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit manage$lambda$33(final ClanCommand this$0, final Player $player, final LocalOfflinePlayer $target) {
        this$0.menuService.openMemberManagement($player, $target.getUniqueId());
        return Unit.INSTANCE;
    }
    
    private static final Unit info$lambda$34(final ClanCommand this$0, final String $clanName, final Player $player) {
        final ClanDataSnapshot snapshot = this$0.clanController.getClanInformation($clanName, ClanDataSnapshot.Parameters.FETCH_LEADER_DATA, ClanDataSnapshot.Parameters.FETCH_MEMBERS_COUNT, ClanDataSnapshot.Parameters.FETCH_TOTAL_RATING);
        final CommandSender commandSender = (CommandSender)$player;
        final String clanInfo = this$0.getMessages().getClanInfo();
        final TagResolver[] array = new TagResolver[10];
        array[0] = (TagResolver)Placeholder.component("clan_display_name", (ComponentLike)snapshot.getDisplayName());
        final TagResolver[] array2 = array;
        final int n = 1;
        final String s = "clan_leader_name";
        final OfflinePlayer leaderData = snapshot.getLeaderData();
        String name;
        if (leaderData == null || (name = leaderData.getName()) == null) {
            name = "?";
        }
        array2[n] = (TagResolver)Placeholder.unparsed(s, name);
        array[2] = (TagResolver)Placeholder.component("clan_faction", snapshot.getFaction().translate(this$0.getMessages()));
        final TagResolver[] array3 = array;
        final int n2 = 3;
        final String s2 = "clan_members_count";
        final Integer membersCount = snapshot.getMembersCount();
        Intrinsics.checkNotNull((Object)membersCount);
        array3[n2] = Formatter.number(s2, (Number)membersCount);
        array[4] = Formatter.number("clan_level", (Number)this$0.clanController.getClanLevel(snapshot.getExperience()));
        array[5] = Formatter.number("clan_experience", (Number)snapshot.getExperience());
        array[6] = Formatter.number("clan_top_experience_position", (Number)snapshot.getExperienceTopPosition());
        final TagResolver[] array4 = array;
        final int n3 = 7;
        final String s3 = "clan_rating";
        final Long rating = snapshot.getRating();
        Intrinsics.checkNotNull((Object)rating);
        array4[n3] = Formatter.number(s3, (Number)rating);
        final TagResolver[] array5 = array;
        final int n4 = 8;
        final String s4 = "clan_top_rating_position";
        final Integer ratingTopPosition = snapshot.getRatingTopPosition();
        String string;
        if (ratingTopPosition == null || (string = ratingTopPosition.toString()) == null) {
            string = "?";
        }
        array5[n4] = (TagResolver)Placeholder.unparsed(s4, string);
        array[9] = (TagResolver)Placeholder.unparsed("clan_creation_date", ru.elementcraft.commons.universal.ExtensionsKt.format(snapshot.getCreationDate(), DateTimeFormatters.Companion.getDayMouthYear()));
        AdventureExtensionsKt.sendMessage(commandSender, clanInfo, array);
        return Unit.INSTANCE;
    }
    
    private static final LocalOfflinePlayer player$lambda$35(final Player $player) {
        return new LocalOfflinePlayer($player);
    }
    
    private static final Unit player$lambda$38(final ClanCommand this$0, final LocalOfflinePlayer $targetPlayer, final Player $player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/clans/commands/ClanCommand.clanController:Lru/elementcraft/clans/controller/ClanController;
        //     4: aload_1         /* $targetPlayer */
        //     5: invokevirtual   ru/elementcraft/commons/paper/LocalOfflinePlayer.getUniqueId:()Ljava/util/UUID;
        //     8: iconst_2       
        //     9: anewarray       Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;
        //    12: astore          4
        //    14: aload           4
        //    16: iconst_0       
        //    17: getstatic       ru/elementcraft/clans/model/PlayerDataSnapshot$Parameters.FETCH_CLAN_ID:Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;
        //    20: aastore        
        //    21: aload           4
        //    23: iconst_1       
        //    24: getstatic       ru/elementcraft/clans/model/PlayerDataSnapshot$Parameters.FETCH_TOTAL_RATING:Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;
        //    27: aastore        
        //    28: aload           4
        //    30: invokeinterface ru/elementcraft/clans/controller/ClanController.getPlayerInformation:(Ljava/util/UUID;[Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;)Lru/elementcraft/clans/model/PlayerDataSnapshot;
        //    35: astore_3        /* snapshot */
        //    36: aload_3         /* snapshot */
        //    37: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getClanId:()Ljava/lang/Integer;
        //    40: dup            
        //    41: ifnull          73
        //    44: checkcast       Ljava/lang/Number;
        //    47: invokevirtual   java/lang/Number.intValue:()I
        //    50: istore          it
        //    52: iconst_0       
        //    53: istore          $i$a$-let-ClanCommand$player$1$clanSnapshot$1
        //    55: aload_0         /* this$0 */
        //    56: getfield        ru/elementcraft/clans/commands/ClanCommand.clanController:Lru/elementcraft/clans/controller/ClanController;
        //    59: iload           it
        //    61: iconst_0       
        //    62: anewarray       Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    65: invokeinterface ru/elementcraft/clans/controller/ClanController.getClanInformation:(I[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Lru/elementcraft/clans/model/ClanDataSnapshot;
        //    70: goto            75
        //    73: pop            
        //    74: aconst_null    
        //    75: astore          clanSnapshot
        //    77: aload_2         /* $player */
        //    78: checkcast       Lorg/bukkit/command/CommandSender;
        //    81: aload_0         /* this$0 */
        //    82: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //    85: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getPlayerInfo:()Ljava/lang/String;
        //    88: bipush          7
        //    90: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //    93: astore          5
        //    95: aload           5
        //    97: iconst_0       
        //    98: ldc_w           "clan_display_name"
        //   101: aload           clanSnapshot
        //   103: dup            
        //   104: ifnull          120
        //   107: invokevirtual   ru/elementcraft/clans/model/ClanDataSnapshot.getDisplayName:()Lnet/kyori/adventure/text/Component;
        //   110: dup            
        //   111: ifnull          120
        //   114: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   117: goto            131
        //   120: pop            
        //   121: aload_0         /* this$0 */
        //   122: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   125: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getPlayerInfoNotInClan:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   128: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   131: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   134: aastore        
        //   135: aload           5
        //   137: iconst_1       
        //   138: ldc_w           "role"
        //   141: aload_3         /* snapshot */
        //   142: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getRole:()Lru/elementcraft/clans/model/MemberRole;
        //   145: dup            
        //   146: ifnull          160
        //   149: aload_0         /* this$0 */
        //   150: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   153: invokevirtual   ru/elementcraft/clans/model/MemberRole.translate:(Lru/elementcraft/clans/configuration/MessagesConfiguration;)Lnet/kyori/adventure/text/ComponentLike;
        //   156: dup            
        //   157: ifnonnull       171
        //   160: pop            
        //   161: aload_0         /* this$0 */
        //   162: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   165: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getPlayerInfoNotInClan:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   168: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   171: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   174: aastore        
        //   175: aload           5
        //   177: iconst_2       
        //   178: ldc_w           "name"
        //   181: aload_1         /* $targetPlayer */
        //   182: invokevirtual   ru/elementcraft/commons/paper/LocalOfflinePlayer.getName:()Ljava/lang/String;
        //   185: dup            
        //   186: ifnonnull       193
        //   189: pop            
        //   190: ldc_w           "-"
        //   193: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   196: aastore        
        //   197: aload           5
        //   199: iconst_3       
        //   200: ldc_w           "total_rating"
        //   203: aload_3         /* snapshot */
        //   204: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getTotalRating:()Ljava/lang/Long;
        //   207: dup            
        //   208: ifnull          217
        //   211: invokevirtual   java/lang/Long.longValue:()J
        //   214: goto            221
        //   217: pop            
        //   218: ldc2_w          -1
        //   221: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   224: checkcast       Ljava/lang/Number;
        //   227: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Formatter.number:(Ljava/lang/String;Ljava/lang/Number;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   230: aastore        
        //   231: aload           5
        //   233: iconst_4       
        //   234: ldc_w           "kill_count"
        //   237: aload_3         /* snapshot */
        //   238: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getTotalKills:()I
        //   241: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   244: checkcast       Ljava/lang/Number;
        //   247: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Formatter.number:(Ljava/lang/String;Ljava/lang/Number;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   250: aastore        
        //   251: aload           5
        //   253: iconst_5       
        //   254: ldc_w           "death_count"
        //   257: aload_3         /* snapshot */
        //   258: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getTotalDeaths:()I
        //   261: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   264: checkcast       Ljava/lang/Number;
        //   267: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Formatter.number:(Ljava/lang/String;Ljava/lang/Number;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   270: aastore        
        //   271: aload           5
        //   273: bipush          6
        //   275: ldc_w           "clan_join_date"
        //   278: aload_3         /* snapshot */
        //   279: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getClanJoinDate:()Ljava/time/Instant;
        //   282: astore          6
        //   284: aload           6
        //   286: ifnull          359
        //   289: aload           6
        //   291: getstatic       ru/elementcraft/commons/universal/DateTimeFormatters.Companion:Lru/elementcraft/commons/universal/DateTimeFormatters$Companion;
        //   294: invokevirtual   ru/elementcraft/commons/universal/DateTimeFormatters$Companion.getDayMouthYear:()Ljava/time/format/DateTimeFormatter;
        //   297: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.format:(Ljava/time/Instant;Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;
        //   300: astore          7
        //   302: aload           7
        //   304: ifnull          359
        //   307: aload           7
        //   309: astore          9
        //   311: astore          15
        //   313: istore          14
        //   315: astore          13
        //   317: astore          12
        //   319: astore          11
        //   321: iconst_0       
        //   322: istore          $i$a$-let-ClanCommand$player$1$1
        //   324: aload           it
        //   326: invokestatic    net/kyori/adventure/text/Component.text:(Ljava/lang/String;)Lnet/kyori/adventure/text/TextComponent;
        //   329: astore          16
        //   331: aload           11
        //   333: aload           12
        //   335: aload           13
        //   337: iload           14
        //   339: aload           15
        //   341: aload           16
        //   343: nop            
        //   344: astore          8
        //   346: aload           8
        //   348: ifnull          359
        //   351: aload           8
        //   353: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   356: goto            369
        //   359: aload_0         /* this$0 */
        //   360: invokespecial   ru/elementcraft/clans/commands/ClanCommand.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   363: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getPlayerInfoNotInClan:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   366: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   369: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   372: aastore        
        //   373: aload           5
        //   375: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.sendMessage:(Lorg/bukkit/command/CommandSender;Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)V
        //   378: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   381: areturn        
        //    MethodParameters:
        //  Name           Flags      
        //  -------------  ---------
        //  this$0         SYNTHETIC
        //  $targetPlayer  SYNTHETIC
        //  $player        SYNTHETIC
        //    StackMapTable: 00 0B FF 00 49 00 05 07 00 02 07 01 A9 07 02 79 07 00 99 07 05 8E 00 01 07 02 24 41 07 00 94 FF 00 2C 00 06 07 00 02 07 01 A9 07 02 79 07 00 99 07 00 94 07 02 F0 00 06 07 00 E9 07 02 F2 07 02 F0 01 07 02 F2 07 00 04 FF 00 0A 00 06 07 00 02 07 01 A9 07 02 79 07 00 99 07 00 94 07 02 F0 00 06 07 00 E9 07 02 F2 07 02 F0 01 07 02 F2 07 02 50 FF 00 1C 00 06 07 00 02 07 01 A9 07 02 79 07 00 99 07 00 94 07 02 F0 00 06 07 00 E9 07 02 F2 07 02 F0 01 07 02 F2 07 00 04 FF 00 0A 00 06 07 00 02 07 01 A9 07 02 79 07 00 99 07 00 94 07 02 F0 00 06 07 00 E9 07 02 F2 07 02 F0 01 07 02 F2 07 02 50 FF 00 15 00 06 07 00 02 07 01 A9 07 02 79 07 00 99 07 00 94 07 02 F0 00 06 07 00 E9 07 02 F2 07 02 F0 01 07 02 F2 07 02 F2 FF 00 17 00 06 07 00 02 07 01 A9 07 02 79 07 00 99 07 00 94 07 02 F0 00 06 07 00 E9 07 02 F2 07 02 F0 01 07 02 F2 07 03 DF FF 00 03 00 06 07 00 02 07 01 A9 07 02 79 07 00 99 07 00 94 07 02 F0 00 06 07 00 E9 07 02 F2 07 02 F0 01 07 02 F2 04 FF 00 89 00 07 07 00 02 07 01 A9 07 02 79 07 00 99 07 00 94 07 02 F0 07 05 B9 00 05 07 00 E9 07 02 F2 07 02 F0 01 07 02 F2 FF 00 09 00 07 07 00 02 07 01 A9 07 02 79 07 00 99 07 00 94 07 02 F0 07 05 B9 00 06 07 00 E9 07 02 F2 07 02 F0 01 07 02 F2 07 02 50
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
    
    private static final Unit bank$lambda$39(final ClanCommand this$0, final Player $player) {
        this$0.menuService.openClanBank($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit chat$lambda$40(final ClanCommand this$0, final Player $player, final String $content) {
        this$0.clanController.sendClanChatMessage($player, $content);
        return Unit.INSTANCE;
    }
    
    private static final Unit mute$lambda$41(final ClanCommand this$0, final Player $player, final LocalOfflinePlayer $target) {
        final ClanController clanController = this$0.clanController;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        clanController.mute(uniqueId, $target.getUniqueId());
        final CommandSender commandSender = (CommandSender)$player;
        final String mutedSender = this$0.getMessages().getMutedSender();
        final TagResolver[] array = { null };
        final int n = 0;
        final String s = "player";
        String name;
        if ((name = $target.getName()) == null) {
            name = "-";
        }
        array[n] = (TagResolver)Placeholder.unparsed(s, name);
        AdventureExtensionsKt.sendMessage(commandSender, mutedSender, array);
        final Player onlinePlayer = $target.getOnlinePlayer();
        if (onlinePlayer != null) {
            AdventureExtensionsKt.sendMessage((CommandSender)onlinePlayer, this$0.getMessages().getMutedTarget(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) });
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit unmute$lambda$42(final ClanCommand this$0, final Player $player, final LocalOfflinePlayer $target) {
        this$0.clanController.unmute($player, $target);
        final CommandSender commandSender = (CommandSender)$player;
        final String unmutedSender = this$0.getMessages().getUnmutedSender();
        final TagResolver[] array = { null };
        final int n = 0;
        final String s = "player";
        String name;
        if ((name = $target.getName()) == null) {
            name = "-";
        }
        array[n] = (TagResolver)Placeholder.unparsed(s, name);
        AdventureExtensionsKt.sendMessage(commandSender, unmutedSender, array);
        final Player onlinePlayer = $target.getOnlinePlayer();
        if (onlinePlayer != null) {
            AdventureExtensionsKt.sendMessage((CommandSender)onlinePlayer, this$0.getMessages().getUnmutedTarget(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) });
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit buff$lambda$43(final ClanCommand this$0, final Player $player) {
        final ToggleClanEffectsResult result = this$0.clanController.toggleClanEffects($player);
        AdventureExtensionsKt.sendChatMiniMessage((CommandSender)$player, result.getNewState() ? this$0.getMessages().getClanEffectsEnabled() : this$0.getMessages().getClanEffectsDisabled());
        return Unit.INSTANCE;
    }
    
    private static final Unit recall$lambda$45$lambda$44(final Player $player, final Component $message, final PlayerData <unused var>, final Player anotherPlayer) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)anotherPlayer, "anotherPlayer");
        if (!Intrinsics.areEqual((Object)anotherPlayer, (Object)$player)) {
            anotherPlayer.sendMessage($message);
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit recall$lambda$45(final ClanCommand this$0, final Player $player) {
        final ClanController clanController = this$0.clanController;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final RecallResult result = clanController.recall(uniqueId);
        AdventureExtensionsKt.sendChatMiniMessage((CommandSender)$player, this$0.getMessages().getRecallSend());
        final Component message = ExtensionsKt.parseMiniMessage$default(this$0.getMessages().getRecallReceive(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) }, (MiniMessage)null, 2, (Object)null);
        this$0.clanController.forEachOnlineMember(result.getClanId(), (Function2<? super PlayerData, ? super Player, Unit>)ClanCommand::recall$lambda$45$lambda$44);
        return Unit.INSTANCE;
    }
    
    private static final Unit recall_accept$lambda$46(final ClanCommand this$0, final Player $player) {
        this$0.clanController.recallAccept($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit transfer$lambda$51$lambda$49$lambda$48$lambda$47(final ClanCommand this$0, final Player $player, final LocalOfflinePlayer $target) {
        final ClanController clanController = this$0.clanController;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        clanController.transfer(uniqueId, $target.getUniqueId());
        final String transferSend = this$0.getMessages().getTransferSend();
        final TagResolver[] array = { null };
        final int n = 0;
        final String s = "player";
        String name;
        if ((name = $target.getName()) == null) {
            name = "-";
        }
        array[n] = (TagResolver)Placeholder.unparsed(s, name);
        $player.sendMessage(ExtensionsKt.parseMiniMessage$default(transferSend, array, (MiniMessage)null, 2, (Object)null));
        final Player onlinePlayer = $target.getOnlinePlayer();
        if (onlinePlayer != null) {
            onlinePlayer.sendMessage(ExtensionsKt.parseMiniMessage$default(this$0.getMessages().getTransferReceive(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) }, (MiniMessage)null, 2, (Object)null));
        }
        return Unit.INSTANCE;
    }
    
    private static final boolean transfer$lambda$51$lambda$49$lambda$48(final ClanCommand this$0, final Player $player, final LocalOfflinePlayer $target) {
        return this$0.viewService.handleException((CommandSender)$player, (Function0<Unit>)ClanCommand::transfer$lambda$51$lambda$49$lambda$48$lambda$47);
    }
    
    private static final Unit transfer$lambda$51$lambda$49(final Player $player, final ClanCommand this$0, final LocalOfflinePlayer $target, final Boolean it) {
        $player.closeInventory();
        if (!it) {
            return Unit.INSTANCE;
        }
        ExtensionsKt.runAsync(ClanCommand::transfer$lambda$51$lambda$49$lambda$48);
        return Unit.INSTANCE;
    }
    
    private static final void transfer$lambda$51$lambda$50(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit transfer$lambda$51(final ClanCommand this$0, final Player $player, final LocalOfflinePlayer $target) {
        final MenuService menuService = this$0.menuService;
        final String confirmationTransferClan = ((MenusConfiguration)this$0.menusConfiguration.get()).getConfirmationTransferClan();
        final TagResolver[] array = { null };
        final int n = 0;
        final String s = "target";
        String name;
        if ((name = $target.getName()) == null) {
            name = "-";
        }
        array[n] = (TagResolver)Placeholder.unparsed(s, name);
        menuService.openConfirmationMenu($player, ExtensionsKt.parseMiniMessage$default(confirmationTransferClan, array, (MiniMessage)null, 2, (Object)null)).thenAcceptSync(ClanCommand::transfer$lambda$51$lambda$50);
        return Unit.INSTANCE;
    }
    
    private static final Unit admin_disband$lambda$53(final ClanCommand this$0, final String $clan, final CommandSender $sender) {
        final Iterable $this$forEach$iv = this$0.clanController.disbandClan($clan).getOldMembers();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final UUID it = (UUID)element$iv;
            final int n = 0;
            final Player player = this$0.server.getPlayer(it);
            if (player != null) {
                player.sendMessage((ComponentLike)this$0.getMessages().getClanDisbanded());
            }
        }
        AdventureExtensionsKt.sendChatMiniMessage($sender, this$0.getMessages().getAdminOperationSuccessful());
        return Unit.INSTANCE;
    }
    
    private static final Unit admin_set_faction$lambda$54(final ClanCommand this$0, final String $clan, final Faction $faction, final CommandSender $sender) {
        this$0.clanController.changeFaction($clan, $faction);
        AdventureExtensionsKt.sendChatMiniMessage($sender, this$0.getMessages().getAdminOperationSuccessful());
        return Unit.INSTANCE;
    }
    
    private static final Unit admin_set_exp$lambda$55(final ClanCommand this$0, final String $clan, final double $exp, final CommandSender $sender) {
        this$0.clanController.setExperience($clan, $exp);
        $sender.sendMessage(this$0.getMessages().getAdminOperationSuccessful());
        return Unit.INSTANCE;
    }
    
    private static final boolean admin_create_clan$lambda$56(final Integer it) {
        return it > 0;
    }
    
    private static final boolean admin_debug_roles$lambda$65$lambda$62(final MemberRole $role, final MemberPermission it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return $role.hasPermission(it);
    }
    
    private static final String admin_debug_roles$lambda$65$lambda$63(final MemberPermission it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return it.name();
    }
    
    private static final Component admin_debug_roles$lambda$65$lambda$64(final String it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return ExtensionsKt.parseMiniMessage$default("<aqua>" + it, new TagResolver[0], (MiniMessage)null, 2, (Object)null);
    }
}
