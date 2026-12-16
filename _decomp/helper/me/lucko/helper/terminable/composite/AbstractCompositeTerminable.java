// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.terminable.composite;

import me.lucko.helper.terminable.Terminable;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.Deque;

public class AbstractCompositeTerminable implements CompositeTerminable
{
    private final Deque<AutoCloseable> closeables;
    
    protected AbstractCompositeTerminable() {
        this.closeables = new ConcurrentLinkedDeque<AutoCloseable>();
    }
    
    @Override
    public CompositeTerminable with(final AutoCloseable autoCloseable) {
        Objects.requireNonNull(autoCloseable, "autoCloseable");
        this.closeables.push(autoCloseable);
        return this;
    }
    
    @Override
    public void close() throws CompositeClosingException {
        final List<Exception> caught = new ArrayList<Exception>();
        AutoCloseable ac;
        while ((ac = this.closeables.poll()) != null) {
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
        this.closeables.removeIf(ac -> {
            if (!(ac instanceof Terminable)) {
                return false;
            }
            else {
                if (ac instanceof CompositeTerminable) {
                    ((CompositeTerminable)ac).cleanup();
                }
                return ((Terminable)ac).isClosed();
            }
        });
    }
}
