// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.jdk7;

import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.InlineMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u00060\u0001j\u0002`\u00022\u000e\b\u0004\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0087\b\u00f8\u0001\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0001\u001aH\u0010\t\u001a\u0002H\n\"\n\b\u0000\u0010\u000b*\u0004\u0018\u00010\u0001\"\u0004\b\u0001\u0010\n*\u0002H\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u0002H\n0\rH\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\u000e*\u001a\b\u0007\u0010\u0000\"\u00020\u00012\u00020\u0001B\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012" }, d2 = { "AutoCloseable", "Ljava/lang/AutoCloseable;", "Lxyz/jpenilla/announcerplus/lib/kotlin/AutoCloseable;", "closeAction", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "", "closeFinally", "cause", "", "use", "R", "T", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "(Ljava/lang/AutoCloseable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlin/SinceKotlin;", "version", "2.0", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib-jdk7" }, pn = "xyz.jpenilla.announcerplus.lib.kotlin")
@JvmName(name = "AutoCloseableKt")
public final class AutoCloseableKt
{
    @SinceKotlin(version = "2.0")
    @InlineOnly
    private static final AutoCloseable AutoCloseable(final Function0<Unit> closeAction) {
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        return (AutoCloseable)new AutoCloseableKt$AutoCloseable.AutoCloseableKt$AutoCloseable$1((Function0)closeAction);
    }
    
    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final <T extends AutoCloseable, R> R use(final T $this$use, final Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Throwable exception = null;
        try {
            return (R)block.invoke($this$use);
        }
        catch (final Throwable e) {
            exception = e;
            throw e;
        }
        finally {
            InlineMarker.finallyStart(1);
            closeFinally($this$use, exception);
            InlineMarker.finallyEnd(1);
        }
    }
    
    @SinceKotlin(version = "1.2")
    @PublishedApi
    public static final void closeFinally(@Nullable final AutoCloseable $this$closeFinally, @Nullable final Throwable cause) {
        if ($this$closeFinally != null) {
            if (cause == null) {
                $this$closeFinally.close();
            }
            else {
                try {
                    $this$closeFinally.close();
                }
                catch (final Throwable closeException) {
                    ExceptionsKt__ExceptionsKt.addSuppressed(cause, closeException);
                }
            }
        }
    }
}
