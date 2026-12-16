// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.factory.assisted.simple;

import ru.elementcraft.comets.watcher.handler.CometLiquidProtectionHandler;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.comet.Comet;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0016
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006\u0006\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/comets/factory/assisted/simple/CometLiquidProtectionHandlerFactory;", "", "create", "Lru/elementcraft/comets/watcher/handler/CometLiquidProtectionHandler;", "comet", "Lru/elementcraft/comets/comet/Comet;", "element-comets" })
public interface CometLiquidProtectionHandlerFactory
{
    @NotNull
    CometLiquidProtectionHandler create(@NotNull final Comet comet);
}
