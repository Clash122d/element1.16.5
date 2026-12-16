// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.util.List;
import java.sql.Driver;
import java.sql.ResultSet;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public class OracleServerConfiguration
{
    private final boolean autonomous;
    private final boolean extended;
    private final boolean applicationContinuity;
    private final int driverMajorVersion;
    private final int driverMinorVersion;
    
    public boolean isAutonomous() {
        return this.autonomous;
    }
    
    public boolean isExtended() {
        return this.extended;
    }
    
    public boolean isApplicationContinuity() {
        return this.applicationContinuity;
    }
    
    public int getDriverMajorVersion() {
        return this.driverMajorVersion;
    }
    
    public int getDriverMinorVersion() {
        return this.driverMinorVersion;
    }
    
    public OracleServerConfiguration(final boolean autonomous, final boolean extended) {
        this(autonomous, extended, false, 19, 0);
    }
    
    public OracleServerConfiguration(final boolean autonomous, final boolean extended, final int driverMajorVersion, final int driverMinorVersion) {
        this(autonomous, extended, false, driverMajorVersion, driverMinorVersion);
    }
    
    public OracleServerConfiguration(final boolean autonomous, final boolean extended, final boolean applicationContinuity, final int driverMajorVersion, final int driverMinorVersion) {
        this.autonomous = autonomous;
        this.extended = extended;
        this.applicationContinuity = applicationContinuity;
        this.driverMajorVersion = driverMajorVersion;
        this.driverMinorVersion = driverMinorVersion;
    }
    
    public static OracleServerConfiguration fromDialectResolutionInfo(final DialectResolutionInfo info) {
        Boolean extended = null;
        Boolean autonomous = null;
        Boolean applicationContinuity = null;
        Integer majorVersion = null;
        Integer minorVersion = null;
        final DatabaseMetaData databaseMetaData = info.getDatabaseMetadata();
        if (databaseMetaData != null) {
            majorVersion = databaseMetaData.getDriverMajorVersion();
            minorVersion = databaseMetaData.getDriverMinorVersion();
            try {
                final Connection c = databaseMetaData.getConnection();
                try (final Statement statement = c.createStatement()) {
                    try {
                        final Class statisticReportTypeEnum = Class.forName("oracle.jdbc.replay.ReplayableConnection$StatisticsReportType", false, Thread.currentThread().getContextClassLoader());
                        final Field forCurrentConnection = statisticReportTypeEnum.getField("FOR_CURRENT_CONNECTION");
                        final Method getReplayStatistics = c.getClass().getMethod("getReplayStatistics", statisticReportTypeEnum);
                        Object stats = getReplayStatistics.invoke(c, forCurrentConnection.get(null));
                        final Method getTotalRequests = stats.getClass().getMethod("getTotalRequests", (Class<?>[])new Class[0]);
                        final Method getTotalProtectedCalls = stats.getClass().getMethod("getTotalProtectedCalls", (Class<?>[])new Class[0]);
                        final Long totalRequestsBefore = (Long)getTotalRequests.invoke(stats, new Object[0]);
                        final Long protectedCallsBefore = (Long)getTotalProtectedCalls.invoke(stats, new Object[0]);
                        try (final ResultSet r = statement.executeQuery("select 1")) {
                            r.next();
                        }
                        stats = getReplayStatistics.invoke(c, forCurrentConnection.get(null));
                        final Long totalRequestsAfter = (Long)getTotalRequests.invoke(stats, new Object[0]);
                        final Long protectedCallsAfter = (Long)getTotalProtectedCalls.invoke(stats, new Object[0]);
                        applicationContinuity = (totalRequestsAfter > totalRequestsBefore && protectedCallsAfter > protectedCallsBefore);
                    }
                    catch (final Exception e) {
                        applicationContinuity = false;
                    }
                    final ResultSet rs = statement.executeQuery("select cast('string' as varchar2(32000)), sys_context('USERENV','CLOUD_SERVICE') from dual");
                    if (rs.next()) {
                        extended = true;
                        autonomous = isAutonomous(rs.getString(2));
                    }
                }
            }
            catch (final SQLException ex) {
                extended = false;
                autonomous = isAutonomous(databaseMetaData);
            }
        }
        if (extended == null) {
            extended = ConfigurationHelper.getBoolean("hibernate.dialect.oracle.extended_string_size", info.getConfigurationValues(), false);
        }
        if (autonomous == null) {
            autonomous = ConfigurationHelper.getBoolean("hibernate.dialect.oracle.is_autonomous", info.getConfigurationValues(), false);
        }
        if (applicationContinuity == null) {
            applicationContinuity = ConfigurationHelper.getBoolean("hibernate.dialect.oracle.application_continuity", info.getConfigurationValues(), false);
        }
        if (majorVersion == null) {
            try {
                final Driver driver = DriverManager.getDriver("jdbc:oracle:thin:");
                majorVersion = driver.getMajorVersion();
                minorVersion = driver.getMinorVersion();
            }
            catch (final SQLException ex) {
                majorVersion = 19;
                minorVersion = 0;
            }
        }
        return new OracleServerConfiguration(autonomous, extended, applicationContinuity, majorVersion, minorVersion);
    }
    
    private static boolean isAutonomous(final String cloudServiceParam) {
        return cloudServiceParam != null && List.of("OLTP", "DWCS", "JDCS").contains(cloudServiceParam);
    }
    
    private static boolean isAutonomous(final DatabaseMetaData databaseMetaData) {
        try (final Statement statement = databaseMetaData.getConnection().createStatement()) {
            return statement.executeQuery("select 1 from dual where sys_context('USERENV','CLOUD_SERVICE') in ('OLTP','DWCS','JDCS')").next();
        }
        catch (final SQLException ex) {
            return false;
        }
    }
}
