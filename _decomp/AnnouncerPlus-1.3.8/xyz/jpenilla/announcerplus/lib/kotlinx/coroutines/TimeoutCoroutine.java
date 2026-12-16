// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ScopeCoroutine;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0002 \u0000*\u0002H\u00012\b\u0012\u0004\u0012\u0002H\u00020\u00032\u00060\u0004j\u0002`\u0005B\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0002\u0010\nJ\r\u0010\u000b\u001a\u00020\fH\u0010¢\u0006\u0002\b\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCoroutine;", "U", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine;", "Ljava/lang/Runnable;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Runnable;", "time", "", "uCont", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "(JLkotlin/coroutines/Continuation;)V", "nameString", "", "nameString$kotlinx_coroutines_core", "run", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class TimeoutCoroutine<U, T extends U> extends ScopeCoroutine<T> implements Runnable
{
    @JvmField
    public final long time;
    
    @Override
    public void run() {
        this.cancelCoroutine(TimeoutKt.TimeoutCancellationException(this.time, this));
    }
    
    @NotNull
    @Override
    public String nameString$kotlinx_coroutines_core() {
        return super.nameString$kotlinx_coroutines_core() + "(timeMillis=" + this.time + ')';
    }
    
    public TimeoutCoroutine(final long time, @NotNull final Continuation<? super U> uCont) {
        super(uCont.getContext(), uCont);
        this.time = time;
    }
}
