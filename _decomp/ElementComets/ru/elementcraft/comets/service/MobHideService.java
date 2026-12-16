// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.service;

import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import ru.elementcraft.comets.watcher.handler.CometDamageHandler;
import ru.elementcraft.comets.watcher.CometWatchSession;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketListener;
import java.util.HashSet;
import com.comphenix.protocol.ProtocolLibrary;
import kotlin.jvm.internal.Intrinsics;
import java.util.UUID;
import java.util.Set;
import com.comphenix.protocol.ProtocolManager;
import ru.elementcraft.comets.watcher.CometWatcher;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000>
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010#
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0015""" }, d2 = { "Lru/elementcraft/comets/service/MobHideService;", "", "plugin", "Lorg/bukkit/plugin/Plugin;", "cometWatcher", "Lru/elementcraft/comets/watcher/CometWatcher;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lru/elementcraft/comets/watcher/CometWatcher;)V", "protocolManager", "Lcom/comphenix/protocol/ProtocolManager;", "seers", "", "Ljava/util/UUID;", "isSeer", "", "uniqueId", "player", "Lorg/bukkit/entity/Player;", "addSeer", "", "removeSeer", "element-comets" })
public final class MobHideService
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final CometWatcher cometWatcher;
    @NotNull
    private final ProtocolManager protocolManager;
    @NotNull
    private final Set<UUID> seers;
    
    @Inject
    public MobHideService(@NotNull final Plugin plugin, @NotNull final CometWatcher cometWatcher) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)cometWatcher, "cometWatcher");
        this.plugin = plugin;
        this.cometWatcher = cometWatcher;
        final ProtocolManager protocolManager = ProtocolLibrary.getProtocolManager();
        Intrinsics.checkNotNullExpressionValue((Object)protocolManager, "getProtocolManager(...)");
        this.protocolManager = protocolManager;
        this.seers = new HashSet<UUID>();
        this.protocolManager.addPacketListener((PacketListener)new PacketAdapter(this.plugin, ListenerPriority.HIGH, new PacketType[] { PacketType.Play.Server.SPAWN_ENTITY, PacketType.Play.Server.SPAWN_ENTITY_LIVING }) {
            final /* synthetic */ MobHideService this$0;
            
            public void onPacketSending(final PacketEvent event) {
                Intrinsics.checkNotNullParameter((Object)event, "event");
                final UUID uniqueId2 = event.getPlayer().getUniqueId();
                Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
                final UUID uniqueId = uniqueId2;
                if (this.this$0.isSeer(uniqueId)) {
                    return;
                }
                final UUID uuid = (UUID)event.getPacket().getUUIDs().read(0);
                final CometWatchSession cometWatchSession = MobHideService.access$getCometWatcher$p(this.this$0).getCometWatchSession();
                CometDamageHandler.Stage currentStage = null;
                Label_0078: {
                    if (cometWatchSession != null) {
                        final CometDamageHandler cometDamageHandler = cometWatchSession.getCometDamageHandler();
                        if (cometDamageHandler != null) {
                            currentStage = cometDamageHandler.getCurrentStage();
                            break Label_0078;
                        }
                    }
                    currentStage = null;
                }
                final CometDamageHandler.Stage stage2;
                final CometDamageHandler.Stage stage = stage2 = currentStage;
                boolean b;
                if (stage2 != null) {
                    Intrinsics.checkNotNull((Object)uuid);
                    b = stage2.isMobHandler(uuid);
                }
                else {
                    b = false;
                }
                if (b) {
                    event.setCancelled(true);
                }
            }
        });
    }
    
    public final boolean isSeer(@NotNull final UUID uniqueId) {
        Intrinsics.checkNotNullParameter((Object)uniqueId, "uniqueId");
        return this.seers.contains(uniqueId);
    }
    
    public final boolean isSeer(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final UUID uniqueId2 = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
        final UUID uniqueId = uniqueId2;
        return this.isSeer(uniqueId);
    }
    
    public final void addSeer(@NotNull final UUID uniqueId) {
        Intrinsics.checkNotNullParameter((Object)uniqueId, "uniqueId");
        this.seers.add(uniqueId);
    }
    
    public final void addSeer(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final UUID uniqueId2 = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
        final UUID uniqueId = uniqueId2;
        this.addSeer(uniqueId);
    }
    
    public final void removeSeer(@NotNull final UUID uniqueId) {
        Intrinsics.checkNotNullParameter((Object)uniqueId, "uniqueId");
        this.seers.remove(uniqueId);
    }
    
    public final void removeSeer(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final UUID uniqueId2 = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
        final UUID uniqueId = uniqueId2;
        this.removeSeer(uniqueId);
    }
    
    public static final /* synthetic */ CometWatcher access$getCometWatcher$p(final MobHideService $this) {
        return $this.cometWatcher;
    }
}
