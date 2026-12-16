// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.view;

import kotlin.jvm.functions.Function1;
import me.lucko.helper.scheduler.builder.TaskBuilder;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import me.lucko.helper.Schedulers;
import kotlin.Unit;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import me.lucko.helper.Events;
import org.bukkit.event.player.PlayerJoinEvent;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.controller.ClanController;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import me.lucko.helper.terminable.module.TerminableModule;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006
                                                   """ }, d2 = { "Lru/elementcraft/clans/view/BroadcastMessageDemonstrator;", "Lme/lucko/helper/terminable/module/TerminableModule;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "<init>", "(Lru/elementcraft/clans/controller/ClanController;)V", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        BroadcastMessageDemonstrator.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 BroadcastMessageDemonstrator.kt
                        ru/elementcraft/clans/view/BroadcastMessageDemonstrator
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,26:1
                        1#2:27
                        *E
                        """ })
public final class BroadcastMessageDemonstrator implements TerminableModule
{
    @NotNull
    private final ClanController clanController;
    
    @Inject
    public BroadcastMessageDemonstrator(@NotNull final ClanController clanController) {
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        this.clanController = clanController;
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        Events.subscribe((Class)PlayerJoinEvent.class).handler(BroadcastMessageDemonstrator::setup$lambda$3).bindWith(consumer);
    }
    
    private static final void setup$lambda$2$lambda$1(final BroadcastMessageDemonstrator this$0, final PlayerJoinEvent $event) {
        final ClanController clanController = this$0.clanController;
        final Player player = $event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
        final Component fetchBroadcastMessage = clanController.fetchBroadcastMessageFor(player);
        if (fetchBroadcastMessage != null) {
            final Component it = fetchBroadcastMessage;
            final int n = 0;
            $event.getPlayer().sendMessage(it);
        }
    }
    
    private static final Unit setup$lambda$2(final BroadcastMessageDemonstrator this$0, final PlayerJoinEvent event) {
        final TaskBuilder.ThreadContextual async = Schedulers.builder().async();
        final Duration.Companion companion = Duration.Companion;
        async.after(ExtensionsKt.toTicks-LRDsOJo(DurationKt.toDuration(2, DurationUnit.SECONDS))).run(BroadcastMessageDemonstrator::setup$lambda$2$lambda$1);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$3(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
}
