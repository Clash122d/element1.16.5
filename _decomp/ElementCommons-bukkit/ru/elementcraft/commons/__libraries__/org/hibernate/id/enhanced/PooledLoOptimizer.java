// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IntegralDataTypeHolder;
import java.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class PooledLoOptimizer extends AbstractOptimizer
{
    private static final CoreMessageLogger LOG;
    private final Lock lock;
    private GenerationState noTenantState;
    private Map<String, GenerationState> tenantSpecificState;
    
    public PooledLoOptimizer(final Class<?> returnClass, final int incrementSize) {
        super(returnClass, incrementSize);
        this.lock = new ReentrantLock();
        if (incrementSize < 1) {
            throw new HibernateException("increment size cannot be less than 1");
        }
        PooledLoOptimizer.LOG.creatingPooledLoOptimizer(incrementSize, returnClass.getName());
    }
    
    @Override
    public Serializable generate(final AccessCallback callback) {
        this.lock.lock();
        try {
            final GenerationState generationState = this.locateGenerationState(callback.getTenantIdentifier());
            if (generationState.lastSourceValue == null || !generationState.value.lt(generationState.upperLimitValue)) {
                generationState.lastSourceValue = callback.getNextValue();
                generationState.upperLimitValue = generationState.lastSourceValue.copy().add(this.incrementSize);
                generationState.value = generationState.lastSourceValue.copy();
                while (generationState.value.lt(1L)) {
                    generationState.value.increment();
                }
            }
            return generationState.value.makeValueThenIncrement();
        }
        finally {
            this.lock.unlock();
        }
    }
    
    private GenerationState locateGenerationState(final String tenantIdentifier) {
        if (tenantIdentifier == null) {
            if (this.noTenantState == null) {
                this.noTenantState = new GenerationState();
            }
            return this.noTenantState;
        }
        GenerationState state;
        if (this.tenantSpecificState == null) {
            this.tenantSpecificState = new ConcurrentHashMap<String, GenerationState>();
            state = new GenerationState();
            this.tenantSpecificState.put(tenantIdentifier, state);
        }
        else {
            state = this.tenantSpecificState.get(tenantIdentifier);
            if (state == null) {
                state = new GenerationState();
                this.tenantSpecificState.put(tenantIdentifier, state);
            }
        }
        return state;
    }
    
    private GenerationState noTenantGenerationState() {
        if (this.noTenantState == null) {
            throw new IllegalStateException("Could not locate previous generation state for no-tenant");
        }
        return this.noTenantState;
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
    }
}
