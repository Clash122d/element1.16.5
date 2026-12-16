// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;

public interface RowProcessingState extends ExecutionContext
{
    JdbcValuesSourceProcessingState getJdbcValuesSourceProcessingState();
    
    LockMode determineEffectiveLockMode(final String p0);
    
    boolean needsResolveState();
    
     <T extends InitializerData> T getInitializerData(final int p0);
    
    void setInitializerData(final int p0, final InitializerData p1);
    
    default Object getJdbcValue(final SqlSelection sqlSelection) {
        return this.getJdbcValue(sqlSelection.getValuesArrayPosition());
    }
    
    RowReader<?> getRowReader();
    
    Object getJdbcValue(final int p0);
    
    void registerNonExists(final EntityFetch p0);
    
    boolean isQueryCacheHit();
    
    void finishRowProcessing(final boolean p0);
    
    default RowProcessingState unwrap() {
        return this;
    }
}
