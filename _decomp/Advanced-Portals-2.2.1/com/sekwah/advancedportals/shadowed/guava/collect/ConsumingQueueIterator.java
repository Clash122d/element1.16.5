// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.Queue;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
final class ConsumingQueueIterator<T> extends AbstractIterator<T>
{
    private final Queue<T> queue;
    
    ConsumingQueueIterator(final Queue<T> queue) {
        this.queue = Preconditions.checkNotNull(queue);
    }
    
    @CheckForNull
    @Override
    protected T computeNext() {
        if (this.queue.isEmpty()) {
            return this.endOfData();
        }
        return this.queue.remove();
    }
}
