// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0013\u0010\u001b\u001a\u00020\u00188F@\u0006¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueue;", "", "E", "", "singleConsumer", "<init>", "(Z)V", "element", "addLast", "(Ljava/lang/Object;)Z", "", "close", "()V", "isClosed", "()Z", "R", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "transform", "", "map", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "removeFirstOrNull", "()Ljava/lang/Object;", "isEmpty", "", "getSize", "()I", "size", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public class LockFreeTaskQueue<E>
{
    private volatile Object _cur;
    private static final AtomicReferenceFieldUpdater _cur$FU;
    
    public final boolean isEmpty() {
        return ((LockFreeTaskQueueCore)this._cur).isEmpty();
    }
    
    public final int getSize() {
        return ((LockFreeTaskQueueCore)this._cur).getSize();
    }
    
    public final void close() {
        final LockFreeTaskQueue $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final LockFreeTaskQueueCore cur = (LockFreeTaskQueueCore)$this$loop$iv._cur;
            final int n = 0;
            if (cur.close()) {
                break;
            }
            LockFreeTaskQueue._cur$FU.compareAndSet(this, cur, cur.next());
        }
    }
    
    public final boolean addLast(@NotNull final E element) {
        final LockFreeTaskQueue $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final LockFreeTaskQueueCore cur = (LockFreeTaskQueueCore)$this$loop$iv._cur;
            final int n = 0;
            switch (cur.addLast(element)) {
                case 0: {
                    return true;
                }
                case 2: {
                    return false;
                }
                case 1: {
                    LockFreeTaskQueue._cur$FU.compareAndSet(this, cur, cur.next());
                    continue;
                }
            }
        }
    }
    
    @Nullable
    public final E removeFirstOrNull() {
        final LockFreeTaskQueue $this$loop$iv = this;
        final int $i$f$loop = 0;
        Object result;
        while (true) {
            final LockFreeTaskQueueCore cur = (LockFreeTaskQueueCore)$this$loop$iv._cur;
            final int n = 0;
            result = cur.removeFirstOrNull();
            if (result != LockFreeTaskQueueCore.REMOVE_FROZEN) {
                break;
            }
            LockFreeTaskQueue._cur$FU.compareAndSet(this, cur, cur.next());
        }
        return (E)result;
    }
    
    @NotNull
    public final <R> List<R> map(@NotNull final Function1<? super E, ? extends R> transform) {
        return ((LockFreeTaskQueueCore)this._cur).map(transform);
    }
    
    public final boolean isClosed() {
        return ((LockFreeTaskQueueCore)this._cur).isClosed();
    }
    
    public LockFreeTaskQueue(final boolean singleConsumer) {
        this._cur = new LockFreeTaskQueueCore(8, singleConsumer);
    }
    
    static {
        _cur$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueue.class, Object.class, "_cur");
    }
}
