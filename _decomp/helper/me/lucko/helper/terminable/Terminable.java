// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.terminable;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

@FunctionalInterface
public interface Terminable extends AutoCloseable
{
    public static final Terminable EMPTY = () -> {};
    
    void close() throws Exception;
    
    default boolean isClosed() {
        return false;
    }
    
    @Nullable
    default Exception closeSilently() {
        try {
            this.close();
            return null;
        }
        catch (final Exception e) {
            return e;
        }
    }
    
    default void closeAndReportException() {
        try {
            this.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    default void bindWith(@Nonnull final TerminableConsumer consumer) {
        consumer.bind(this);
    }
}
