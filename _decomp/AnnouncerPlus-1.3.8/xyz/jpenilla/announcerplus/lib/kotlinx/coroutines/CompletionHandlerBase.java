// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u00012#\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002j\u0002`\bB\u0005¢\u0006\u0002\u0010\tJ\u0013\u0010\n\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H¦\u0002¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandlerBase;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "cause", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandler;", "()V", "invoke", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class CompletionHandlerBase extends LockFreeLinkedListNode implements Function1<Throwable, Unit>
{
    public abstract void invoke(@Nullable final Throwable p0);
}
