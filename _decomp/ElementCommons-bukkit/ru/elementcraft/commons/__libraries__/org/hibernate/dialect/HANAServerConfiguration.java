// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.DatabaseMetaData;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class HANAServerConfiguration
{
    private static final CoreMessageLogger LOG;
    public static final int MAX_LOB_PREFETCH_SIZE_DEFAULT_VALUE = 1024;
    private final DatabaseVersion fullVersion;
    private final int maxLobPrefetchSize;
    
    public HANAServerConfiguration(final DatabaseVersion fullVersion) {
        this(fullVersion, 1024);
    }
    
    public HANAServerConfiguration(final DatabaseVersion fullVersion, final int maxLobPrefetchSize) {
        this.fullVersion = fullVersion;
        this.maxLobPrefetchSize = maxLobPrefetchSize;
    }
    
    public DatabaseVersion getFullVersion() {
        return this.fullVersion;
    }
    
    public int getMaxLobPrefetchSize() {
        return this.maxLobPrefetchSize;
    }
    
    public static HANAServerConfiguration fromDialectResolutionInfo(final DialectResolutionInfo info) {
        Integer maxLobPrefetchSize = null;
        final DatabaseMetaData databaseMetaData = info.getDatabaseMetadata();
        if (databaseMetaData != null) {
            try (final Statement statement = databaseMetaData.getConnection().createStatement();
                 final ResultSet rs = statement.executeQuery("SELECT TOP 1 VALUE,MAP(LAYER_NAME,'DEFAULT',1,'SYSTEM',2,'DATABASE',3,4) AS LAYER FROM SYS.M_INIFILE_CONTENTS WHERE FILE_NAME='indexserver.ini' AND SECTION='session' AND KEY='max_lob_prefetch_size' ORDER BY LAYER DESC")) {
                if (rs.next()) {
                    maxLobPrefetchSize = rs.getInt(1);
                }
            }
            catch (final SQLException e) {
                HANAServerConfiguration.LOG.debug("An error occurred while trying to determine the value of the HANA parameter indexserver.ini / session / max_lob_prefetch_size.", e);
            }
        }
        if (maxLobPrefetchSize == null) {
            maxLobPrefetchSize = ConfigurationHelper.getInt("hibernate.dialect.hana.max_lob_prefetch_size", info.getConfigurationValues(), 1024);
        }
        return new HANAServerConfiguration(createVersion(info), maxLobPrefetchSize);
    }
    
    private static DatabaseVersion createVersion(final DialectResolutionInfo info) {
        final String versionString = info.getDatabaseVersion();
        int majorVersion = 1;
        int minorVersion = 0;
        int patchLevel = 0;
        if (versionString == null) {
            return HANADialect.MINIMUM_VERSION;
        }
        final String[] components = versionString.split("\\.");
        if (components.length >= 3) {
            try {
                majorVersion = Integer.parseInt(components[0]);
                minorVersion = Integer.parseInt(components[1]);
                patchLevel = Integer.parseInt(components[2]);
            }
            catch (final NumberFormatException ex) {}
        }
        return DatabaseVersion.make(majorVersion, minorVersion, patchLevel);
    }
    
    static {
        LOG = CoreLogging.messageLogger(HANAServerConfiguration.class);
    }
}
