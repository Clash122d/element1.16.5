// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.terminable.composite;

import me.lucko.helper.terminable.Terminable;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.lang.ref.WeakReference;
import java.util.Deque;

public class AbstractWeakCompositeTerminable implements CompositeTerminable
{
    private final Deque<WeakReference<AutoCloseable>> closeables;
    
    protected AbstractWeakCompositeTerminable() {
        this.closeables = new ConcurrentLinkedDeque<WeakReference<AutoCloseable>>();
    }
    
    @Override
    public CompositeTerminable with(final AutoCloseable autoCloseable) {
        Objects.requireNonNull(autoCloseable, "autoCloseable");
        this.closeables.push(new WeakReference<AutoCloseable>(autoCloseable));
        return this;
    }
    
    @Override
    public void close() throws CompositeClosingException {
        final List<Exception> caught = new ArrayList<Exception>();
        WeakReference<AutoCloseable> ref;
        while ((ref = this.closeables.poll()) != null) {
            final AutoCloseable ac = ref.get();
            if (ac == null) {
                continue;
            }
            try {
                ac.close();
            }
            catch (final Exception e) {
                caught.add(e);
            }
        }
        if (!caught.isEmpty()) {
            throw new CompositeClosingException(caught);
        }
    }
    
    @Override
    public void cleanup() {
        this.closeables.removeIf(ref -> {
            final AutoCloseable ac = (AutoCloseable)ref.get();
            return ac == null || (ac instanceof Terminable && ((Terminable)ac).isClosed());
        });
    }
}
