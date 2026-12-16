// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface BeforeExecutionGenerator extends Generator
{
    Object generate(final SharedSessionContractImplementor p0, final Object p1, final Object p2, final EventType p3);
    
    default boolean generatedOnExecution() {
        return false;
    }
}
