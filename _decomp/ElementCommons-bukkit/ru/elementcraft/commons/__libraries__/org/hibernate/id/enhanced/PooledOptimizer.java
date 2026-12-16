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

public class PooledOptimizer extends AbstractOptimizer implements InitialValueAwareOptimizer
{
    private static final CoreMessageLogger log;
    private long initialValue;
    private final Lock lock;
    private GenerationState noTenantState;
    private Map<String, GenerationState> tenantSpecificState;
    
    public PooledOptimizer(final Class<?> returnClass, final int incrementSize) {
        super(returnClass, incrementSize);
        this.initialValue = -1L;
        this.lock = new ReentrantLock();
        if (incrementSize < 1) {
            throw new HibernateException("increment size cannot be less than 1");
        }
        if (PooledOptimizer.log.isTraceEnabled()) {
            PooledOptimizer.log.tracev("Creating pooled optimizer with [incrementSize={0}; returnClass={1}]", (Object)incrementSize, returnClass.getName());
        }
    }
    
    @Override
    public Serializable generate(final AccessCallback callback) {
        this.lock.lock();
        try {
            final GenerationState generationState = this.locateGenerationState(callback.getTenantIdentifier());
            if (generationState.hiValue == null) {
                generationState.hiValue = callback.getNextValue();
                if (generationState.hiValue.lt(1L)) {
                    PooledOptimizer.log.pooledOptimizerReportedInitialValue(generationState.hiValue);
                }
                if ((this.initialValue == -1L && generationState.hiValue.lt(this.incrementSize)) || generationState.hiValue.eq(this.initialValue)) {
                    generationState.value = generationState.hiValue.copy();
                }
                else {
                    generationState.value = generationState.hiValue.copy().subtract(this.incrementSize - 1);
                }
            }
            else if (generationState.value.gt(generationState.hiValue)) {
                generationState.hiValue = callback.getNextValue();
                generationState.value = generationState.hiValue.copy().subtract(this.incrementSize - 1);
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
        return this.noTenantGenerationState().hiValue;
    }
    
    @Override
    public boolean applyIncrementSizeToSourceValues() {
        return true;
    }
    
    public IntegralDataTypeHolder getLastValue() {
        return this.noTenantGenerationState().value.copy().decrement();
    }
    
    @Override
    public void injectInitialValue(final long initialValue) {
        this.initialValue = initialValue;
    }
    
    static {
        log = Logger.getMessageLogger(CoreMessageLogger.class, PooledOptimizer.class.getName());
    }
    
    private static class GenerationState
    {
        private IntegralDataTypeHolder hiValue;
        private IntegralDataTypeHolder value;
    }
}
