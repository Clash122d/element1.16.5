// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.CallableStatement;

public interface JdbcCallParameterExtractor<T>
{
    String getParameterName();
    
    int getParameterPosition();
    
    T extractValue(final CallableStatement p0, final boolean p1, final SharedSessionContractImplementor p2);
}
