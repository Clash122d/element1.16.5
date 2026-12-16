// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.concurrent.atomic.AtomicReference;

public abstract class AbstractCircuitBreaker<T> implements CircuitBreaker<T>
{
    public static final String PROPERTY_NAME = "open";
    protected final AtomicReference<State> state;
    private final PropertyChangeSupport changeSupport;
    
    protected static boolean isOpen(final State state) {
        return state == State.OPEN;
    }
    
    public AbstractCircuitBreaker() {
        this.state = new AtomicReference<State>(State.CLOSED);
        this.changeSupport = new PropertyChangeSupport(this);
    }
    
    public void addChangeListener(final PropertyChangeListener listener) {
        this.changeSupport.addPropertyChangeListener(listener);
    }
    
    protected void changeState(final State newState) {
        if (this.state.compareAndSet(newState.oppositeState(), newState)) {
            this.changeSupport.firePropertyChange("open", !isOpen(newState), isOpen(newState));
        }
    }
    
    @Override
    public abstract boolean checkState();
    
    @Override
    public void close() {
        this.changeState(State.CLOSED);
    }
    
    @Override
    public abstract boolean incrementAndCheckState(final T p0);
    
    @Override
    public boolean isClosed() {
        return !this.isOpen();
    }
    
    @Override
    public boolean isOpen() {
        return isOpen(this.state.get());
    }
    
    @Override
    public void open() {
        this.changeState(State.OPEN);
    }
    
    public void removeChangeListener(final PropertyChangeListener listener) {
        this.changeSupport.removePropertyChangeListener(listener);
    }
    
    protected enum State
    {
        CLOSED {
            @Override
            public State oppositeState() {
                return AbstractCircuitBreaker$State$1.OPEN;
            }
        }, 
        OPEN {
            @Override
            public State oppositeState() {
                return AbstractCircuitBreaker$State$2.CLOSED;
            }
        };
        
        public abstract State oppositeState();
    }
}
