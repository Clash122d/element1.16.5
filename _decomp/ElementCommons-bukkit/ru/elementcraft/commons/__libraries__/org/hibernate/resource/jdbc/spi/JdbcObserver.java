// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi;

import java.sql.Connection;

@Deprecated(since = "5.4", forRemoval = true)
public interface JdbcObserver
{
    void jdbcConnectionAcquisitionStart();
    
    void jdbcConnectionAcquisitionEnd(final Connection p0);
    
    void jdbcConnectionReleaseStart();
    
    void jdbcConnectionReleaseEnd();
    
    void jdbcPrepareStatementStart();
    
    void jdbcPrepareStatementEnd();
    
    void jdbcExecuteStatementStart();
    
    void jdbcExecuteStatementEnd();
    
    void jdbcExecuteBatchStart();
    
    void jdbcExecuteBatchEnd();
    
    default void jdbcReleaseRegistryResourcesStart() {
    }
    
    default void jdbcReleaseRegistryResourcesEnd() {
    }
}
