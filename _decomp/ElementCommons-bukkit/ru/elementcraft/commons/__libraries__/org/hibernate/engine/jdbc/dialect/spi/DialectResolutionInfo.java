// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi;

import java.util.Collections;
import java.util.Map;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DatabaseVersion;

public interface DialectResolutionInfo extends DatabaseVersion
{
    String getDatabaseName();
    
    String getDatabaseVersion();
    
    String getDriverName();
    
    int getDriverMajorVersion();
    
    int getDriverMinorVersion();
    
    String getSQLKeywords();
    
    default DatabaseMetaData getDatabaseMetadata() {
        return null;
    }
    
    default Map<String, Object> getConfigurationValues() {
        return Collections.emptyMap();
    }
}
