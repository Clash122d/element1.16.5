// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.IntegralDataTypeHolder;
import java.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class HiLoOptimizer extends AbstractOptimizer
{
    private static final Logger log;
    private final Lock lock;
    private GenerationState noTenantState;
    private Map<String, GenerationState> tenantSpecificState;
    
    public HiLoOptimizer(final Class<?> returnClass, final int incrementSize) {
        super(returnClass, incrementSize);
        this.lock = new ReentrantLock();
        if (incrementSize < 1) {
            throw new HibernateException("increment size cannot be less than 1");
        }
        if (HiLoOptimizer.log.isTraceEnabled()) {
            HiLoOptimizer.log.tracev("Creating hilo optimizer with [incrementSize={0}; returnClass={1}]", (Object)incrementSize, returnClass.getName());
        }
    }
    
    @Override
    public Serializable generate(final AccessCallback callback) {
        this.lock.lock();
        try {
            final GenerationState generationState = this.locateGenerationState(callback.getTenantIdentifier());
            if (generationState.lastSourceValue == null) {
                generationState.lastSourceValue = callback.getNextValue();
                while (generationState.lastSourceValue.lt(1L)) {
                    generationState.lastSourceValue = callback.getNextValue();
                }
                generationState.upperLimit = generationState.lastSourceValue.copy().multiplyBy(this.incrementSize).increment();
                generationState.value = generationState.upperLimit.copy().subtract(this.incrementSize);
            }
            else if (!generationState.upperLimit.gt(generationState.value)) {
                generationState.lastSourceValue = callback.getNextValue();
                generationState.upperLimit = generationState.lastSourceValue.copy().multiplyBy(this.incrementSize).increment();
                generationState.value = generationState.upperLimit.copy().subtract(this.incrementSize);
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
        this.lock.lock();
        try {
            return this.noTenantGenerationState().lastSourceValue;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public boolean applyIncrementSizeToSourceValues() {
        return false;
    }
    
    public IntegralDataTypeHolder getLastValue() {
        this.lock.lock();
        try {
            return this.noTenantGenerationState().value.copy().decrement();
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public IntegralDataTypeHolder getHiValue() {
        this.lock.lock();
        try {
            return this.noTenantGenerationState().upperLimit;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    static {
        log = Logger.getLogger(HiLoOptimizer.class);
    }
    
    private static class GenerationState
    {
        private IntegralDataTypeHolder lastSourceValue;
        private IntegralDataTypeHolder upperLimit;
        private IntegralDataTypeHolder value;
    }
}
