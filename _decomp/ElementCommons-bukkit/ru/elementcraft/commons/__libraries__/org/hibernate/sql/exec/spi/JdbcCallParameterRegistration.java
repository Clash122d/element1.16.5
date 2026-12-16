// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.OutputableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallRefCursorExtractorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;

public interface JdbcCallParameterRegistration
{
    String getName();
    
    ParameterMode getParameterMode();
    
    void registerParameter(final CallableStatement p0, final SharedSessionContractImplementor p1);
    
    JdbcParameterBinder getParameterBinder();
    
    JdbcCallParameterExtractor<?> getParameterExtractor();
    
    JdbcCallRefCursorExtractorImpl getRefCursorExtractor();
    
    OutputableType<?> getParameterType();
}
