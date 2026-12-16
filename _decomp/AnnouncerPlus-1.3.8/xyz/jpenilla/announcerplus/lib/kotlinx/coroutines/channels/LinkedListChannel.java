// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicDesc;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B'\u0012 \u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0011J!\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0014¢\u0006\u0002\u0010\u0015R\u0014\u0010\b\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\n¨\u0006\u0016" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/LinkedListChannel;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel;", "onUndeliveredElement", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OnUndeliveredElement;", "(Lkotlin/jvm/functions/Function1;)V", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "offerInternal", "", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public class LinkedListChannel<E> extends AbstractChannel<E>
{
    @Override
    protected final boolean isBufferAlwaysEmpty() {
        return true;
    }
    
    @Override
    protected final boolean isBufferEmpty() {
        return true;
    }
    
    @Override
    protected final boolean isBufferAlwaysFull() {
        return false;
    }
    
    @Override
    protected final boolean isBufferFull() {
        return false;
    }
    
    @NotNull
    @Override
    protected Object offerInternal(final E element) {
        while (true) {
            final Object result = super.offerInternal(element);
            if (result == AbstractChannelKt.OFFER_SUCCESS) {
                return AbstractChannelKt.OFFER_SUCCESS;
            }
            if (result == AbstractChannelKt.OFFER_FAILED) {
                final ReceiveOrClosed sendResult = this.sendBuffered(element);
                if (sendResult == null) {
                    return AbstractChannelKt.OFFER_SUCCESS;
                }
                if (sendResult instanceof Closed) {
                    return sendResult;
                }
                continue;
            }
            else {
                if (result instanceof Closed) {
                    return result;
                }
                throw new IllegalStateException(("Invalid offerInternal result " + result).toString());
            }
        }
    }
    
    @NotNull
    @Override
    protected Object offerSelectInternal(final E element, @NotNull final SelectInstance<?> select) {
        while (true) {
            Object o;
            if (this.getHasReceiveOrClosed()) {
                o = super.offerSelectInternal(element, select);
            }
            else if ((o = select.performAtomicTrySelect(this.describeSendBuffered(element))) == null) {
                o = AbstractChannelKt.OFFER_SUCCESS;
            }
            final Object result = o;
            if (result == SelectKt.getALREADY_SELECTED()) {
                return SelectKt.getALREADY_SELECTED();
            }
            if (result == AbstractChannelKt.OFFER_SUCCESS) {
                return AbstractChannelKt.OFFER_SUCCESS;
            }
            if (result == AbstractChannelKt.OFFER_FAILED) {
                continue;
            }
            if (result == AtomicKt.RETRY_ATOMIC) {
                continue;
            }
            if (result instanceof Closed) {
                return result;
            }
            throw new IllegalStateException(("Invalid result " + result).toString());
        }
    }
    
    public LinkedListChannel(@Nullable final Function1<? super E, Unit> onUndeliveredElement) {
        super(onUndeliveredElement);
    }
}
