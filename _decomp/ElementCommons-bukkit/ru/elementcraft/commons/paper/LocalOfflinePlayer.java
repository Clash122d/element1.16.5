// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper;

import kotlin.text.Charsets;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.OfflinePlayer;
import kotlin.jvm.functions.Function0;
import kotlin.Lazy;
import org.bukkit.entity.Player;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0012\u0018\u00002\u00020\u0001B7\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010	\u0012\b\u0010
                                                   \u001a\u0004\u0018\u00010	¢\u0006\u0004\b\u000b\u0010\fB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020	¢\u0006\u0004\b\u000b\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010
                                                   \u001a\u0004\u0018\u00010	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R!\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\u0012
                                                   \u0004\b\u0019\u0010\u001a\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u001b\u001a\u0004\u0018\u00010	8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u001d\u0010"\u001a\u0004\u0018\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f
                                                   \u0004\b%\u0010\u001a\u001a\u0004\b#\u0010$¨\u0006&""" }, d2 = { "Lru/elementcraft/commons/paper/LocalOfflinePlayer;", "", "server", "Lorg/bukkit/Server;", "_nickname", "", "_uuid", "Ljava/util/UUID;", "_onlinePlayer", "Lorg/bukkit/entity/Player;", "_offlinePlayer", "<init>", "(Lorg/bukkit/Server;Ljava/lang/String;Ljava/util/UUID;Lorg/bukkit/entity/Player;Lorg/bukkit/entity/Player;)V", "nickname", "(Lorg/bukkit/Server;Ljava/lang/String;)V", "uuid", "(Lorg/bukkit/Server;Ljava/util/UUID;)V", "player", "(Lorg/bukkit/entity/Player;)V", "offlinePlayer", "Lorg/bukkit/OfflinePlayer;", "getOfflinePlayer$annotations", "()V", "getOfflinePlayer", "()Lorg/bukkit/OfflinePlayer;", "offlinePlayer$delegate", "Lkotlin/Lazy;", "onlinePlayer", "getOnlinePlayer", "()Lorg/bukkit/entity/Player;", "getUuid", "()Ljava/util/UUID;", "uniqueId", "getUniqueId", "name", "getName", "()Ljava/lang/String;", "name$delegate", "paper" })
public final class LocalOfflinePlayer
{
    @NotNull
    private final Server server;
    @Nullable
    private final String _nickname;
    @NotNull
    private final UUID _uuid;
    @Nullable
    private final Player _onlinePlayer;
    @Nullable
    private final Player _offlinePlayer;
    @NotNull
    private final Lazy offlinePlayer$delegate;
    @NotNull
    private final Lazy name$delegate;
    
    private LocalOfflinePlayer(final Server server, final String _nickname, final UUID _uuid, final Player _onlinePlayer, final Player _offlinePlayer) {
        this.server = server;
        this._nickname = _nickname;
        this._uuid = _uuid;
        this._onlinePlayer = _onlinePlayer;
        this._offlinePlayer = _offlinePlayer;
        this.offlinePlayer$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)LocalOfflinePlayer::offlinePlayer_delegate$lambda$0);
        this.name$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)LocalOfflinePlayer::name_delegate$lambda$1);
    }
    
    @NotNull
    public final OfflinePlayer getOfflinePlayer() {
        return this.offlinePlayer$delegate.getValue();
    }
    
    @Nullable
    public final Player getOnlinePlayer() {
        Player player;
        if ((player = this._onlinePlayer) == null) {
            player = this.server.getPlayer(this._uuid);
        }
        return player;
    }
    
    @NotNull
    public final UUID getUuid() {
        return this._uuid;
    }
    
    @NotNull
    public final UUID getUniqueId() {
        return this.getUuid();
    }
    
    @Nullable
    public final String getName() {
        return this.name$delegate.getValue();
    }
    
    public LocalOfflinePlayer(@NotNull final Server server, @NotNull final String nickname) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        final byte[] bytes = ("OfflinePlayer:" + nickname).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        final UUID nameUUIDFromBytes = UUID.nameUUIDFromBytes(bytes);
        Intrinsics.checkNotNullExpressionValue(nameUUIDFromBytes, "nameUUIDFromBytes(...)");
        this(server, nickname, nameUUIDFromBytes, null, null);
    }
    
    public LocalOfflinePlayer(@NotNull final Server server, @NotNull final UUID uuid) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this(server, null, uuid, null, null);
    }
    
    public LocalOfflinePlayer(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter(player, "player");
        final Server server = player.getServer();
        Intrinsics.checkNotNullExpressionValue(server, "getServer(...)");
        final String name = player.getName();
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue(uniqueId, "getUniqueId(...)");
        this(server, name, uniqueId, player, player);
    }
    
    private static final OfflinePlayer offlinePlayer_delegate$lambda$0(final LocalOfflinePlayer this$0) {
        final Player offlinePlayer = this$0._offlinePlayer;
        final OfflinePlayer object = (OfflinePlayer)((offlinePlayer != null) ? offlinePlayer : this$0.server.getOfflinePlayer(this$0._uuid));
        Intrinsics.checkNotNull(object);
        return object;
    }
    
    private static final String name_delegate$lambda$1(final LocalOfflinePlayer this$0) {
        String s;
        if ((s = this$0._nickname) == null) {
            s = this$0.getOfflinePlayer().getName();
        }
        return s;
    }
}
