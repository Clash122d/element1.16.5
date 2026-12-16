// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import java.sql.Clob;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.sql.Connection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.EnumSet;

public class LobCreationHelper
{
    public static final EnumSet<LobTypes> NONE;
    
    public static EnumSet<LobTypes> getSupportedContextualLobTypes(final Dialect dialect, final Map<String, Object> configValues, final Connection jdbcConnection) {
        if (ConfigurationHelper.getBoolean("hibernate.jdbc.lob.non_contextual_creation", configValues)) {
            LobCreationLogging.LOB_MESSAGE_LOGGER.disablingContextualLOBCreation("hibernate.jdbc.lob.non_contextual_creation");
            return LobCreationHelper.NONE;
        }
        if (jdbcConnection == null) {
            LobCreationLogging.LOB_MESSAGE_LOGGER.disablingContextualLOBCreationSinceConnectionNull();
            return LobCreationHelper.NONE;
        }
        try {
            final DatabaseMetaData meta = jdbcConnection.getMetaData();
            if (meta.getJDBCMajorVersion() < 4) {
                LobCreationLogging.LOB_MESSAGE_LOGGER.nonContextualLobCreationJdbcVersion(meta.getJDBCMajorVersion());
                return LobCreationHelper.NONE;
            }
            if (!dialect.supportsJdbcConnectionLobCreation(meta)) {
                LobCreationLogging.LOB_MESSAGE_LOGGER.nonContextualLobCreationDialect();
                return LobCreationHelper.NONE;
            }
        }
        catch (final SQLException ex) {}
        if (!canCreateClob(jdbcConnection)) {
            return LobCreationHelper.NONE;
        }
        if (canCreateNClob(jdbcConnection)) {
            return EnumSet.of(LobTypes.BLOB, LobTypes.CLOB, LobTypes.NCLOB);
        }
        return EnumSet.of(LobTypes.BLOB, LobTypes.CLOB);
    }
    
    private static boolean canCreateClob(final Connection jdbcConnection) {
        try {
            final Clob clob = jdbcConnection.createClob();
            try {
                clob.free();
            }
            catch (final Throwable e) {
                LobCreationLogging.LOB_LOGGER.tracef("Unable to free CLOB created to test createClob() implementation : %s", e);
            }
            return true;
        }
        catch (final SQLException e2) {
            LobCreationLogging.LOB_MESSAGE_LOGGER.contextualClobCreationFailed(e2);
            return false;
        }
    }
    
    private static boolean canCreateNClob(final Connection jdbcConnection) {
        try {
            final Clob clob = jdbcConnection.createNClob();
            try {
                clob.free();
            }
            catch (final Throwable e) {
                LobCreationLogging.LOB_LOGGER.tracef("Unable to free NCLOB created to test createNClob() implementation : %s", e);
            }
            return true;
        }
        catch (final SQLException e2) {
            LobCreationLogging.LOB_MESSAGE_LOGGER.contextualNClobCreationFailed(e2);
            return false;
        }
    }
    
    static {
        NONE = EnumSet.noneOf(LobTypes.class);
    }
}
