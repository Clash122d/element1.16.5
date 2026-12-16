// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import java.util.List;

public interface JdbcOperationQueryCall extends JdbcOperationQueryAnonBlock
{
    JdbcCallFunctionReturn getFunctionReturn();
    
    List<JdbcCallParameterRegistration> getParameterRegistrations();
    
    List<JdbcCallParameterExtractor> getParameterExtractors();
    
    List<JdbcCallRefCursorExtractor> getCallRefCursorExtractors();
}
