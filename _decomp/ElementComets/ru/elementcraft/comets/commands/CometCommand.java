// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.commands;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationFormat;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationFormats;
import ru.elementcraft.commons.universal.ExtensionsKt;
import java.time.temporal.ChronoUnit;
import ru.elementcraft.comets.configuration.MessagesConfiguration;
import kotlin.NoWhenBranchMatchedException;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.comets.watcher.CometWatchSession;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Server;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.comets.service.MobHideService;
import ru.elementcraft.comets.regeneration.WorldRegenerationService;
import ru.elementcraft.comets.service.CometSpawnService;
import ru.elementcraft.comets.service.CometSpawnScheduler;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.watcher.CometWatcher;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "comet")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000^
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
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
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u001a\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0001\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u001a\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0001\u0010 \u001a\u00020!H\u0007J\u0010\u0010"\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010#\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010
                                                   \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006$""" }, d2 = { "Lru/elementcraft/comets/commands/CometCommand;", "", "cometWatcher", "Lru/elementcraft/comets/watcher/CometWatcher;", "cometSpawnScheduler", "Lru/elementcraft/comets/service/CometSpawnScheduler;", "cometSpawnService", "Lru/elementcraft/comets/service/CometSpawnService;", "worldRegenerationService", "Lru/elementcraft/comets/regeneration/WorldRegenerationService;", "mobHideService", "Lru/elementcraft/comets/service/MobHideService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "server", "Lorg/bukkit/Server;", "<init>", "(Lru/elementcraft/comets/watcher/CometWatcher;Lru/elementcraft/comets/service/CometSpawnScheduler;Lru/elementcraft/comets/service/CometSpawnService;Lru/elementcraft/comets/regeneration/WorldRegenerationService;Lru/elementcraft/comets/service/MobHideService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/Server;)V", "spawn", "", "sender", "Lorg/bukkit/command/CommandSender;", "damage", "", "find", "tp", "player", "Lorg/bukkit/entity/Player;", "remove", "regenerate", "seer", "enable", "", "time", "showRemainingCometSpawnTime", "element-comets" })
public final class CometCommand
{
    @NotNull
    private final CometWatcher cometWatcher;
    @NotNull
    private final CometSpawnScheduler cometSpawnScheduler;
    @NotNull
    private final CometSpawnService cometSpawnService;
    @NotNull
    private final WorldRegenerationService worldRegenerationService;
    @NotNull
    private final MobHideService mobHideService;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Server server;
    
    @Inject
    public CometCommand(@NotNull final CometWatcher cometWatcher, @NotNull final CometSpawnScheduler cometSpawnScheduler, @NotNull final CometSpawnService cometSpawnService, @NotNull final WorldRegenerationService worldRegenerationService, @NotNull final MobHideService mobHideService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Server server) {
        Intrinsics.checkNotNullParameter((Object)cometWatcher, "cometWatcher");
        Intrinsics.checkNotNullParameter((Object)cometSpawnScheduler, "cometSpawnScheduler");
        Intrinsics.checkNotNullParameter((Object)cometSpawnService, "cometSpawnService");
        Intrinsics.checkNotNullParameter((Object)worldRegenerationService, "worldRegenerationService");
        Intrinsics.checkNotNullParameter((Object)mobHideService, "mobHideService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        this.cometWatcher = cometWatcher;
        this.cometSpawnScheduler = cometSpawnScheduler;
        this.cometSpawnService = cometSpawnService;
        this.worldRegenerationService = worldRegenerationService;
        this.mobHideService = mobHideService;
        this.configurationProvider = configurationProvider;
        this.server = server;
    }
    
    @Async
    @Execute(route = "spawn")
    @Permission({ "comets.admin" })
    public final void spawn(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        if (CometWatcher.CometState.getState() != CometWatcher.State.COMET_NOT_EXISTS) {
            AdventureExtensionsKt.sendChatMiniMessage(sender, "<red>\u041a\u043e\u043c\u0435\u0442\u0430 \u0443\u0436\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442");
            return;
        }
        AdventureExtensionsKt.sendChatMiniMessage(sender, "\u041e\u0442\u043c\u0435\u043d\u044f\u044e \u0442\u0430\u0439\u043c\u0435\u0440 \u0441\u043f\u0430\u0432\u043d\u0430");
        this.cometSpawnScheduler.reset();
        AdventureExtensionsKt.sendChatMiniMessage(sender, "\u0421\u043f\u0430\u0432\u043d\u044e \u043a\u043e\u043c\u0435\u0442\u0443");
        this.cometSpawnService.spawn();
        AdventureExtensionsKt.sendChatMiniMessage(sender, "\u0414\u0435\u043b\u043e \u0441\u0434\u0435\u043b\u0430\u043d\u043e");
    }
    
    @Execute(route = "damage")
    @Permission({ "comets.admin" })
    public final void damage(@NotNull final CommandSender sender, @Arg final int damage) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        final CometWatchSession cometWatchSession = this.cometWatcher.getCometWatchSession();
        if (cometWatchSession == null) {
            final CometCommand $this$damage_u24lambda_u240 = this;
            final int n = 0;
            AdventureExtensionsKt.sendChatMiniMessage(sender, "<red>\u041a\u043e\u043c\u0435\u0442\u0430 \u043d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442");
            return;
        }
        final CometWatchSession session = cometWatchSession;
        session.getComet().damage(damage, null);
        AdventureExtensionsKt.sendChatMiniMessage(sender, "\u0414\u0435\u043b\u043e \u0441\u0434\u0435\u043b\u0430\u043d\u043e");
    }
    
    @Execute(route = "find")
    @Permission({ "comets.admin" })
    public final void find(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        final CometWatchSession cometWatchSession = this.cometWatcher.getCometWatchSession();
        if (cometWatchSession == null) {
            final CometCommand $this$find_u24lambda_u241 = this;
            final int n = 0;
            AdventureExtensionsKt.sendChatMiniMessage(sender, "<red>\u041a\u043e\u043c\u0435\u0442\u0430 \u043d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442");
            return;
        }
        final CometWatchSession session = cometWatchSession;
        final String string = session.getComet().getCraterCenter().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, "toString(...)");
        AdventureExtensionsKt.sendChatMiniMessage(sender, string);
    }
    
    @Execute(route = "tp")
    @Permission({ "comets.admin" })
    public final void tp(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final CometWatchSession cometWatchSession = this.cometWatcher.getCometWatchSession();
        if (cometWatchSession == null) {
            final CometCommand $this$tp_u24lambda_u242 = this;
            final int n = 0;
            AdventureExtensionsKt.sendChatMiniMessage((CommandSender)player, "<red>\u041a\u043e\u043c\u0435\u0442\u0430 \u043d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442");
            return;
        }
        final CometWatchSession session = cometWatchSession;
        player.teleport(session.getComet().getCraterCenter().clone().add(0.0, 20.0, 0.0));
        AdventureExtensionsKt.sendChatMiniMessage((CommandSender)player, "\u0414\u0435\u043b\u043e \u0441\u0434\u0435\u043b\u0430\u043d\u043e");
    }
    
    @Async
    @Execute(route = "remove")
    @Permission({ "comets.admin" })
    public final void remove(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        if (CometWatcher.CometState.getState() == CometWatcher.State.COMET_NOT_EXISTS) {
            AdventureExtensionsKt.sendChatMiniMessage(sender, "<red>\u041a\u043e\u043c\u0435\u0442\u0430 \u043d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442");
            return;
        }
        this.cometWatcher.destroyComet();
        AdventureExtensionsKt.sendChatMiniMessage(sender, "\u0414\u0435\u043b\u043e \u0441\u0434\u0435\u043b\u0430\u043d\u043e");
    }
    
    @Async
    @Execute(route = "regenerate")
    @Permission({ "comets.admin" })
    public final void regenerate(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        this.worldRegenerationService.regenerateForcefully();
        AdventureExtensionsKt.sendChatMiniMessage(sender, "\u0414\u0435\u043b\u043e \u0441\u0434\u0435\u043b\u0430\u043d\u043e");
    }
    
    @Execute(route = "seer")
    @Permission({ "comets.admin" })
    public final void seer(@NotNull final Player player, @Arg final boolean enable) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        if (enable) {
            this.mobHideService.addSeer(player);
            AdventureExtensionsKt.sendChatMiniMessage((CommandSender)player, "<yellow>\u0422\u0435\u043f\u0435\u0440\u044c \u0442\u044b \u0432\u0438\u0434\u0438\u0448\u044c \u0441\u043a\u0440\u044b\u0442\u044b\u0445 \u0441\u0443\u0449\u043d\u043e\u0441\u0442\u0435\u0439.");
        }
        else {
            this.mobHideService.removeSeer(player);
            AdventureExtensionsKt.sendChatMiniMessage((CommandSender)player, "<yellow>\u0422\u0435\u043f\u0435\u0440\u044c \u0442\u044b \u043d\u0435 \u0432\u0438\u0434\u0438\u0448\u044c \u0441\u043a\u0440\u044b\u0442\u044b\u0445 \u0441\u0443\u0449\u043d\u043e\u0441\u0442\u0435\u0439.");
        }
    }
    
    @Async
    @Execute(route = "time")
    @Permission({ "elementcomets.time" })
    public final void time(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        final MessagesConfiguration messages = ((Configuration)this.configurationProvider.get()).getMessages();
        switch (WhenMappings.$EnumSwitchMapping$0[CometWatcher.CometState.getState().ordinal()]) {
            case 1: {
                sender.sendMessage((ComponentLike)messages.getCometIsSpawning());
                break;
            }
            case 2: {
                sender.sendMessage((ComponentLike)messages.getCometAlreadySpawned());
                break;
            }
            case 3: {
                this.showRemainingCometSpawnTime(sender);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
    
    private final void showRemainingCometSpawnTime(final CommandSender sender) {
        final MessagesConfiguration messages = ((Configuration)this.configurationProvider.get()).getMessages();
        final Duration remainingTime2 = this.cometSpawnScheduler.remainingTime();
        if (remainingTime2 == null) {
            final CometCommand $this$showRemainingCometSpawnTime_u24lambda_u243 = this;
            final int n = 0;
            sender.sendMessage((ComponentLike)messages.getCometIsSpawning());
            return;
        }
        final Duration remainingTime = remainingTime2;
        final ComponentLike componentLike = (ComponentLike)messages.getTimeUntilNextSpawn();
        final String s = "%duration%";
        final Duration plus = remainingTime.plus(this.cometSpawnScheduler.getEstimatedScanTime());
        Intrinsics.checkNotNullExpressionValue((Object)plus, "plus(...)");
        final Duration truncate$default = ExtensionsKt.truncate$default(plus, ChronoUnit.SECONDS, false, 2, (Object)null);
        final DurationFormat mediumLengthRussian = DurationFormats.mediumLengthRussian();
        Intrinsics.checkNotNullExpressionValue((Object)mediumLengthRussian, "mediumLengthRussian(...)");
        sender.sendMessage(AdventureExtensionsKt.replace(componentLike, s, ExtensionsKt.format(truncate$default, mediumLengthRussian)));
    }
}
