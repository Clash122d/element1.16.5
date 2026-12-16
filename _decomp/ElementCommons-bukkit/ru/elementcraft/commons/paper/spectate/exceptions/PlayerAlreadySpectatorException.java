// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.spectate.exceptions;

import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.spectate.SpectateService;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001c
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\f¨\u0006""" }, d2 = { "Lru/elementcraft/commons/paper/spectate/exceptions/PlayerAlreadySpectatorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "player", "Lorg/bukkit/entity/Player;", "spectateOwner", "Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;", "<init>", "(Lorg/bukkit/entity/Player;Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;)V", "getPlayer", "()Lorg/bukkit/entity/Player;", "getSpectateOwner", "()Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;", "paper" })
public final class PlayerAlreadySpectatorException extends Exception
{
    @NotNull
    private final Player player;
    @NotNull
    private final SpectateService.SpectateOwner spectateOwner;
    
    public PlayerAlreadySpectatorException(@NotNull final Player player, @NotNull final SpectateService.SpectateOwner spectateOwner) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(spectateOwner, "spectateOwner");
        this.player = player;
        this.spectateOwner = spectateOwner;
    }
    
    @NotNull
    public final Player getPlayer() {
        return this.player;
    }
    
    @NotNull
    public final SpectateService.SpectateOwner getSpectateOwner() {
        return this.spectateOwner;
    }
}
