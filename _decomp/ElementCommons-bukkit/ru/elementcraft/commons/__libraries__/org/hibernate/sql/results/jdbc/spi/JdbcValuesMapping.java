// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;

public interface JdbcValuesMapping
{
    List<SqlSelection> getSqlSelections();
    
    int getRowSize();
    
    int[] getValueIndexesToCacheIndexes();
    
    int getRowToCacheSize();
    
    List<DomainResult<?>> getDomainResults();
    
    JdbcValuesMappingResolution resolveAssemblers(final SessionFactoryImplementor p0);
    
    LockMode determineDefaultLockMode(final String p0, final LockMode p1);
}
