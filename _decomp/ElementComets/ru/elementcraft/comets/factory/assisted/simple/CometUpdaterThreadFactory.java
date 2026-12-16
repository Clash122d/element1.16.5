// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.factory.assisted.simple;

import ru.elementcraft.comets.watcher.thread.CometUpdaterThread;
import ru.elementcraft.comets.watcher.handler.CometDamageHandler;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.watcher.CometWatchSession;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001c
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006\b\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/comets/factory/assisted/simple/CometUpdaterThreadFactory;", "", "create", "Lru/elementcraft/comets/watcher/thread/CometUpdaterThread;", "cometWatchSession", "Lru/elementcraft/comets/watcher/CometWatchSession;", "cometDamageHandler", "Lru/elementcraft/comets/watcher/handler/CometDamageHandler;", "element-comets" })
public interface CometUpdaterThreadFactory
{
    @NotNull
    CometUpdaterThread create(@NotNull final CometWatchSession cometWatchSession, @NotNull final CometDamageHandler cometDamageHandler);
}
