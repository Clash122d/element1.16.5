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

public class LegacyHiLoAlgorithmOptimizer extends AbstractOptimizer
{
    private static final Logger log;
    private final long initialMaxLo;
    private final Lock lock;
    private GenerationState noTenantState;
    private Map<String, GenerationState> tenantSpecificState;
    
    public LegacyHiLoAlgorithmOptimizer(final Class<?> returnClass, final int incrementSize) {
        super(returnClass, incrementSize);
        this.lock = new ReentrantLock();
        if (incrementSize < 1) {
            throw new HibernateException("increment size cannot be less than 1");
        }
        if (LegacyHiLoAlgorithmOptimizer.log.isTraceEnabled()) {
            LegacyHiLoAlgorithmOptimizer.log.tracev("Creating hilo optimizer (legacy) with [incrementSize={0}; returnClass={1}]", (Object)incrementSize, returnClass.getName());
        }
        this.initialMaxLo = incrementSize;
    }
    
    @Override
    public Serializable generate(final AccessCallback callback) {
        this.lock.lock();
        try {
            final GenerationState generationState = this.locateGenerationState(callback.getTenantIdentifier());
            if (generationState.lo > generationState.maxLo) {
                generationState.lastSourceValue = callback.getNextValue();
                generationState.lo = (generationState.lastSourceValue.eq(0L) ? 1 : 0);
                generationState.hi = generationState.lastSourceValue.copy().multiplyBy(generationState.maxLo + 1L);
            }
            generationState.value = generationState.hi.copy().add(generationState.lo++);
            return generationState.value.makeValue();
        }
        finally {
            this.lock.unlock();
        }
    }
    
    private GenerationState locateGenerationState(final String tenantIdentifier) {
        if (tenantIdentifier == null) {
            if (this.noTenantState == null) {
                this.noTenantState = this.createGenerationState();
            }
            return this.noTenantState;
        }
        GenerationState state;
        if (this.tenantSpecificState == null) {
            this.tenantSpecificState = new ConcurrentHashMap<String, GenerationState>();
            state = this.createGenerationState();
            this.tenantSpecificState.put(tenantIdentifier, state);
        }
        else {
            state = this.tenantSpecificState.get(tenantIdentifier);
            if (state == null) {
                state = this.createGenerationState();
                this.tenantSpecificState.put(tenantIdentifier, state);
            }
        }
        return state;
    }
    
    private GenerationState createGenerationState() {
        final GenerationState state = new GenerationState();
        state.maxLo = this.initialMaxLo;
        state.lo = this.initialMaxLo + 1L;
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
            return this.noTenantGenerationState().lastSourceValue.copy();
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
            return this.noTenantGenerationState().value;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    static {
        log = Logger.getLogger(LegacyHiLoAlgorithmOptimizer.class);
    }
    
    private static class GenerationState
    {
        private long maxLo;
        private long lo;
        private IntegralDataTypeHolder hi;
        private IntegralDataTypeHolder lastSourceValue;
        private IntegralDataTypeHolder value;
    }
}
