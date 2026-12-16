// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.DispatchedContinuation;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\bH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\t" }, d2 = { "classSimpleName", "", "", "getClassSimpleName", "(Ljava/lang/Object;)Ljava/lang/String;", "hexAddress", "getHexAddress", "toDebugString", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class DebugStringsKt
{
    @NotNull
    public static final String getHexAddress(@NotNull final Object $this$hexAddress) {
        return Integer.toHexString(System.identityHashCode($this$hexAddress));
    }
    
    @NotNull
    public static final String toDebugString(@NotNull final Continuation<?> $this$toDebugString) {
        String string;
        if ($this$toDebugString instanceof DispatchedContinuation) {
            string = $this$toDebugString.toString();
        }
        else {
            Object o;
            try {
                final Result.Companion companion = Result.Companion;
                final Continuation $this$runCatching = $this$toDebugString;
                final int n = 0;
                o = Result.constructor-impl(new StringBuilder().append($this$runCatching).append('@').append(getHexAddress($this$runCatching)).toString());
            }
            catch (final Throwable exception) {
                final Result.Companion companion2 = Result.Companion;
                o = Result.constructor-impl(ResultKt.createFailure(exception));
            }
            final Object arg0 = o;
            final Throwable exceptionOrNull-impl = Result.exceptionOrNull-impl(arg0);
            Object string2;
            if (exceptionOrNull-impl == null) {
                string2 = arg0;
            }
            else {
                final Throwable it = exceptionOrNull-impl;
                final int n2 = 0;
                string2 = $this$toDebugString.getClass().getName() + '@' + getHexAddress($this$toDebugString);
            }
            string = (String)string2;
        }
        return string;
    }
    
    @NotNull
    public static final String getClassSimpleName(@NotNull final Object $this$classSimpleName) {
        return $this$classSimpleName.getClass().getSimpleName();
    }
}
