// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.logger;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0016¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/EmptyLogger;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Logger;", "()V", "display", "", "level", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Level;", "msg", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/MESSAGE;", "koin-core" })
public final class EmptyLogger extends Logger
{
    public EmptyLogger() {
        super(Level.NONE);
    }
    
    @Override
    public void display(@NotNull final Level level, @NotNull final String msg) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
