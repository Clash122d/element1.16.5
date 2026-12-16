// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotMock;

@DoNotMock("Create an AbstractIdleService")
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public interface Service
{
    @CanIgnoreReturnValue
    Service startAsync();
    
    boolean isRunning();
    
    State state();
    
    @CanIgnoreReturnValue
    Service stopAsync();
    
    void awaitRunning();
    
    default void awaitRunning(final Duration timeout) throws TimeoutException {
        this.awaitRunning(Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    void awaitRunning(final long timeout, final TimeUnit unit) throws TimeoutException;
    
    void awaitTerminated();
    
    default void awaitTerminated(final Duration timeout) throws TimeoutException {
        this.awaitTerminated(Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    void awaitTerminated(final long timeout, final TimeUnit unit) throws TimeoutException;
    
    Throwable failureCause();
    
    void addListener(final Listener listener, final Executor executor);
    
    public enum State
    {
        NEW, 
        STARTING, 
        RUNNING, 
        STOPPING, 
        TERMINATED, 
        FAILED;
    }
    
    public abstract static class Listener
    {
        public void starting() {
        }
        
        public void running() {
        }
        
        public void stopping(final State from) {
        }
        
        public void terminated(final State from) {
        }
        
        public void failed(final State from, final Throwable failure) {
        }
    }
}
