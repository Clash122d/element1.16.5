// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IntegralDataTypeHolder;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.function.Supplier;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class PooledLoThreadLocalOptimizer extends AbstractOptimizer
{
    private static final CoreMessageLogger LOG;
    private final ThreadLocal<GenerationState> singleTenantState;
    private final ThreadLocal<Map<String, GenerationState>> multiTenantStates;
    
    public PooledLoThreadLocalOptimizer(final Class<?> returnClass, final int incrementSize) {
        super(returnClass, incrementSize);
        this.singleTenantState = ThreadLocal.withInitial(() -> new GenerationState());
        this.multiTenantStates = ThreadLocal.withInitial((Supplier<? extends Map<String, GenerationState>>)HashMap::new);
        if (incrementSize < 1) {
            throw new HibernateException("increment size cannot be less than 1");
        }
        PooledLoThreadLocalOptimizer.LOG.creatingPooledLoOptimizer(incrementSize, returnClass.getName());
    }
    
    @Override
    public Serializable generate(final AccessCallback callback) {
        return this.locateGenerationState(callback.getTenantIdentifier()).generate(callback, this.incrementSize);
    }
    
    private GenerationState locateGenerationState(final String tenantIdentifier) {
        if (tenantIdentifier == null) {
            return this.singleTenantState.get();
        }
        final Map<String, GenerationState> states = this.multiTenantStates.get();
        GenerationState state = states.get(tenantIdentifier);
        if (state == null) {
            state = new GenerationState();
            states.put(tenantIdentifier, state);
        }
        return state;
    }
    
    private GenerationState noTenantGenerationState() {
        final GenerationState noTenantState = this.locateGenerationState(null);
        if (noTenantState == null) {
            throw new IllegalStateException("Could not locate previous generation state for no-tenant");
        }
        return noTenantState;
    }
    
    @Override
    public IntegralDataTypeHolder getLastSourceValue() {
        return this.noTenantGenerationState().lastSourceValue;
    }
    
    @Override
    public boolean applyIncrementSizeToSourceValues() {
        return true;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, PooledLoOptimizer.class.getName());
    }
    
    private static class GenerationState
    {
        private IntegralDataTypeHolder lastSourceValue;
        private IntegralDataTypeHolder value;
        private IntegralDataTypeHolder upperLimitValue;
        
        private Serializable generate(final AccessCallback callback, final int incrementSize) {
            if (this.value == null || !this.value.lt(this.upperLimitValue)) {
                this.lastSourceValue = callback.getNextValue();
                this.upperLimitValue = this.lastSourceValue.copy().add(incrementSize);
                this.value = this.lastSourceValue.copy();
                while (this.value.lt(1L)) {
                    this.value.increment();
                }
            }
            return this.value.makeValueThenIncrement();
        }
    }
}
