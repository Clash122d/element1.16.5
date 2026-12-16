// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.logger;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u000bj\u0002`\fJ\u001c\u0010\r\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010\n\u001a\u00060\u000bj\u0002`\fH&J\u0012\u0010\u000e\u001a\u00020\t2\n\u0010\n\u001a\u00060\u000bj\u0002`\fJ\u0012\u0010\u000f\u001a\u00020\t2\n\u0010\n\u001a\u00060\u000bj\u0002`\fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003J\u001c\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014J\u0016\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bJ\u0012\u0010\u0015\u001a\u00020\t2\n\u0010\n\u001a\u00060\u000bj\u0002`\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0016" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Logger;", "", "level", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Level;", "(Lorg/koin/core/logger/Level;)V", "getLevel", "()Lorg/koin/core/logger/Level;", "setLevel", "debug", "", "msg", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/MESSAGE;", "display", "error", "info", "isAt", "", "lvl", "log", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "warn", "koin-core" })
public abstract class Logger
{
    @NotNull
    private Level level;
    
    public Logger(@NotNull final Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
    }
    
    @NotNull
    public final Level getLevel() {
        return this.level;
    }
    
    public final void setLevel(@NotNull final Level <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.level = <set-?>;
    }
    
    public abstract void display(@NotNull final Level p0, @NotNull final String p1);
    
    public final void debug(@NotNull final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.log(Level.DEBUG, msg);
    }
    
    public final void info(@NotNull final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.log(Level.INFO, msg);
    }
    
    public final void warn(@NotNull final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.log(Level.WARNING, msg);
    }
    
    public final void error(@NotNull final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.log(Level.ERROR, msg);
    }
    
    public final boolean isAt(@NotNull final Level lvl) {
        Intrinsics.checkNotNullParameter(lvl, "lvl");
        return this.level.compareTo((Level)lvl) <= 0;
    }
    
    public final void log(@NotNull final Level lvl, @NotNull final String msg) {
        Intrinsics.checkNotNullParameter(lvl, "lvl");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.isAt(lvl)) {
            this.display(lvl, msg);
        }
    }
    
    public final void log(@NotNull final Level lvl, @NotNull final Function0<String> msg) {
        Intrinsics.checkNotNullParameter(lvl, "lvl");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.isAt(lvl)) {
            this.display(lvl, msg.invoke());
        }
    }
    
    public Logger() {
        this(null, 1, null);
    }
}
