// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.terminable.composite;

import java.util.Iterator;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.TerminableConsumer;
import me.lucko.helper.terminable.Terminable;

public interface CompositeTerminable extends Terminable, TerminableConsumer
{
    @Nonnull
    default CompositeTerminable create() {
        return new AbstractCompositeTerminable();
    }
    
    @Nonnull
    default CompositeTerminable createWeak() {
        return new AbstractWeakCompositeTerminable();
    }
    
    void close() throws CompositeClosingException;
    
    @Nullable
    default CompositeClosingException closeSilently() {
        try {
            this.close();
            return null;
        }
        catch (final CompositeClosingException e) {
            return e;
        }
    }
    
    default void closeAndReportException() {
        try {
            this.close();
        }
        catch (final CompositeClosingException e) {
            e.printAllStackTraces();
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    CompositeTerminable with(final AutoCloseable p0);
    
    default CompositeTerminable withAll(final AutoCloseable... autoCloseables) {
        for (final AutoCloseable autoCloseable : autoCloseables) {
            if (autoCloseable != null) {
                this.bind(autoCloseable);
            }
        }
        return this;
    }
    
    default CompositeTerminable withAll(final Iterable<? extends AutoCloseable> autoCloseables) {
        for (final AutoCloseable autoCloseable : autoCloseables) {
            if (autoCloseable == null) {
                continue;
            }
            this.bind(autoCloseable);
        }
        return this;
    }
    
    @Nonnull
    default <T extends AutoCloseable> T bind(@Nonnull final T terminable) {
        this.with(terminable);
        return terminable;
    }
    
    void cleanup();
}
