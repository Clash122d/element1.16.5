// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.controller;

import java.util.UUID;
import ru.elementcraft.clans.model.PlayerKill;
import java.time.Instant;
import kotlin.Unit;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import ru.elementcraft.clans.model.event.PlayerHandleDeathEvent;
import org.bukkit.plugin.Plugin;
import me.lucko.helper.event.functional.single.SingleSubscriptionBuilder;
import java.util.function.Predicate;
import me.realized.duels.api.event.match.MatchEndEvent;
import ru.elementcraft.commons.paper.ExtensionsKt;
import me.lucko.helper.event.filter.EventFilters;
import me.lucko.helper.Events;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.PlayerDeathEvent;
import me.lucko.helper.terminable.TerminableConsumer;
import me.realized.duels.api.Duels;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import me.lucko.helper.terminable.module.TerminableModule;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001b\u0010\b\u001a\u00020	8BX\u0082\u0084\u0002¢\u0006\f
                                                   \u0004\b\f\u0010\r\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/clans/controller/KillsAndDeathsListener;", "Lme/lucko/helper/terminable/module/TerminableModule;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "server", "Lorg/bukkit/Server;", "<init>", "(Lru/elementcraft/clans/controller/ClanController;Lorg/bukkit/Server;)V", "duelsApi", "Lme/realized/duels/api/Duels;", "getDuelsApi", "()Lme/realized/duels/api/Duels;", "duelsApi$delegate", "Lkotlin/Lazy;", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "element-clans" })
public final class KillsAndDeathsListener implements TerminableModule
{
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final Server server;
    @NotNull
    private final Lazy duelsApi$delegate;
    
    @Inject
    public KillsAndDeathsListener(@NotNull final ClanController clanController, @NotNull final Server server) {
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        this.clanController = clanController;
        this.server = server;
        this.duelsApi$delegate = LazyKt.lazy(KillsAndDeathsListener::duelsApi_delegate$lambda$0);
    }
    
    private final Duels getDuelsApi() {
        return (Duels)this.duelsApi$delegate.getValue();
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        final SingleSubscriptionBuilder filter = Events.subscribe((Class)PlayerDeathEvent.class, EventPriority.MONITOR).filter(EventFilters.ignoreCancelled()).filter(KillsAndDeathsListener::setup$lambda$1);
        Intrinsics.checkNotNullExpressionValue((Object)filter, "filter(...)");
        ExtensionsKt.handlerAsync(filter, KillsAndDeathsListener::setup$lambda$3).bindWith(consumer);
        final SingleSubscriptionBuilder filter2 = Events.subscribe((Class)MatchEndEvent.class).filter((Predicate)KillsAndDeathsListener::setup$lambda$4);
        Intrinsics.checkNotNullExpressionValue((Object)filter2, "filter(...)");
        ExtensionsKt.handlerAsync(filter2, KillsAndDeathsListener::setup$lambda$5).bindWith(consumer);
    }
    
    private static final Duels duelsApi_delegate$lambda$0(final KillsAndDeathsListener this$0) {
        final Plugin plugin = this$0.server.getPluginManager().getPlugin("Duels");
        Intrinsics.checkNotNull((Object)plugin, "null cannot be cast to non-null type me.realized.duels.api.Duels");
        return (Duels)plugin;
    }
    
    private static final boolean setup$lambda$1(final KillsAndDeathsListener this$0, final PlayerDeathEvent it) {
        if (!this$0.getDuelsApi().getArenaManager().isInMatch(it.getEntity())) {
            return false;
        }
        final Player entity = it.getEntity();
        Intrinsics.checkNotNullExpressionValue((Object)entity, "getEntity(...)");
        final PlayerHandleDeathEvent playerHandleDeathEvent = new PlayerHandleDeathEvent(entity);
        this$0.server.getPluginManager().callEvent((Event)playerHandleDeathEvent);
        return !playerHandleDeathEvent.isCancelled();
    }
    
    private static final Unit setup$lambda$3(final KillsAndDeathsListener this$0, final PlayerDeathEvent it) {
        final Player entity = it.getEntity();
        Intrinsics.checkNotNullExpressionValue((Object)entity, "getEntity(...)");
        final Player victim = entity;
        final Player killer2 = victim.getKiller();
        if (killer2 == null) {
            final KillsAndDeathsListener $this$setup_u24lambda_u243_u24lambda_u242 = this$0;
            final int n = 0;
            final ClanController clanController = $this$setup_u24lambda_u243_u24lambda_u242.clanController;
            final UUID uniqueId = victim.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            clanController.handleDeath(uniqueId);
            return Unit.INSTANCE;
        }
        final Player killer = killer2;
        final ClanController clanController2 = this$0.clanController;
        final UUID uniqueId2 = killer.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
        final UUID uniqueId3 = victim.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId3, "getUniqueId(...)");
        final Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
        clanController2.handlePlayerKill(new PlayerKill(uniqueId2, uniqueId3, now, PlayerKill.Type.GENERAL));
        return Unit.INSTANCE;
    }
    
    private static final boolean setup$lambda$4(final MatchEndEvent it) {
        return it.getReason() == MatchEndEvent.Reason.OPPONENT_DEFEAT;
    }
    
    private static final Unit setup$lambda$5(final KillsAndDeathsListener this$0, final MatchEndEvent it) {
        final UUID winner2 = it.getWinner();
        if (winner2 == null) {
            return Unit.INSTANCE;
        }
        final UUID winner = winner2;
        final UUID loser2 = it.getLoser();
        if (loser2 == null) {
            return Unit.INSTANCE;
        }
        final UUID loser = loser2;
        final ClanController clanController = this$0.clanController;
        final UUID killerUuid = winner;
        final UUID victimUuid = loser;
        final Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
        clanController.handlePlayerKill(new PlayerKill(killerUuid, victimUuid, now, PlayerKill.Type.DUEL));
        return Unit.INSTANCE;
    }
}
