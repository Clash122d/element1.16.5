// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.service;

import ru.elementcraft.commons.paper.location.UnmodifiableLocation;
import org.bukkit.Location;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.watcher.CometWatcher;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020	R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006
                                                   """ }, d2 = { "Lru/elementcraft/comets/service/CometSpawnService;", "", "cometWatcher", "Lru/elementcraft/comets/watcher/CometWatcher;", "cometLocationFindService", "Lru/elementcraft/comets/service/CometLocationFindService;", "<init>", "(Lru/elementcraft/comets/watcher/CometWatcher;Lru/elementcraft/comets/service/CometLocationFindService;)V", "spawn", "", "element-comets" })
public final class CometSpawnService
{
    @NotNull
    private final CometWatcher cometWatcher;
    @NotNull
    private final CometLocationFindService cometLocationFindService;
    
    @Inject
    public CometSpawnService(@NotNull final CometWatcher cometWatcher, @NotNull final CometLocationFindService cometLocationFindService) {
        Intrinsics.checkNotNullParameter((Object)cometWatcher, "cometWatcher");
        Intrinsics.checkNotNullParameter((Object)cometLocationFindService, "cometLocationFindService");
        this.cometWatcher = cometWatcher;
        this.cometLocationFindService = cometLocationFindService;
    }
    
    public final void spawn() {
        this.cometWatcher.spawnComet((Location)UnmodifiableLocation.Companion.of(this.cometLocationFindService.findLocation()));
    }
}
