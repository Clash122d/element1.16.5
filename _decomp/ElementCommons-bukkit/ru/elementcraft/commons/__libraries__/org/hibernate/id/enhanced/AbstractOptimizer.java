// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public abstract class AbstractOptimizer implements Optimizer
{
    protected final Class<?> returnClass;
    protected final int incrementSize;
    
    AbstractOptimizer(final Class<?> returnClass, final int incrementSize) {
        if (returnClass == null) {
            throw new HibernateException("return class is required");
        }
        this.returnClass = returnClass;
        this.incrementSize = incrementSize;
    }
    
    public final Class<?> getReturnClass() {
        return this.returnClass;
    }
    
    @Override
    public final int getIncrementSize() {
        return this.incrementSize;
    }
}
