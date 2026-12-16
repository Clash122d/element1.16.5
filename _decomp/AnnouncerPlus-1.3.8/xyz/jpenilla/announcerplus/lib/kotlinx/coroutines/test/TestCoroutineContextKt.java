// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.test;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.ReplaceWith;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a+\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¨\u0006\u0007" }, d2 = { "withTestContext", "", "testContext", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/test/TestCoroutineContext;", "testBody", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class TestCoroutineContextKt
{
    @Deprecated(message = "This API has been deprecated to integrate with Structured Concurrency.", replaceWith = @ReplaceWith(imports = { "xyz.jpenilla.announcerplus.lib.kotlin.coroutines.test" }, expression = "testContext.runBlockingTest(testBody)"), level = DeprecationLevel.WARNING)
    @java.lang.Deprecated
    public static final void withTestContext(@NotNull final TestCoroutineContext testContext, @NotNull final Function1<? super TestCoroutineContext, Unit> testBody) {
        final TestCoroutineContext $this$with = testContext;
        final int n = 0;
        testBody.invoke($this$with);
        final Iterable $this$all$iv = $this$with.getExceptions();
        final int $i$f$all = 0;
        boolean b = false;
        Label_0108: {
            if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                b = true;
            }
            else {
                for (final Object element$iv : $this$all$iv) {
                    final Throwable it = (Throwable)element$iv;
                    final int n2 = 0;
                    if (!(it instanceof CancellationException)) {
                        b = false;
                        break Label_0108;
                    }
                }
                b = true;
            }
        }
        if (!b) {
            throw new AssertionError((Object)("Coroutine encountered unhandled exceptions:\n" + $this$with.getExceptions()));
        }
    }
}
