// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.List;

public interface NativeNonSelectQueryDefinition
{
    String getSqlString();
    
    List<JdbcParameterBinder> getParameterBinders();
    
    boolean isCallable();
}
