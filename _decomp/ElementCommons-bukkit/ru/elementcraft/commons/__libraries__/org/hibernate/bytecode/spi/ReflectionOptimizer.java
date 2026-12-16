// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi;

public interface ReflectionOptimizer
{
    InstantiationOptimizer getInstantiationOptimizer();
    
    AccessOptimizer getAccessOptimizer();
    
    public interface AccessOptimizer
    {
        String[] getPropertyNames();
        
        Object[] getPropertyValues(final Object p0);
        
        void setPropertyValues(final Object p0, final Object[] p1);
    }
    
    public interface InstantiationOptimizer
    {
        Object newInstance();
    }
}
