// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.controller;

import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.ComponentLike;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.clans.configuration.type.ChatInputConfiguration;
import me.lucko.helper.Schedulers;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import me.lucko.helper.Events;
import org.bukkit.event.EventPriority;
import com.destroystokyo.paper.event.player.PlayerJumpEvent;
import kotlin.jvm.internal.Intrinsics;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000L
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB	\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020	2\u0006\u0010
                                                   \u001a\u00020\u000bH\u0016J0\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00140\u0013J\u0016\u0010\u0015\u001a\u00020	2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0014J\u0010\u0010\u0017\u001a\u00020	2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0007R\u00020\u00000\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001b""" }, d2 = { "Lru/elementcraft/clans/controller/TextInputService;", "Lme/lucko/helper/terminable/module/TerminableModule;", "<init>", "()V", "sessions", "Ljava/util/concurrent/ConcurrentHashMap;", "Lorg/bukkit/entity/Player;", "Lru/elementcraft/clans/controller/TextInputService$InputSession;", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "requestInput", "Ljava/util/concurrent/CompletableFuture;", "", "player", "config", "Lru/elementcraft/clans/configuration/type/ChatInputConfiguration;", "filter", "Lkotlin/Function1;", "", "cancelInput", "throwException", "handleChat", "event", "Lorg/bukkit/event/player/AsyncPlayerChatEvent;", "InputSession", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        TextInputService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 TextInputService.kt
                        ru/elementcraft/clans/controller/TextInputService
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 3 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        *L
                        1#1,116:1
                        1#2:117
                        216#3,2:118
                        *S KotlinDebug
                        *F
                        + 1 TextInputService.kt
                        ru/elementcraft/clans/controller/TextInputService
                        *L
                        44#1:118,2
                        *E
                        """ })
public final class TextInputService implements TerminableModule
{
    @NotNull
    private final ConcurrentHashMap<Player, InputSession> sessions;
    
    @Inject
    public TextInputService() {
        this.sessions = new ConcurrentHashMap<Player, InputSession>();
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        Events.subscribe((Class)PlayerJumpEvent.class, EventPriority.LOWEST).handler(TextInputService::setup$lambda$1).bindWith(consumer);
        Events.subscribe((Class)PlayerQuitEvent.class).handler(TextInputService::setup$lambda$3).bindWith(consumer);
        Events.subscribe((Class)PlayerTeleportEvent.class, EventPriority.MONITOR).handler(TextInputService::setup$lambda$5).bindWith(consumer);
        Events.subscribe((Class)AsyncPlayerChatEvent.class, EventPriority.LOWEST).handler(TextInputService::setup$lambda$7).bindWith(consumer);
        Schedulers.builder().async().every(20L).run(TextInputService::setup$lambda$9).bindWith(consumer);
    }
    
    @NotNull
    public final CompletableFuture<String> requestInput(@NotNull final Player player, @NotNull final ChatInputConfiguration config, @NotNull final Function1<? super String, Boolean> filter) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)config, "config");
        Intrinsics.checkNotNullParameter((Object)filter, "filter");
        final InputSession session = new InputSession(player, config, filter);
        final int n = 0;
        final InputSession inputSession = this.sessions.put(player, session);
        if (inputSession != null) {
            inputSession.stop(true, true);
        }
        session.start();
        return session.getFuture();
    }
    
    public final void cancelInput(@NotNull final Player player, final boolean throwException) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final InputSession inputSession = this.sessions.remove(player);
        if (inputSession != null) {
            final InputSession it = inputSession;
            final int n = 0;
            it.stop(true, throwException);
        }
    }
    
    private final void handleChat(final AsyncPlayerChatEvent event) {
        final InputSession inputSession = this.sessions.get(event.getPlayer());
        if (inputSession != null) {
            final InputSession session = inputSession;
            final int n = 0;
            event.setCancelled(true);
            session.handleChat(event);
        }
    }
    
    private static final Unit setup$lambda$0(final TextInputService this$0, final PlayerJumpEvent it) {
        final Player player = it.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
        this$0.cancelInput(player, false);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$1(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$2(final TextInputService this$0, final PlayerQuitEvent it) {
        final Player player = it.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
        this$0.cancelInput(player, false);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$3(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$4(final TextInputService this$0, final PlayerTeleportEvent it) {
        final Player player = it.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
        this$0.cancelInput(player, true);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$5(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$6(final TextInputService this$0, final AsyncPlayerChatEvent it) {
        Intrinsics.checkNotNull((Object)it);
        this$0.handleChat(it);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$7(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final void setup$lambda$9(final TextInputService this$0) {
        final Map $this$forEach$iv = this$0.sessions;
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final InputSession session = (InputSession)entry.getValue();
            session.tick();
        }
    }
    
    public static final /* synthetic */ ConcurrentHashMap access$getSessions$p(final TextInputService $this) {
        return $this.sessions;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000>
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u000e
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007¢\u0006\u0004\b
                                                       \u0010\u000bJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020	2\u0006\u0010\u0018\u001a\u00020	R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019""" }, d2 = { "Lru/elementcraft/clans/controller/TextInputService$InputSession;", "", "player", "Lorg/bukkit/entity/Player;", "config", "Lru/elementcraft/clans/configuration/type/ChatInputConfiguration;", "filter", "Lkotlin/Function1;", "", "", "<init>", "(Lru/elementcraft/clans/controller/TextInputService;Lorg/bukkit/entity/Player;Lru/elementcraft/clans/configuration/type/ChatInputConfiguration;Lkotlin/jvm/functions/Function1;)V", "future", "Ljava/util/concurrent/CompletableFuture;", "getFuture", "()Ljava/util/concurrent/CompletableFuture;", "start", "", "tick", "handleChat", "event", "Lorg/bukkit/event/player/AsyncPlayerChatEvent;", "stop", "cancel", "throwException", "element-clans" })
    private final class InputSession
    {
        @NotNull
        private final Player player;
        @NotNull
        private final ChatInputConfiguration config;
        @NotNull
        private final Function1<String, Boolean> filter;
        @NotNull
        private final CompletableFuture<String> future;
        
        public InputSession(@NotNull final Player player, @NotNull final ChatInputConfiguration config, final Function1<? super String, Boolean> filter) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)filter, "filter");
            this.player = player;
            this.config = config;
            this.filter = (Function1<String, Boolean>)filter;
            this.future = new CompletableFuture<String>();
        }
        
        @NotNull
        public final CompletableFuture<String> getFuture() {
            return this.future;
        }
        
        public final void start() {
            this.player.sendMessage((ComponentLike)this.config.getChatMessage());
            this.player.showTitle(this.config.getTitle().createTitle(new TagResolver[0]));
            this.tick();
        }
        
        public final void tick() {
        }
        
        public final void handleChat(@NotNull final AsyncPlayerChatEvent event) {
            Intrinsics.checkNotNullParameter((Object)event, "event");
            final String message2 = event.getMessage();
            Intrinsics.checkNotNullExpressionValue((Object)message2, "getMessage(...)");
            final String message = message2;
            if (this.filter.invoke((Object)message)) {
                TextInputService.access$getSessions$p(TextInputService.this).remove(this.player);
                this.future.complete(message);
                this.stop(false, false);
            }
        }
        
        public final void stop(final boolean cancel, final boolean throwException) {
            this.player.clearTitle();
            if (cancel) {
                this.player.sendMessage((ComponentLike)this.config.getCancelChatMessage());
                if (throwException) {
                    this.future.completeExceptionally(new IllegalStateException("Do not reopen menu"));
                }
                else {
                    this.future.cancel(false);
                }
            }
        }
    }
}
