// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;
import java.util.List;

public interface NativeSelectQueryDefinition<R>
{
    String getSqlString();
    
    List<ParameterOccurrence> getQueryParameterOccurrences();
    
    ResultSetMapping getResultSetMapping();
    
    Set<String> getAffectedTableNames();
    
    boolean isCallable();
}
