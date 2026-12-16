// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;

public interface BatchKey
{
    @Deprecated
    int getBatchedStatementCount();
    
    @Deprecated
    Expectation getExpectation();
    
    default String toLoggableString() {
        return this.toString();
    }
}
