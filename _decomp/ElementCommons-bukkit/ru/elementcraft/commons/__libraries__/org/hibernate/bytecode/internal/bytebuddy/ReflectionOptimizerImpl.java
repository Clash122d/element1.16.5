// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.bytebuddy;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;

public class ReflectionOptimizerImpl implements ReflectionOptimizer, Serializable
{
    private final InstantiationOptimizer instantiationOptimizer;
    private final AccessOptimizer accessOptimizer;
    
    public ReflectionOptimizerImpl(final InstantiationOptimizer instantiationOptimizer, final AccessOptimizer accessOptimizer) {
        this.instantiationOptimizer = instantiationOptimizer;
        this.accessOptimizer = accessOptimizer;
    }
    
    @Override
    public InstantiationOptimizer getInstantiationOptimizer() {
        return this.instantiationOptimizer;
    }
    
    @Override
    public AccessOptimizer getAccessOptimizer() {
        return this.accessOptimizer;
    }
}
