// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.coroutines.cancellation;

import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0000\u001a\u00060\u0001j\u0002`\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0087\b\u001a\u0017\u0010\u0000\u001a\u00060\u0001j\u0002`\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0087\b*\u001a\b\u0007\u0010\u0000\"\u00020\u00012\u00020\u0001B\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t¨\u0006\n" }, d2 = { "CancellationException", "Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/cancellation/CancellationException;", "message", "", "cause", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/SinceKotlin;", "version", "1.4", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nCancellationException.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellationException.kt\nkotlin/coroutines/cancellation/CancellationExceptionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n" })
public final class CancellationExceptionKt
{
    @InlineOnly
    @SinceKotlin(version = "1.4")
    private static final CancellationException CancellationException(final String message, final Throwable cause) {
        final CancellationException it = new CancellationException(message);
        final int n = 0;
        it.initCause(cause);
        return it;
    }
    
    @InlineOnly
    @SinceKotlin(version = "1.4")
    private static final CancellationException CancellationException(final Throwable cause) {
        final CancellationException it = new CancellationException((cause != null) ? cause.toString() : null);
        final int n = 0;
        it.initCause(cause);
        return it;
    }
}
