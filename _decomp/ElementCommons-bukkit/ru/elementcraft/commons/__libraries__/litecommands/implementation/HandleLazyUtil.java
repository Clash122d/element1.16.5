// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation;

import ru.elementcraft.commons.__libraries__.panda_std.Lazy;
import ru.elementcraft.commons.__libraries__.litecommands.handle.LiteException;
import java.util.function.Function;
import java.util.function.Supplier;

final class HandleLazyUtil
{
    private HandleLazyUtil() {
    }
    
    static <R> Lazy<R> handle(final Supplier<R> supplier, final Function<LiteException, R> handler) {
        return new Lazy<R>(() -> {
            try {
                return supplier.get();
            }
            catch (final LiteException liteException) {
                return handler.apply(liteException);
            }
        });
    }
}
