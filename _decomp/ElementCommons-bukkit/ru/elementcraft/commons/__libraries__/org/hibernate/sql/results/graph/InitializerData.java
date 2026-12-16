// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;

public abstract class InitializerData
{
    protected final RowProcessingState rowProcessingState;
    protected Initializer.State state;
    protected Object instance;
    
    public InitializerData(final RowProcessingState rowProcessingState) {
        this.state = Initializer.State.UNINITIALIZED;
        this.rowProcessingState = rowProcessingState;
    }
    
    public InitializerData(final InitializerData original) {
        this.state = Initializer.State.UNINITIALIZED;
        Objects.requireNonNull(original);
        this.rowProcessingState = original.rowProcessingState;
        this.state = original.state;
        this.instance = original.instance;
    }
    
    public RowProcessingState getRowProcessingState() {
        return this.rowProcessingState;
    }
    
    public Initializer.State getState() {
        return this.state;
    }
    
    public void setState(final Initializer.State state) {
        this.state = state;
    }
    
    public Object getInstance() {
        return this.instance;
    }
    
    public void setInstance(final Object instance) {
        this.instance = instance;
    }
}
