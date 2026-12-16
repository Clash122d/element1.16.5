// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.logger;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.io.PrintStream;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010\n\u001a\u00060\u000bj\u0002`\fH\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/PrintLogger;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Logger;", "level", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Level;", "(Lorg/koin/core/logger/Level;)V", "printer", "Ljava/io/PrintStream;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "display", "", "msg", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/MESSAGE;", "koin-core" })
public final class PrintLogger extends Logger
{
    private final PrintStream printer;
    
    public PrintLogger(@NotNull final Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        super(level);
        this.printer = ((level.compareTo((Level)Level.WARNING) >= 0) ? System.err : System.out);
    }
    
    @Override
    public void display(@NotNull final Level level, @NotNull final String msg) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.printer.println(new StringBuilder().append('[').append(level).append("] [Koin] ").append(msg).toString());
    }
    
    public PrintLogger() {
        this(null, 1, null);
    }
}
