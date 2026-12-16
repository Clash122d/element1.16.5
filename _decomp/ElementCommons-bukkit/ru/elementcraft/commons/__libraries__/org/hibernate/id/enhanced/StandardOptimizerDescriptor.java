// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;

public enum StandardOptimizerDescriptor implements OptimizerDescriptor
{
    NONE, 
    HILO, 
    LEGACY_HILO, 
    POOLED, 
    POOLED_LO, 
    POOLED_LOTL;
    
    @Override
    public String getExternalName() {
        switch (this) {
            case NONE: {
                return "none";
            }
            case HILO: {
                return "hilo";
            }
            case LEGACY_HILO: {
                return "legacy-hilo";
            }
            case POOLED: {
                return "pooled";
            }
            case POOLED_LO: {
                return "pooled-lo";
            }
            case POOLED_LOTL: {
                return "pooled-lotl";
            }
            default: {
                throw new AssertionFailure("unknown StandardOptimizerDescriptor");
            }
        }
    }
    
    @Override
    public Class<? extends Optimizer> getOptimizerClass() {
        switch (this) {
            case NONE: {
                return NoopOptimizer.class;
            }
            case HILO: {
                return HiLoOptimizer.class;
            }
            case LEGACY_HILO: {
                return LegacyHiLoAlgorithmOptimizer.class;
            }
            case POOLED: {
                return PooledOptimizer.class;
            }
            case POOLED_LO: {
                return PooledLoOptimizer.class;
            }
            case POOLED_LOTL: {
                return PooledLoThreadLocalOptimizer.class;
            }
            default: {
                throw new AssertionFailure("unknown StandardOptimizerDescriptor");
            }
        }
    }
    
    @Override
    public boolean isPooled() {
        switch (this) {
            case NONE:
            case HILO:
            case LEGACY_HILO: {
                return false;
            }
            case POOLED:
            case POOLED_LO:
            case POOLED_LOTL: {
                return true;
            }
            default: {
                throw new AssertionFailure("unknown StandardOptimizerDescriptor");
            }
        }
    }
    
    public static OptimizerDescriptor fromExternalName(final String externalName) {
        if (StringHelper.isEmpty(externalName)) {
            return StandardOptimizerDescriptor.NONE;
        }
        for (final StandardOptimizerDescriptor value : values()) {
            if (value.getExternalName().equals(externalName)) {
                return value;
            }
        }
        return new CustomOptimizerDescriptor(externalName);
    }
}
