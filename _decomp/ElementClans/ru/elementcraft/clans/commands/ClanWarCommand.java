// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.commands;

import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.clans.model.result.RejectQueryResult;
import ru.elementcraft.clans.model.result.SendQueryResult;
import java.util.UUID;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.argument.option.Opt;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.clans.view.MenuService;
import org.bukkit.Server;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.clans.controller.ClanWarController;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.view.ViewService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "clanwar", aliases = { "cw" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000Z
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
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
                                                   \u0002\b	
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010	\u001a\b\u0012\u0004\u0012\u00020
                                                   0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u000e\b\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0007J\u001a\u0010 \u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020"H\u0007J\u001a\u0010#\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020"H\u0007J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010&\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010'\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010	\u001a\b\u0012\u0004\u0012\u00020
                                                   0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0013\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006(""" }, d2 = { "Lru/elementcraft/clans/commands/ClanWarCommand;", "", "viewService", "Lru/elementcraft/clans/view/ViewService;", "clanWarController", "Lru/elementcraft/clans/controller/ClanWarController;", "messagesConfiguration", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "menusConfiguration", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "server", "Lorg/bukkit/Server;", "menuService", "Lru/elementcraft/clans/view/MenuService;", "<init>", "(Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/clans/controller/ClanWarController;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/Server;Lru/elementcraft/clans/view/MenuService;)V", "messages", "getMessages", "()Lru/elementcraft/clans/configuration/MessagesConfiguration;", "config", "getConfig", "()Lru/elementcraft/clans/configuration/Configuration;", "root", "", "player", "Lorg/bukkit/entity/Player;", "clan", "Lru/elementcraft/commons/__libraries__/panda_std/Option;", "", "accept", "clanId", "", "reject", "join", "ready", "unready", "spec", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanWarCommand.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanWarCommand.kt
                        ru/elementcraft/clans/commands/ClanWarCommand
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,112:1
                        1863#2,2:113
                        *S KotlinDebug
                        *F
                        + 1 ClanWarCommand.kt
                        ru/elementcraft/clans/commands/ClanWarCommand
                        *L
                        69#1:113,2
                        *E
                        """ })
public final class ClanWarCommand
{
    @NotNull
    private final ViewService viewService;
    @NotNull
    private final ClanWarController clanWarController;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messagesConfiguration;
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menusConfiguration;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Server server;
    @NotNull
    private final MenuService menuService;
    
    @Inject
    public ClanWarCommand(@NotNull final ViewService viewService, @NotNull final ClanWarController clanWarController, @NotNull final ConfigurationProvider<MessagesConfiguration> messagesConfiguration, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Server server, @NotNull final MenuService menuService) {
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)clanWarController, "clanWarController");
        Intrinsics.checkNotNullParameter((Object)messagesConfiguration, "messagesConfiguration");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        this.viewService = viewService;
        this.clanWarController = clanWarController;
        this.messagesConfiguration = messagesConfiguration;
        this.menusConfiguration = menusConfiguration;
        this.configurationProvider = configurationProvider;
        this.server = server;
        this.menuService = menuService;
    }
    
    private final MessagesConfiguration getMessages() {
        return (MessagesConfiguration)this.messagesConfiguration.get();
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @Async
    @Execute
    public final void root(@NotNull final Player player, @Opt @NotNull final Option<String> clan) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)clan, "clan");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanWarCommand::root$lambda$0);
    }
    
    @Async
    @Execute(route = "accept")
    public final void accept(@NotNull final Player player, @Arg final int clanId) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanWarCommand::accept$lambda$1);
    }
    
    @Async
    @Execute(route = "reject")
    public final void reject(@NotNull final Player player, @Arg final int clanId) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanWarCommand::reject$lambda$3);
    }
    
    @Async
    @Execute(route = "join")
    public final void join(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanWarCommand::join$lambda$4);
    }
    
    @Async
    @Execute(route = "ready")
    public final void ready(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanWarCommand::ready$lambda$5);
    }
    
    @Async
    @Execute(route = "unready")
    public final void unready(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanWarCommand::unready$lambda$6);
    }
    
    @Async
    @Execute(route = "spec")
    public final void spec(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.viewService.handleException((CommandSender)player, (Function0<Unit>)ClanWarCommand::spec$lambda$7);
    }
    
    private static final Unit root$lambda$0(final Option $clan, final ClanWarCommand this$0, final Player $player) {
        if ($clan.isEmpty()) {
            this$0.menuService.openClanWarMenu($player);
            return Unit.INSTANCE;
        }
        final ClanWarController clanWarController = this$0.clanWarController;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final Object value = $clan.get();
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        final SendQueryResult result = clanWarController.sendQuery(uniqueId, (String)value);
        AdventureExtensionsKt.sendMessage((CommandSender)$player, this$0.getMessages().getWarQuerySent(), new TagResolver[] { (TagResolver)Placeholder.component("name", (ComponentLike)result.getTargetClanDisplayName()) });
        return Unit.INSTANCE;
    }
    
    private static final Unit accept$lambda$1(final ClanWarCommand this$0, final Player $player, final int $clanId) {
        final ClanWarController clanWarController = this$0.clanWarController;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        clanWarController.acceptQuery(uniqueId, $clanId);
        return Unit.INSTANCE;
    }
    
    private static final Unit reject$lambda$3(final ClanWarCommand this$0, final Player $player, final int $clanId) {
        final ClanWarController clanWarController = this$0.clanWarController;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final RejectQueryResult result = clanWarController.rejectQuery(uniqueId, $clanId);
        final Collection onlinePlayers = this$0.server.getOnlinePlayers();
        Intrinsics.checkNotNullExpressionValue((Object)onlinePlayers, "getOnlinePlayers(...)");
        final Iterable $this$forEach$iv = onlinePlayers;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Player onlinePlayer = (Player)element$iv;
            final int n = 0;
            Intrinsics.checkNotNull((Object)onlinePlayer);
            AdventureExtensionsKt.sendMessage((CommandSender)onlinePlayer, this$0.getMessages().getWarQueryRejected(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()), (TagResolver)Placeholder.component("name", (ComponentLike)result.getCallerClanDisplayName()), (TagResolver)Placeholder.component("sender_clan", (ComponentLike)result.getTargetClanDisplayName()) });
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit join$lambda$4(final ClanWarCommand this$0, final Player $player) {
        this$0.clanWarController.join($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit ready$lambda$5(final ClanWarCommand this$0, final Player $player) {
        this$0.clanWarController.markReady($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit unready$lambda$6(final ClanWarCommand this$0, final Player $player) {
        this$0.clanWarController.markUnready($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit spec$lambda$7(final ClanWarCommand this$0, final Player $player) {
        this$0.clanWarController.toggleSpectating($player);
        return Unit.INSTANCE;
    }
}
