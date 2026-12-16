// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0007\u001a>\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b¨\u0006\n" }, d2 = { "Channel", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Channel;", "E", "capacity", "", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "onUndeliveredElement", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ChannelKt
{
    @NotNull
    public static final <E> Channel<E> Channel(final int capacity, @NotNull final BufferOverflow onBufferOverflow, @Nullable final Function1<? super E, Unit> onUndeliveredElement) {
        return switch (capacity) {
            case 0 -> (onBufferOverflow == BufferOverflow.SUSPEND) ? new RendezvousChannel<E>(onUndeliveredElement) : ((AbstractChannel)new ArrayChannel<E>(1, onBufferOverflow, onUndeliveredElement));
            case -1 -> {
                if (onBufferOverflow != BufferOverflow.SUSPEND) {
                    final int n = 0;
                    throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
                }
                yield new ConflatedChannel<E>(onUndeliveredElement);
            }
            case Integer.MAX_VALUE -> new LinkedListChannel<E>(onUndeliveredElement);
            case -2 -> new ArrayChannel<E>((onBufferOverflow == BufferOverflow.SUSPEND) ? Channel.Factory.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core() : 1, onBufferOverflow, onUndeliveredElement);
            default -> (capacity == 1 && onBufferOverflow == BufferOverflow.DROP_OLDEST) ? new ConflatedChannel<E>(onUndeliveredElement) : ((AbstractChannel)new ArrayChannel<E>(capacity, onBufferOverflow, onUndeliveredElement));
        };
    }
}
