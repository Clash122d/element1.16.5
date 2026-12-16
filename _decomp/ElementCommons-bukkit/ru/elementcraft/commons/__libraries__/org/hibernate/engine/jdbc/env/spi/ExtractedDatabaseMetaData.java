// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformation;
import java.util.List;

public interface ExtractedDatabaseMetaData
{
    JdbcEnvironment getJdbcEnvironment();
    
    String getConnectionCatalogName();
    
    String getConnectionSchemaName();
    
    boolean supportsNamedParameters();
    
    boolean supportsRefCursors();
    
    boolean supportsScrollableResults();
    
    boolean supportsGetGeneratedKeys();
    
    boolean supportsBatchUpdates();
    
    boolean supportsDataDefinitionInTransaction();
    
    boolean doesDataDefinitionCauseTransactionCommit();
    
    SQLStateType getSqlStateType();
    
    default List<SequenceInformation> getSequenceInformationList() {
        return Collections.emptyList();
    }
}
