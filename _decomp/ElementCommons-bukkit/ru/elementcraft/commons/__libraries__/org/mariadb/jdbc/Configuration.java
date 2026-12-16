// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import java.util.Collection;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Loggers;
import java.util.function.Consumer;
import java.util.ServiceLoader;
import java.util.Objects;
import java.util.Arrays;
import java.util.function.Function;
import java.util.Comparator;
import java.util.AbstractMap;
import java.io.InputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.options.OptionAliases;
import java.util.Map;
import java.sql.SQLException;
import java.lang.reflect.Field;
import java.util.Locale;
import java.util.Iterator;
import java.util.ArrayList;
import java.sql.DriverManager;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.credential.CredentialPluginLoader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.CredentialPlugin;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.SslMode;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.constants.CatalogTerm;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.HaMode;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Logger;

public class Configuration
{
    private static final Logger logger;
    private static final Set<String> EXCLUDED_FIELDS;
    private static final Set<String> SECURE_FIELDS;
    private static final Set<String> PROPERTIES_TO_SKIP;
    private static final Set<String> SENSITIVE_FIELDS;
    private static final String CATALOG_TERM = "CATALOG";
    private static final String SCHEMA_TERM = "SCHEMA";
    private String user;
    private String password;
    private String database;
    private List<HostAddress> addresses;
    private HaMode haMode;
    private String initialUrl;
    private Properties nonMappedOptions;
    private String timezone;
    private String connectionCollation;
    private String connectionTimeZone;
    private Boolean forceConnectionTimeZoneToSession;
    private boolean preserveInstants;
    private Boolean autocommit;
    private boolean useMysqlMetadata;
    private boolean nullDatabaseMeansCurrent;
    private CatalogTerm useCatalogTerm;
    private boolean createDatabaseIfNotExist;
    private boolean useLocalSessionState;
    private boolean returnMultiValuesGeneratedIds;
    private boolean jdbcCompliantTruncation;
    private boolean permitRedirect;
    private TransactionIsolation transactionIsolation;
    private int defaultFetchSize;
    private int maxQuerySizeToLog;
    private Integer maxAllowedPacket;
    private String geometryDefaultType;
    private String restrictedAuth;
    private String initSql;
    private boolean pinGlobalTxToPhysicalConnection;
    private boolean permitNoResults;
    private String socketFactory;
    private int connectTimeout;
    private String pipe;
    private String localSocket;
    private boolean uuidAsString;
    private boolean tcpKeepAlive;
    private int tcpKeepIdle;
    private int tcpKeepCount;
    private int tcpKeepInterval;
    private boolean tcpAbortiveClose;
    private String localSocketAddress;
    private int socketTimeout;
    private boolean useReadAheadInput;
    private String tlsSocketType;
    private SslMode sslMode;
    private String serverSslCert;
    private String keyStore;
    private String trustStore;
    private String keyStorePassword;
    private String trustStorePassword;
    private String keyPassword;
    private String keyStoreType;
    private String trustStoreType;
    private String enabledSslCipherSuites;
    private String enabledSslProtocolSuites;
    private boolean fallbackToSystemKeyStore;
    private boolean fallbackToSystemTrustStore;
    private boolean allowMultiQueries;
    private boolean allowLocalInfile;
    private boolean useCompression;
    private boolean useAffectedRows;
    private boolean useBulkStmts;
    private boolean useBulkStmtsForInserts;
    private boolean disablePipeline;
    private boolean cachePrepStmts;
    private int prepStmtCacheSize;
    private boolean useServerPrepStmts;
    private CredentialPlugin credentialType;
    private String sessionVariables;
    private String connectionAttributes;
    private String servicePrincipalName;
    private boolean disconnectOnExpiredPasswords;
    private boolean blankTableNameMeta;
    private boolean tinyInt1isBit;
    private boolean transformedBitIsBoolean;
    private boolean yearIsDateType;
    private boolean dumpQueriesOnException;
    private boolean includeInnodbStatusInDeadlockExceptions;
    private boolean includeThreadDumpInDeadlockExceptions;
    private int retriesAllDown;
    private String galeraAllowedState;
    private boolean transactionReplay;
    private int transactionReplaySize;
    private boolean pool;
    private String poolName;
    private int maxPoolSize;
    private int minPoolSize;
    private int maxIdleTime;
    private boolean registerJmxPool;
    private int poolValidMinDelay;
    private boolean useResetConnection;
    private String serverRsaPublicKeyFile;
    private boolean allowPublicKeyRetrieval;
    private Codec<?>[] codecs;
    
    private Configuration(final Builder builder) {
        this.initializeBasicConfig(builder);
        this.initializeSslConfig(builder);
        this.initializeSocketConfig(builder);
        this.initializeTransactionConfig(builder);
        this.initializeDataTypeConfig(builder);
        this.initializeTimezoneConfig(builder);
        this.initializeQueryConfig(builder);
        this.initializeBulkConfig(builder);
        this.initializePipelineConfig(builder);
        this.initializeDatabaseConfig(builder);
        this.initializeExceptionConfig(builder);
        this.initializePoolConfig(builder);
        this.initializeSecurityConfig(builder);
        this.initializeAdditionalConfig(builder);
        this.configureHosts();
        this.validateConfiguration();
    }
    
    private void initializeBasicConfig(final Builder builder) {
        this.database = builder.database;
        this.addresses = builder._addresses;
        this.nonMappedOptions = builder._nonMappedOptions;
        this.haMode = ((builder._haMode != null) ? builder._haMode : HaMode.NONE);
        this.credentialType = CredentialPluginLoader.get(builder.credentialType);
        this.user = builder.user;
        this.password = builder.password;
    }
    
    private void initializeSslConfig(final Builder builder) {
        this.enabledSslProtocolSuites = builder.enabledSslProtocolSuites;
        this.fallbackToSystemKeyStore = (builder.fallbackToSystemKeyStore == null || builder.fallbackToSystemKeyStore);
        this.fallbackToSystemTrustStore = (builder.fallbackToSystemTrustStore == null || builder.fallbackToSystemTrustStore);
        this.serverSslCert = builder.serverSslCert;
        this.keyStore = builder.keyStore;
        this.trustStore = builder.trustStore;
        this.keyStorePassword = builder.keyStorePassword;
        this.trustStorePassword = builder.trustStorePassword;
        this.keyPassword = builder.keyPassword;
        this.keyStoreType = builder.keyStoreType;
        this.trustStoreType = builder.trustStoreType;
        if (this.credentialType != null && this.credentialType.mustUseSsl() && (builder.sslMode == null || SslMode.from(builder.sslMode) == SslMode.DISABLE)) {
            this.sslMode = SslMode.VERIFY_FULL;
        }
        else {
            this.sslMode = ((builder.sslMode != null) ? SslMode.from(builder.sslMode) : SslMode.DISABLE);
        }
    }
    
    private void initializeSocketConfig(final Builder builder) {
        this.socketFactory = builder.socketFactory;
        this.connectTimeout = ((builder.connectTimeout != null) ? builder.connectTimeout : ((DriverManager.getLoginTimeout() > 0) ? (DriverManager.getLoginTimeout() * 1000) : 30000));
        this.pipe = builder.pipe;
        this.localSocket = builder.localSocket;
        this.tcpKeepAlive = (builder.tcpKeepAlive == null || builder.tcpKeepAlive);
        this.uuidAsString = (builder.uuidAsString != null && builder.uuidAsString);
        this.tcpKeepIdle = ((builder.tcpKeepIdle != null) ? builder.tcpKeepIdle : 0);
        this.tcpKeepCount = ((builder.tcpKeepCount != null) ? builder.tcpKeepCount : 0);
        this.tcpKeepInterval = ((builder.tcpKeepInterval != null) ? builder.tcpKeepInterval : 0);
        this.tcpAbortiveClose = (builder.tcpAbortiveClose != null && builder.tcpAbortiveClose);
        this.localSocketAddress = builder.localSocketAddress;
        this.socketTimeout = ((builder.socketTimeout != null) ? builder.socketTimeout : 0);
        this.useReadAheadInput = (builder.useReadAheadInput != null && builder.useReadAheadInput);
        this.tlsSocketType = builder.tlsSocketType;
        this.useCompression = (builder.useCompression != null && builder.useCompression);
    }
    
    private void initializeTransactionConfig(final Builder builder) {
        this.transactionIsolation = ((builder.transactionIsolation != null) ? TransactionIsolation.from(builder.transactionIsolation) : null);
        this.enabledSslCipherSuites = builder.enabledSslCipherSuites;
        this.sessionVariables = builder.sessionVariables;
    }
    
    private void initializeDataTypeConfig(final Builder builder) {
        this.tinyInt1isBit = (builder.tinyInt1isBit == null || builder.tinyInt1isBit);
        this.transformedBitIsBoolean = (builder.transformedBitIsBoolean == null || builder.transformedBitIsBoolean);
        this.yearIsDateType = (builder.yearIsDateType == null || builder.yearIsDateType);
    }
    
    private void initializeTimezoneConfig(final Builder builder) {
        this.timezone = builder.timezone;
        this.connectionTimeZone = builder.connectionTimeZone;
        this.connectionCollation = builder.connectionCollation;
        this.forceConnectionTimeZoneToSession = builder.forceConnectionTimeZoneToSession;
        this.preserveInstants = (builder.preserveInstants != null && builder.preserveInstants);
    }
    
    private void initializeQueryConfig(final Builder builder) {
        this.dumpQueriesOnException = (builder.dumpQueriesOnException != null && builder.dumpQueriesOnException);
        this.prepStmtCacheSize = ((builder.prepStmtCacheSize != null) ? builder.prepStmtCacheSize : 250);
        this.useAffectedRows = (builder.useAffectedRows != null && builder.useAffectedRows);
        this.useServerPrepStmts = (builder.useServerPrepStmts != null && builder.useServerPrepStmts);
        this.connectionAttributes = builder.connectionAttributes;
        this.allowLocalInfile = (builder.allowLocalInfile == null || builder.allowLocalInfile);
        this.allowMultiQueries = (builder.allowMultiQueries != null && builder.allowMultiQueries);
    }
    
    private void initializeBulkConfig(final Builder builder) {
        this.useBulkStmts = (builder.useBulkStmts != null && builder.useBulkStmts);
        this.useBulkStmtsForInserts = ((builder.useBulkStmtsForInserts != null) ? builder.useBulkStmtsForInserts : (builder.useBulkStmts == null || builder.useBulkStmts));
    }
    
    private void initializePipelineConfig(final Builder builder) {
        this.disablePipeline = (builder.disablePipeline != null && builder.disablePipeline);
        this.autocommit = builder.autocommit;
        this.useMysqlMetadata = (builder.useMysqlMetadata != null && builder.useMysqlMetadata);
        this.nullDatabaseMeansCurrent = (builder.nullDatabaseMeansCurrent != null && builder.nullDatabaseMeansCurrent);
    }
    
    private void initializeDatabaseConfig(final Builder builder) {
        if (builder.useCatalogTerm != null) {
            if (!"CATALOG".equalsIgnoreCase(builder.useCatalogTerm) && !"SCHEMA".equalsIgnoreCase(builder.useCatalogTerm)) {
                throw new IllegalArgumentException("useCatalogTerm can only have CATALOG/SCHEMA value, current set value is " + builder.useCatalogTerm);
            }
            this.useCatalogTerm = ("CATALOG".equalsIgnoreCase(builder.useCatalogTerm) ? CatalogTerm.UseCatalog : CatalogTerm.UseSchema);
        }
        else {
            this.useCatalogTerm = CatalogTerm.UseCatalog;
        }
        this.createDatabaseIfNotExist = (builder.createDatabaseIfNotExist != null && builder.createDatabaseIfNotExist);
        this.useLocalSessionState = (builder.useLocalSessionState != null && builder.useLocalSessionState);
        this.returnMultiValuesGeneratedIds = (builder.returnMultiValuesGeneratedIds != null && builder.returnMultiValuesGeneratedIds);
        this.jdbcCompliantTruncation = (builder.jdbcCompliantTruncation == null || builder.jdbcCompliantTruncation);
        this.permitRedirect = (builder.permitRedirect == null || builder.permitRedirect);
        this.pinGlobalTxToPhysicalConnection = (builder.pinGlobalTxToPhysicalConnection != null && builder.pinGlobalTxToPhysicalConnection);
        this.permitNoResults = (builder.permitNoResults == null || builder.permitNoResults);
        this.blankTableNameMeta = (builder.blankTableNameMeta != null && builder.blankTableNameMeta);
        this.disconnectOnExpiredPasswords = (builder.disconnectOnExpiredPasswords == null || builder.disconnectOnExpiredPasswords);
    }
    
    private void initializeExceptionConfig(final Builder builder) {
        this.includeInnodbStatusInDeadlockExceptions = (builder.includeInnodbStatusInDeadlockExceptions != null && builder.includeInnodbStatusInDeadlockExceptions);
        this.includeThreadDumpInDeadlockExceptions = (builder.includeThreadDumpInDeadlockExceptions != null && builder.includeThreadDumpInDeadlockExceptions);
    }
    
    private void initializePoolConfig(final Builder builder) {
        this.pool = (builder.pool != null && builder.pool);
        this.poolName = builder.poolName;
        this.maxPoolSize = ((builder.maxPoolSize != null) ? builder.maxPoolSize : 8);
        this.minPoolSize = ((builder.minPoolSize != null) ? builder.minPoolSize : this.maxPoolSize);
        this.maxIdleTime = ((builder.maxIdleTime != null) ? builder.maxIdleTime : 600000);
        this.registerJmxPool = (builder.registerJmxPool == null || builder.registerJmxPool);
        this.poolValidMinDelay = ((builder.poolValidMinDelay != null) ? builder.poolValidMinDelay : 1000);
        this.useResetConnection = (builder.useResetConnection != null && builder.useResetConnection);
    }
    
    private void initializeSecurityConfig(final Builder builder) {
        this.serverRsaPublicKeyFile = ((builder.serverRsaPublicKeyFile != null && !builder.serverRsaPublicKeyFile.isEmpty()) ? builder.serverRsaPublicKeyFile : null);
        this.allowPublicKeyRetrieval = (builder.allowPublicKeyRetrieval != null && builder.allowPublicKeyRetrieval);
    }
    
    private void initializeAdditionalConfig(final Builder builder) {
        this.servicePrincipalName = builder.servicePrincipalName;
        this.defaultFetchSize = ((builder.defaultFetchSize != null) ? builder.defaultFetchSize : 0);
        this.tlsSocketType = builder.tlsSocketType;
        this.maxQuerySizeToLog = ((builder.maxQuerySizeToLog != null) ? builder.maxQuerySizeToLog : 1024);
        this.maxAllowedPacket = builder.maxAllowedPacket;
        this.retriesAllDown = ((builder.retriesAllDown != null) ? builder.retriesAllDown : 120);
        this.galeraAllowedState = builder.galeraAllowedState;
        this.cachePrepStmts = (builder.cachePrepStmts == null || builder.cachePrepStmts);
        this.transactionReplay = (builder.transactionReplay != null && builder.transactionReplay);
        this.transactionReplaySize = ((builder.transactionReplaySize != null) ? builder.transactionReplaySize : 64);
        this.geometryDefaultType = builder.geometryDefaultType;
        this.restrictedAuth = builder.restrictedAuth;
        this.initSql = builder.initSql;
        this.codecs = null;
    }
    
    private void configureHosts() {
        if (this.addresses.isEmpty()) {
            if (this.localSocket != null) {
                this.addresses.add(HostAddress.localSocket(this.localSocket));
            }
            else if (this.pipe != null) {
                this.addresses.add(HostAddress.pipe(this.pipe));
            }
        }
        else {
            if (this.localSocket != null) {
                final List<HostAddress> newAddresses = new ArrayList<HostAddress>();
                for (final HostAddress host : this.addresses) {
                    newAddresses.add(host.withLocalSocket(this.localSocket));
                }
                this.addresses = newAddresses;
            }
            if (this.pipe != null) {
                final List<HostAddress> newAddresses = new ArrayList<HostAddress>();
                for (final HostAddress host : this.addresses) {
                    newAddresses.add(host.withPipe(this.pipe));
                }
                this.addresses = newAddresses;
            }
        }
        boolean first = true;
        for (final HostAddress host : this.addresses) {
            final boolean primary = this.haMode != HaMode.REPLICATION || first;
            if (host.primary == null) {
                host.primary = primary;
            }
            first = false;
        }
    }
    
    private void validateConfiguration() {
        if (this.timezone != null && this.connectionTimeZone == null) {
            if ("disable".equalsIgnoreCase(this.timezone)) {
                this.forceConnectionTimeZoneToSession = false;
            }
            else {
                this.forceConnectionTimeZoneToSession = true;
                if (!"auto".equalsIgnoreCase(this.timezone)) {
                    this.connectionTimeZone = this.timezone;
                }
            }
        }
        if (this.connectionCollation != null) {
            if (this.connectionCollation.trim().isEmpty()) {
                this.connectionCollation = null;
            }
            else {
                if (!this.connectionCollation.toLowerCase(Locale.ROOT).startsWith("utf8mb4_")) {
                    throw new IllegalArgumentException(String.format("wrong connection collation '%s' only utf8mb4 collation are accepted", this.connectionCollation));
                }
                if (!this.connectionCollation.matches("\\w+$")) {
                    throw new IllegalArgumentException(String.format("wrong connection collation '%s' name", this.connectionCollation));
                }
            }
        }
        this.validateIntegerFields();
    }
    
    private void validateIntegerFields() {
        final Field[] fields = Configuration.class.getDeclaredFields();
        try {
            for (final Field field : fields) {
                if (field.getType().equals(Integer.TYPE)) {
                    final int val = field.getInt(this);
                    if (val < 0) {
                        throw new IllegalArgumentException(String.format("Value for %s must be >= 1 (value is %s)", field.getName(), val));
                    }
                }
            }
        }
        catch (final IllegalAccessException ex) {}
    }
    
    public Builder toBuilder() {
        final Builder builder = new Builder().user(this.user).password(this.password).database(this.database).addresses((HostAddress[])((this.addresses == null) ? null : ((HostAddress[])this.addresses.toArray(new HostAddress[0])))).haMode(this.haMode).timezone(this.timezone).connectionTimeZone(this.connectionTimeZone).connectionCollation(this.connectionCollation).forceConnectionTimeZoneToSession(this.forceConnectionTimeZoneToSession).preserveInstants(this.preserveInstants).autocommit(this.autocommit).useMysqlMetadata(this.useMysqlMetadata).nullDatabaseMeansCurrent(this.nullDatabaseMeansCurrent).useCatalogTerm((this.useCatalogTerm == CatalogTerm.UseCatalog) ? "CATALOG" : "SCHEMA").createDatabaseIfNotExist(this.createDatabaseIfNotExist).useLocalSessionState(this.useLocalSessionState).returnMultiValuesGeneratedIds(this.returnMultiValuesGeneratedIds).jdbcCompliantTruncation(this.jdbcCompliantTruncation).permitRedirect(this.permitRedirect).pinGlobalTxToPhysicalConnection(this.pinGlobalTxToPhysicalConnection).permitNoResults(this.permitNoResults).transactionIsolation((this.transactionIsolation == null) ? null : this.transactionIsolation.getValue()).defaultFetchSize(this.defaultFetchSize).maxQuerySizeToLog(this.maxQuerySizeToLog).maxAllowedPacket(this.maxAllowedPacket).geometryDefaultType(this.geometryDefaultType).geometryDefaultType(this.geometryDefaultType).restrictedAuth(this.restrictedAuth).initSql(this.initSql).socketFactory(this.socketFactory).connectTimeout(this.connectTimeout).pipe(this.pipe).localSocket(this.localSocket).uuidAsString(this.uuidAsString).tcpKeepAlive(this.tcpKeepAlive).tcpKeepIdle(this.tcpKeepIdle).tcpKeepCount(this.tcpKeepCount).tcpKeepInterval(this.tcpKeepInterval).tcpAbortiveClose(this.tcpAbortiveClose).localSocketAddress(this.localSocketAddress).socketTimeout(this.socketTimeout).useReadAheadInput(this.useReadAheadInput).tlsSocketType(this.tlsSocketType).sslMode(this.sslMode.name()).serverSslCert(this.serverSslCert).keyStore(this.keyStore).trustStore(this.trustStore).keyStoreType(this.keyStoreType).keyStorePassword(this.keyStorePassword).trustStorePassword(this.trustStorePassword).keyPassword(this.keyPassword).trustStoreType(this.trustStoreType).enabledSslCipherSuites(this.enabledSslCipherSuites).enabledSslProtocolSuites(this.enabledSslProtocolSuites).fallbackToSystemKeyStore(this.fallbackToSystemKeyStore).fallbackToSystemTrustStore(this.fallbackToSystemTrustStore).allowMultiQueries(this.allowMultiQueries).allowLocalInfile(this.allowLocalInfile).useCompression(this.useCompression).useAffectedRows(this.useAffectedRows).useBulkStmts(this.useBulkStmts).useBulkStmtsForInserts(this.useBulkStmtsForInserts).disablePipeline(this.disablePipeline).cachePrepStmts(this.cachePrepStmts).prepStmtCacheSize(this.prepStmtCacheSize).useServerPrepStmts(this.useServerPrepStmts).credentialType((this.credentialType == null) ? null : this.credentialType.type()).sessionVariables(this.sessionVariables).connectionAttributes(this.connectionAttributes).servicePrincipalName(this.servicePrincipalName).blankTableNameMeta(this.blankTableNameMeta).disconnectOnExpiredPasswords(this.disconnectOnExpiredPasswords).tinyInt1isBit(this.tinyInt1isBit).transformedBitIsBoolean(this.transformedBitIsBoolean).yearIsDateType(this.yearIsDateType).dumpQueriesOnException(this.dumpQueriesOnException).includeInnodbStatusInDeadlockExceptions(this.includeInnodbStatusInDeadlockExceptions).includeThreadDumpInDeadlockExceptions(this.includeThreadDumpInDeadlockExceptions).retriesAllDown(this.retriesAllDown).galeraAllowedState(this.galeraAllowedState).transactionReplay(this.transactionReplay).transactionReplaySize(this.transactionReplaySize).pool(this.pool).poolName(this.poolName).maxPoolSize(this.maxPoolSize).minPoolSize(this.minPoolSize).maxIdleTime(this.maxIdleTime).registerJmxPool(this.registerJmxPool).poolValidMinDelay(this.poolValidMinDelay).useResetConnection(this.useResetConnection).serverRsaPublicKeyFile(this.serverRsaPublicKeyFile).allowPublicKeyRetrieval(this.allowPublicKeyRetrieval);
        builder._nonMappedOptions = this.nonMappedOptions;
        return builder;
    }
    
    public static boolean acceptsUrl(final String url) {
        return url != null && (url.startsWith("jdbc:mariadb:") || (url.startsWith("jdbc:mysql:") && url.contains("permitMysqlScheme")));
    }
    
    public static Configuration parse(final String url) throws SQLException {
        return parse(url, new Properties());
    }
    
    public static Configuration parse(final String url, final Properties prop) throws SQLException {
        if (acceptsUrl(url)) {
            return parseInternal(url, (prop == null) ? new Properties() : prop);
        }
        return null;
    }
    
    private static Configuration parseInternal(final String url, final Properties properties) throws SQLException {
        try {
            final Builder builder = new Builder();
            validateUrlFormat(url);
            final int separator = url.indexOf("//");
            builder.haMode(parseHaMode(url, separator));
            final String urlSecondPart = url.substring(separator + 2);
            final int posToSkip = skipComplexAddresses(urlSecondPart);
            final int dbIndex = urlSecondPart.indexOf("/", posToSkip);
            final int paramIndex = urlSecondPart.indexOf("?");
            String hostAddressesString;
            String additionalParameters;
            if ((dbIndex < paramIndex && dbIndex < 0) || (dbIndex > paramIndex && paramIndex > -1)) {
                hostAddressesString = urlSecondPart.substring(0, paramIndex);
                additionalParameters = urlSecondPart.substring(paramIndex);
            }
            else if (dbIndex < paramIndex || dbIndex > paramIndex) {
                hostAddressesString = urlSecondPart.substring(0, dbIndex);
                additionalParameters = urlSecondPart.substring(dbIndex);
            }
            else {
                hostAddressesString = urlSecondPart;
                additionalParameters = null;
            }
            if (additionalParameters != null) {
                processDatabaseAndParameters(additionalParameters, builder, properties);
            }
            else {
                builder.database(null);
            }
            mapPropertiesToOption(builder, properties);
            builder._addresses = HostAddress.parse(hostAddressesString, builder._haMode);
            return builder.build();
        }
        catch (final IllegalArgumentException i) {
            throw new SQLException("error parsing url: " + i.getMessage(), i);
        }
    }
    
    private static void validateUrlFormat(final String url) {
        final int separator = url.indexOf("//");
        if (separator == -1) {
            throw new IllegalArgumentException("url parsing error : '//' is not present in the url " + url);
        }
    }
    
    private static int skipComplexAddresses(final String urlSecondPart) {
        int posToSkip = 0;
        int skipPos;
        while ((skipPos = urlSecondPart.indexOf("address=(", posToSkip)) > -1) {
            int endingBraceIndex;
            for (posToSkip = urlSecondPart.indexOf(")", skipPos) + 1; urlSecondPart.startsWith("(", posToSkip); posToSkip = endingBraceIndex + 1) {
                endingBraceIndex = urlSecondPart.indexOf(")", posToSkip);
                if (endingBraceIndex == -1) {
                    break;
                }
            }
        }
        return posToSkip;
    }
    
    private static void processDatabaseAndParameters(final String additionalParameters, final Builder builder, final Properties properties) {
        final int optIndex = additionalParameters.indexOf("?");
        String database;
        if (optIndex < 0) {
            database = ((additionalParameters.length() > 1) ? additionalParameters.substring(1) : null);
        }
        else {
            database = extractDatabase(additionalParameters, optIndex);
            processUrlParameters(additionalParameters.substring(optIndex + 1), properties);
        }
        builder.database(database);
    }
    
    private static String extractDatabase(final String additionalParameters, final int optIndex) {
        if (optIndex == 0) {
            return null;
        }
        final String database = additionalParameters.substring(1, optIndex);
        return database.isEmpty() ? null : database;
    }
    
    private static void processUrlParameters(final String urlParameters, final Properties properties) {
        if (!urlParameters.isEmpty()) {
            final String[] split;
            final String[] parameters = split = urlParameters.split("&");
            for (final String parameter : split) {
                final int pos = parameter.indexOf(61);
                if (pos == -1) {
                    properties.setProperty(parameter, "");
                }
                else {
                    properties.setProperty(parameter.substring(0, pos), parameter.substring(pos + 1));
                }
            }
        }
    }
    
    private static void mapPropertiesToOption(final Builder builder, final Properties properties) {
        final Properties nonMappedOptions = new Properties();
        try {
            processProperties(builder, properties, nonMappedOptions);
            handleLegacySslSettings(builder, nonMappedOptions);
            builder._nonMappedOptions = nonMappedOptions;
        }
        catch (final ReflectiveOperationException e) {
            throw new IllegalArgumentException("Unexpected error while mapping properties", e);
        }
    }
    
    private static void processProperties(final Builder builder, final Properties properties, final Properties nonMappedOptions) throws ReflectiveOperationException {
        for (final Map.Entry<Object, Object> entry : properties.entrySet()) {
            final String realKey = getRealKey(entry.getKey().toString());
            final Object propertyValue = entry.getValue();
            if (propertyValue != null) {
                processProperty(builder, realKey, propertyValue, entry.getKey(), nonMappedOptions);
            }
        }
    }
    
    private static String getRealKey(final String key) {
        final String lowercaseKey = key.toLowerCase(Locale.ROOT);
        final String realKey = OptionAliases.OPTIONS_ALIASES.get(lowercaseKey);
        return (realKey != null) ? realKey : key;
    }
    
    private static void processProperty(final Builder builder, final String realKey, final Object propertyValue, final Object originalKey, final Properties nonMappedOptions) throws ReflectiveOperationException {
        boolean used = false;
        for (final Field field : Builder.class.getDeclaredFields()) {
            if (realKey.toLowerCase(Locale.ROOT).equals(field.getName().toLowerCase(Locale.ROOT))) {
                used = true;
                setFieldValue(builder, field, propertyValue, originalKey);
            }
        }
        if (!used) {
            nonMappedOptions.put(realKey, propertyValue);
        }
    }
    
    private static void setFieldValue(final Builder builder, final Field field, final Object propertyValue, final Object originalKey) throws ReflectiveOperationException {
        if (field.getGenericType().equals(String.class)) {
            handleStringField(builder, field, propertyValue);
        }
        else if (field.getGenericType().equals(Boolean.class)) {
            handleBooleanField(builder, field, propertyValue, originalKey);
        }
        else if (field.getGenericType().equals(Integer.class)) {
            handleIntegerField(builder, field, propertyValue, originalKey);
        }
    }
    
    private static void handleStringField(final Builder builder, final Field field, final Object value) throws ReflectiveOperationException {
        final String stringValue = value.toString();
        if (!stringValue.isEmpty()) {
            final Method method = Builder.class.getDeclaredMethod(field.getName(), String.class);
            method.invoke(builder, stringValue);
        }
    }
    
    private static void handleBooleanField(final Builder builder, final Field field, final Object value, final Object originalKey) throws ReflectiveOperationException {
        final Method method = Builder.class.getDeclaredMethod(field.getName(), Boolean.class);
        final String lowerCase = value.toString().toLowerCase();
        switch (lowerCase) {
            case "":
            case "1":
            case "true": {
                method.invoke(builder, Boolean.TRUE);
                break;
            }
            case "0":
            case "false": {
                method.invoke(builder, Boolean.FALSE);
                break;
            }
            default: {
                throw new IllegalArgumentException(String.format("Optional parameter %s must be boolean (true/false or 0/1) was '%s'", originalKey, value));
            }
        }
    }
    
    private static void handleIntegerField(final Builder builder, final Field field, final Object value, final Object originalKey) throws ReflectiveOperationException {
        try {
            final Method method = Builder.class.getDeclaredMethod(field.getName(), Integer.class);
            final Integer intValue = Integer.parseInt(value.toString());
            method.invoke(builder, intValue);
        }
        catch (final NumberFormatException e) {
            throw new IllegalArgumentException(String.format("Optional parameter %s must be Integer, was '%s'", originalKey, value));
        }
    }
    
    private static void handleLegacySslSettings(final Builder builder, final Properties nonMappedOptions) {
        if (isSet("useSsl", nonMappedOptions) || isSet("useSSL", nonMappedOptions)) {
            final Properties deprecatedDesc = new Properties();
            try (final InputStream inputStream = Driver.class.getClassLoader().getResourceAsStream("deprecated.properties")) {
                deprecatedDesc.load(inputStream);
                Configuration.logger.warn(deprecatedDesc.getProperty("useSsl"));
                if (isSet("trustServerCertificate", nonMappedOptions)) {
                    builder.sslMode("trust");
                    Configuration.logger.warn(deprecatedDesc.getProperty("trustServerCertificate"));
                }
                else if (isSet("disableSslHostnameVerification", nonMappedOptions)) {
                    Configuration.logger.warn(deprecatedDesc.getProperty("disableSslHostnameVerification"));
                    builder.sslMode("verify-ca");
                }
                else {
                    builder.sslMode("verify-full");
                }
            }
            catch (final IOException ex) {}
        }
    }
    
    private static boolean isSet(final String key, final Properties nonMappedOptions) {
        final String value = nonMappedOptions.getProperty(key);
        return value != null && (value.equals("1") || value.equals("true") || value.isEmpty());
    }
    
    private static HaMode parseHaMode(final String url, final int separator) {
        final int firstColonPos = url.indexOf(58);
        final int secondColonPos = url.indexOf(58, firstColonPos + 1);
        int thirdColonPos = url.indexOf(58, secondColonPos + 1);
        if (thirdColonPos > separator || thirdColonPos == -1) {
            if (secondColonPos == separator - 1) {
                return HaMode.NONE;
            }
            thirdColonPos = separator;
        }
        try {
            String haModeString = url.substring(secondColonPos + 1, thirdColonPos);
            if ("FAILOVER".equalsIgnoreCase(haModeString)) {
                haModeString = "LOADBALANCE";
            }
            return HaMode.from(haModeString);
        }
        catch (final IllegalArgumentException i) {
            throw new IllegalArgumentException("wrong failover parameter format in connection String " + url);
        }
    }
    
    public static String toConf(final String url) throws SQLException {
        final Configuration conf = parseInternal(url, new Properties());
        final Configuration defaultConf = parse("jdbc:mariadb://localhost/");
        final StringBuilder result = new StringBuilder();
        appendBasicConfiguration(result, conf);
        appendUnknownOptions(result, conf);
        appendNonDefaultOptions(result, conf, defaultConf);
        appendDefaultOptions(result, conf, defaultConf);
        return result.toString();
    }
    
    private static void appendBasicConfiguration(final StringBuilder sb, final Configuration conf) {
        sb.append("Configuration:\n * resulting Url : ").append(conf.initialUrl);
    }
    
    private static void appendUnknownOptions(final StringBuilder sb, final Configuration conf) {
        sb.append("\nUnknown options : ");
        if (conf.nonMappedOptions.isEmpty()) {
            sb.append("None\n");
            return;
        }
        conf.nonMappedOptions.entrySet().stream().map(entry -> {
            new AbstractMap.SimpleEntry(entry.getKey().toString(), (entry.getValue() != null) ? entry.getValue().toString() : "");
            return;
        }).sorted((Comparator<? super Object>)Map.Entry.comparingByKey()).forEach(entry -> sb.append("\n * ").append(entry.getKey()).append(" : ").append(entry.getValue()));
        sb.append("\n");
    }
    
    private static void appendNonDefaultOptions(final StringBuilder sb, final Configuration conf, final Configuration defaultConf) {
        try {
            final StringBuilder diffOpts = new StringBuilder();
            processFields(conf, defaultConf, new StringBuilder(), diffOpts);
            sb.append("\nNon default options : ");
            if (diffOpts.length() == 0) {
                sb.append("None\n");
            }
            else {
                sb.append((CharSequence)diffOpts);
            }
        }
        catch (final IllegalAccessException e) {
            throw new IllegalArgumentException("Error processing non-default options", e);
        }
    }
    
    private static void appendDefaultOptions(final StringBuilder sb, final Configuration conf, final Configuration defaultConf) {
        try {
            final StringBuilder defaultOpts = new StringBuilder();
            processFields(conf, defaultConf, defaultOpts, new StringBuilder());
            sb.append("\n\ndefault options :");
            if (defaultOpts.length() == 0) {
                sb.append("None\n");
            }
            else {
                sb.append((CharSequence)defaultOpts);
            }
        }
        catch (final IllegalAccessException e) {
            throw new IllegalArgumentException("Error processing default options", e);
        }
    }
    
    private static void processFields(final Configuration conf, final Configuration defaultConf, final StringBuilder defaultOpts, final StringBuilder diffOpts) throws IllegalAccessException {
        final Field[] fields = Configuration.class.getDeclaredFields();
        Arrays.sort(fields, Comparator.comparing((Function<? super Field, ? extends Comparable>)Field::getName));
        for (final Field field : fields) {
            if (!Configuration.PROPERTIES_TO_SKIP.contains(field.getName())) {
                final Object fieldValue = field.get(conf);
                final Object defaultValue = field.get(defaultConf);
                processField(field, fieldValue, defaultValue, defaultOpts, diffOpts);
            }
        }
    }
    
    private static void processField(final Field field, final Object fieldValue, final Object defaultValue, final StringBuilder defaultOpts, final StringBuilder diffOpts) {
        if (fieldValue == null) {
            appendNullField(field, defaultValue, defaultOpts, diffOpts);
            return;
        }
        if (field.getName().equals("haMode")) {
            appendHaModeField(field, fieldValue, defaultValue, defaultOpts, diffOpts);
            return;
        }
        final String simpleName;
        final String typeName = simpleName = fieldValue.getClass().getSimpleName();
        switch (simpleName) {
            case "String":
            case "Boolean":
            case "HaMode":
            case "TransactionIsolation":
            case "Integer":
            case "SslMode":
            case "CatalogTerm": {
                appendSimpleField(field, fieldValue, defaultValue, defaultOpts, diffOpts);
                break;
            }
            case "ArrayList": {
                appendListField(field, fieldValue, defaultValue, defaultOpts, diffOpts);
                break;
            }
            case "Properties":
            case "HashSet": {
                break;
            }
            default: {
                throw new IllegalArgumentException("Unexpected field type for: " + field.getName());
            }
        }
    }
    
    private static void appendNullField(final Field field, final Object defaultValue, final StringBuilder defaultOpts, final StringBuilder diffOpts) {
        final StringBuilder target = (defaultValue == null) ? defaultOpts : diffOpts;
        target.append("\n * ").append(field.getName()).append(" : null");
    }
    
    private static void appendHaModeField(final Field field, final Object fieldValue, final Object defaultValue, final StringBuilder defaultOpts, final StringBuilder diffOpts) {
        final StringBuilder target = Objects.equals(fieldValue, defaultValue) ? defaultOpts : diffOpts;
        target.append("\n * ").append(field.getName()).append(" : ").append(fieldValue);
    }
    
    private static void appendSimpleField(final Field field, final Object fieldValue, final Object defaultValue, final StringBuilder defaultOpts, final StringBuilder diffOpts) {
        final StringBuilder target = Objects.equals(fieldValue, defaultValue) ? defaultOpts : diffOpts;
        target.append("\n * ").append(field.getName()).append(" : ");
        if (Configuration.SENSITIVE_FIELDS.contains(field.getName())) {
            target.append("***");
        }
        else {
            target.append(fieldValue);
        }
    }
    
    private static void appendListField(final Field field, final Object fieldValue, final Object defaultValue, final StringBuilder defaultOpts, final StringBuilder diffOpts) {
        final StringBuilder target = Objects.equals(fieldValue.toString(), defaultValue.toString()) ? defaultOpts : diffOpts;
        target.append("\n * ").append(field.getName()).append(" : ").append(fieldValue);
    }
    
    protected static String buildUrl(final Configuration conf) {
        try {
            final StringBuilder urlBuilder = new StringBuilder("jdbc:mariadb:");
            appendHaModeIfPresent(urlBuilder, conf);
            appendHostAddresses(urlBuilder, conf);
            appendDatabase(urlBuilder, conf);
            appendConfigurationParameters(urlBuilder, conf);
            conf.loadCodecs();
            return urlBuilder.toString();
        }
        catch (final SecurityException s) {
            throw new IllegalArgumentException("Security too restrictive: " + s.getMessage());
        }
    }
    
    private static void appendHostAddresses(final StringBuilder sb, final Configuration conf) {
        sb.append("//");
        for (int i = 0; i < conf.addresses.size(); ++i) {
            if (i > 0) {
                sb.append(",");
            }
            appendHostAddress(sb, conf, conf.addresses.get(i), i);
        }
        sb.append("/");
    }
    
    private static void appendHostAddress(final StringBuilder sb, final Configuration conf, final HostAddress hostAddress, final int index) {
        final boolean useSimpleFormat = shouldUseSimpleHostFormat(conf, hostAddress, index);
        if (useSimpleFormat) {
            sb.append(hostAddress.host);
            if (hostAddress.port != 3306) {
                sb.append(":").append(hostAddress.port);
            }
        }
        else {
            sb.append(hostAddress);
        }
    }
    
    private static boolean shouldUseSimpleHostFormat(final Configuration conf, final HostAddress hostAddress, final int index) {
        return (conf.haMode == HaMode.NONE && hostAddress.primary) || (conf.haMode == HaMode.REPLICATION && ((index == 0 && hostAddress.primary) || (index != 0 && !hostAddress.primary)));
    }
    
    private static void appendDatabase(final StringBuilder sb, final Configuration conf) {
        if (conf.database != null) {
            sb.append(conf.database);
        }
    }
    
    private static void appendHaModeIfPresent(final StringBuilder sb, final Configuration conf) {
        if (conf.haMode != HaMode.NONE) {
            sb.append(conf.haMode.toString().toLowerCase(Locale.ROOT).replace("_", "-")).append(":");
        }
    }
    
    private static void appendConfigurationParameters(final StringBuilder sb, final Configuration conf) {
        try {
            final Configuration defaultConf = new Configuration(new Builder());
            final ParameterAppender paramAppender = new ParameterAppender(sb);
            for (final Field field : Configuration.class.getDeclaredFields()) {
                if (!Configuration.EXCLUDED_FIELDS.contains(field.getName())) {
                    final Object value = field.get(conf);
                    if (value != null) {
                        if (!(value instanceof Properties) || !((Properties)value).isEmpty()) {
                            appendFieldParameter(paramAppender, field, value, defaultConf);
                        }
                    }
                }
            }
        }
        catch (final IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }
    
    private static void appendFieldParameter(final ParameterAppender appender, final Field field, final Object value, final Configuration defaultConf) throws IllegalAccessException {
        if (Configuration.SECURE_FIELDS.contains(field.getName())) {
            appender.appendParameter(field.getName(), "***");
            return;
        }
        final Class<?> fieldType = field.getType();
        if (fieldType.equals(String.class)) {
            appendStringParameter(appender, field, value, defaultConf);
        }
        else if (fieldType.equals(Boolean.TYPE)) {
            appendBooleanParameter(appender, field, value, defaultConf);
        }
        else if (fieldType.equals(Integer.TYPE)) {
            appendIntParameter(appender, field, value, defaultConf);
        }
        else if (fieldType.equals(Properties.class)) {
            appendPropertiesParameter(appender, (Properties)value);
        }
        else if (fieldType.equals(CatalogTerm.class)) {
            appendCatalogTermParameter(appender, field, value, defaultConf);
        }
        else if (fieldType.equals(CredentialPlugin.class)) {
            appendCredentialPluginParameter(appender, field, value, defaultConf);
        }
        else {
            appendDefaultParameter(appender, field, value, defaultConf);
        }
    }
    
    private static void appendStringParameter(final ParameterAppender appender, final Field field, final Object value, final Configuration defaultConf) throws IllegalAccessException {
        final String defaultValue = (String)field.get(defaultConf);
        if (!value.equals(defaultValue)) {
            appender.appendParameter(field.getName(), (String)value);
        }
    }
    
    private static void appendBooleanParameter(final ParameterAppender appender, final Field field, final Object value, final Configuration defaultConf) throws IllegalAccessException {
        final boolean defaultValue = field.getBoolean(defaultConf);
        if (!value.equals(defaultValue)) {
            appender.appendParameter(field.getName(), value.toString());
        }
    }
    
    private static void appendIntParameter(final ParameterAppender appender, final Field field, final Object value, final Configuration defaultConf) {
        try {
            final int defaultValue = field.getInt(defaultConf);
            if (!value.equals(defaultValue)) {
                appender.appendParameter(field.getName(), value.toString());
            }
        }
        catch (final IllegalAccessException ex) {}
    }
    
    private static void appendPropertiesParameter(final ParameterAppender appender, final Properties props) {
        for (final Object key : props.keySet()) {
            appender.appendParameter(key.toString(), props.get(key).toString());
        }
    }
    
    private static void appendCatalogTermParameter(final ParameterAppender appender, final Field field, final Object value, final Configuration defaultConf) throws IllegalAccessException {
        final Object defaultValue = field.get(defaultConf);
        if (!value.equals(defaultValue)) {
            appender.appendParameter(field.getName(), "SCHEMA");
        }
    }
    
    private static void appendCredentialPluginParameter(final ParameterAppender appender, final Field field, final Object value, final Configuration defaultConf) throws IllegalAccessException {
        final Object defaultValue = field.get(defaultConf);
        if (!value.equals(defaultValue)) {
            appender.appendParameter(field.getName(), ((CredentialPlugin)value).type());
        }
    }
    
    private static void appendDefaultParameter(final ParameterAppender appender, final Field field, final Object value, final Configuration defaultConf) throws IllegalAccessException {
        final Object defaultValue = field.get(defaultConf);
        if (!value.equals(defaultValue)) {
            appender.appendParameter(field.getName(), value.toString());
        }
    }
    
    private static String nullOrEmpty(final String val) {
        return (val == null || val.isEmpty()) ? null : val;
    }
    
    public Configuration clone(final String username, final String password) {
        return this.toBuilder().user((username != null && username.isEmpty()) ? null : username).password((password != null && password.isEmpty()) ? null : password).build();
    }
    
    public boolean havePrimaryHostOnly() {
        for (final HostAddress hostAddress : this.addresses) {
            if (!hostAddress.primary) {
                return false;
            }
        }
        return true;
    }
    
    public String database() {
        return this.database;
    }
    
    public List<HostAddress> addresses() {
        return this.addresses;
    }
    
    public HaMode haMode() {
        return this.haMode;
    }
    
    public CredentialPlugin credentialPlugin() {
        return this.credentialType;
    }
    
    public String user() {
        return this.user;
    }
    
    public String password() {
        return this.password;
    }
    
    public String initialUrl() {
        return this.initialUrl;
    }
    
    public String serverSslCert() {
        return this.serverSslCert;
    }
    
    public String keyStore() {
        return this.keyStore;
    }
    
    public String trustStore() {
        return this.trustStore;
    }
    
    public String keyStorePassword() {
        return this.keyStorePassword;
    }
    
    public String trustStorePassword() {
        return this.trustStorePassword;
    }
    
    public String keyPassword() {
        return this.keyPassword;
    }
    
    public String keyStoreType() {
        return this.keyStoreType;
    }
    
    public String trustStoreType() {
        return this.trustStoreType;
    }
    
    public String enabledSslProtocolSuites() {
        return this.enabledSslProtocolSuites;
    }
    
    public String credentialType() {
        return (this.credentialType == null) ? null : this.credentialType.type();
    }
    
    public boolean fallbackToSystemKeyStore() {
        return this.fallbackToSystemKeyStore;
    }
    
    public boolean fallbackToSystemTrustStore() {
        return this.fallbackToSystemTrustStore;
    }
    
    public String socketFactory() {
        return this.socketFactory;
    }
    
    public int connectTimeout() {
        return this.connectTimeout;
    }
    
    public Configuration connectTimeout(final int connectTimeout) {
        this.connectTimeout = connectTimeout;
        return this;
    }
    
    public String pipe() {
        return this.pipe;
    }
    
    public String localSocket() {
        return this.localSocket;
    }
    
    public boolean tcpKeepAlive() {
        return this.tcpKeepAlive;
    }
    
    public boolean uuidAsString() {
        return this.uuidAsString;
    }
    
    public int tcpKeepIdle() {
        return this.tcpKeepIdle;
    }
    
    public int tcpKeepCount() {
        return this.tcpKeepCount;
    }
    
    public int tcpKeepInterval() {
        return this.tcpKeepInterval;
    }
    
    public boolean tcpAbortiveClose() {
        return this.tcpAbortiveClose;
    }
    
    public String localSocketAddress() {
        return this.localSocketAddress;
    }
    
    public int socketTimeout() {
        return this.socketTimeout;
    }
    
    public boolean allowMultiQueries() {
        return this.allowMultiQueries;
    }
    
    public boolean allowLocalInfile() {
        return this.allowLocalInfile;
    }
    
    public boolean useCompression() {
        return this.useCompression;
    }
    
    public boolean blankTableNameMeta() {
        return this.blankTableNameMeta;
    }
    
    public boolean disconnectOnExpiredPasswords() {
        return this.disconnectOnExpiredPasswords;
    }
    
    public SslMode sslMode() {
        return this.sslMode;
    }
    
    public TransactionIsolation transactionIsolation() {
        return this.transactionIsolation;
    }
    
    public String enabledSslCipherSuites() {
        return this.enabledSslCipherSuites;
    }
    
    public String sessionVariables() {
        return this.sessionVariables;
    }
    
    public boolean tinyInt1isBit() {
        return this.tinyInt1isBit;
    }
    
    public boolean transformedBitIsBoolean() {
        return this.transformedBitIsBoolean;
    }
    
    public boolean yearIsDateType() {
        return this.yearIsDateType;
    }
    
    public String timezone() {
        return this.timezone;
    }
    
    public String connectionTimeZone() {
        return this.connectionTimeZone;
    }
    
    public String connectionCollation() {
        return this.connectionCollation;
    }
    
    public Boolean forceConnectionTimeZoneToSession() {
        return this.forceConnectionTimeZoneToSession;
    }
    
    public boolean preserveInstants() {
        return this.preserveInstants;
    }
    
    public boolean dumpQueriesOnException() {
        return this.dumpQueriesOnException;
    }
    
    public int prepStmtCacheSize() {
        return this.prepStmtCacheSize;
    }
    
    public boolean useAffectedRows() {
        return this.useAffectedRows;
    }
    
    public boolean useServerPrepStmts() {
        return this.useServerPrepStmts;
    }
    
    public String connectionAttributes() {
        return this.connectionAttributes;
    }
    
    public boolean useBulkStmts() {
        return this.useBulkStmts;
    }
    
    public boolean useBulkStmtsForInserts() {
        return this.useBulkStmtsForInserts;
    }
    
    public boolean disablePipeline() {
        return this.disablePipeline;
    }
    
    public Boolean autocommit() {
        return this.autocommit;
    }
    
    public boolean useMysqlMetadata() {
        return this.useMysqlMetadata;
    }
    
    public boolean nullDatabaseMeansCurrent() {
        return this.nullDatabaseMeansCurrent;
    }
    
    public CatalogTerm useCatalogTerm() {
        return this.useCatalogTerm;
    }
    
    public boolean createDatabaseIfNotExist() {
        return this.createDatabaseIfNotExist;
    }
    
    public boolean useLocalSessionState() {
        return this.useLocalSessionState;
    }
    
    public boolean returnMultiValuesGeneratedIds() {
        return this.returnMultiValuesGeneratedIds;
    }
    
    public boolean jdbcCompliantTruncation() {
        return this.jdbcCompliantTruncation;
    }
    
    public boolean permitRedirect() {
        return this.permitRedirect;
    }
    
    public boolean pinGlobalTxToPhysicalConnection() {
        return this.pinGlobalTxToPhysicalConnection;
    }
    
    public boolean permitNoResults() {
        return this.permitNoResults;
    }
    
    public boolean includeInnodbStatusInDeadlockExceptions() {
        return this.includeInnodbStatusInDeadlockExceptions;
    }
    
    public boolean includeThreadDumpInDeadlockExceptions() {
        return this.includeThreadDumpInDeadlockExceptions;
    }
    
    public String servicePrincipalName() {
        return this.servicePrincipalName;
    }
    
    public int defaultFetchSize() {
        return this.defaultFetchSize;
    }
    
    public Properties nonMappedOptions() {
        return this.nonMappedOptions;
    }
    
    public String tlsSocketType() {
        return this.tlsSocketType;
    }
    
    public int maxQuerySizeToLog() {
        return this.maxQuerySizeToLog;
    }
    
    public Integer maxAllowedPacket() {
        return this.maxAllowedPacket;
    }
    
    public int retriesAllDown() {
        return this.retriesAllDown;
    }
    
    public String galeraAllowedState() {
        return this.galeraAllowedState;
    }
    
    public boolean pool() {
        return this.pool;
    }
    
    public String poolName() {
        return this.poolName;
    }
    
    public int maxPoolSize() {
        return this.maxPoolSize;
    }
    
    public int minPoolSize() {
        return this.minPoolSize;
    }
    
    public int maxIdleTime() {
        return this.maxIdleTime;
    }
    
    public boolean registerJmxPool() {
        return this.registerJmxPool;
    }
    
    public int poolValidMinDelay() {
        return this.poolValidMinDelay;
    }
    
    public boolean useResetConnection() {
        return this.useResetConnection;
    }
    
    public String serverRsaPublicKeyFile() {
        return this.serverRsaPublicKeyFile;
    }
    
    public boolean allowPublicKeyRetrieval() {
        return this.allowPublicKeyRetrieval;
    }
    
    public boolean useReadAheadInput() {
        return this.useReadAheadInput;
    }
    
    public boolean cachePrepStmts() {
        return this.cachePrepStmts;
    }
    
    public boolean transactionReplay() {
        return this.transactionReplay;
    }
    
    public int transactionReplaySize() {
        return this.transactionReplaySize;
    }
    
    public String geometryDefaultType() {
        return this.geometryDefaultType;
    }
    
    public String restrictedAuth() {
        return this.restrictedAuth;
    }
    
    public String initSql() {
        return this.initSql;
    }
    
    public Codec<?>[] codecs() {
        return this.codecs;
    }
    
    @Override
    public String toString() {
        return this.initialUrl;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Configuration that = (Configuration)o;
        if (this.password == null) {
            return this.initialUrl.equals(that.initialUrl) && that.password == null;
        }
        return this.initialUrl.equals(that.initialUrl) && this.password.equals(that.password);
    }
    
    private void loadCodecs() {
        final ServiceLoader<Codec> loader = (ServiceLoader<Codec>)ServiceLoader.load(Codec.class, Configuration.class.getClassLoader());
        final List<Codec<?>> result = new ArrayList<Codec<?>>();
        final Iterator<Codec> iterator = loader.iterator();
        final List<Codec<?>> obj = result;
        Objects.requireNonNull((ArrayList)obj);
        iterator.forEachRemaining(obj::add);
        this.codecs = result.toArray(new Codec[0]);
    }
    
    @Override
    public int hashCode() {
        return this.initialUrl.hashCode();
    }
    
    static {
        logger = Loggers.getLogger(Configuration.class);
        (EXCLUDED_FIELDS = new HashSet<String>()).add("database");
        Configuration.EXCLUDED_FIELDS.add("haMode");
        Configuration.EXCLUDED_FIELDS.add("$jacocoData");
        Configuration.EXCLUDED_FIELDS.add("addresses");
        (SECURE_FIELDS = new HashSet<String>()).add("password");
        Configuration.SECURE_FIELDS.add("keyStorePassword");
        Configuration.SECURE_FIELDS.add("trustStorePassword");
        (PROPERTIES_TO_SKIP = new HashSet<String>()).add("initialUrl");
        Configuration.PROPERTIES_TO_SKIP.add("logger");
        Configuration.PROPERTIES_TO_SKIP.add("codecs");
        Configuration.PROPERTIES_TO_SKIP.add("$jacocoData");
        Configuration.PROPERTIES_TO_SKIP.add("CATALOG_TERM");
        Configuration.PROPERTIES_TO_SKIP.add("SCHEMA_TERM");
        (SENSITIVE_FIELDS = new HashSet<String>()).add("password");
        Configuration.SENSITIVE_FIELDS.add("keyStorePassword");
        Configuration.SENSITIVE_FIELDS.add("trustStorePassword");
    }
    
    private static class ParameterAppender
    {
        private final StringBuilder sb;
        private boolean first;
        
        ParameterAppender(final StringBuilder sb) {
            this.first = true;
            this.sb = sb;
        }
        
        void appendParameter(final String name, final String value) {
            this.sb.append(this.first ? '?' : '&').append(name).append('=').append(value);
            this.first = false;
        }
    }
    
    public static final class Builder implements Cloneable
    {
        private Properties _nonMappedOptions;
        private HaMode _haMode;
        private List<HostAddress> _addresses;
        private String user;
        private String password;
        private String database;
        private String timezone;
        private String connectionTimeZone;
        private String connectionCollation;
        private Boolean forceConnectionTimeZoneToSession;
        private Boolean preserveInstants;
        private Boolean autocommit;
        private Boolean useMysqlMetadata;
        private Boolean nullDatabaseMeansCurrent;
        private String useCatalogTerm;
        private Boolean createDatabaseIfNotExist;
        private Boolean useLocalSessionState;
        private Boolean returnMultiValuesGeneratedIds;
        private Boolean jdbcCompliantTruncation;
        private Boolean permitRedirect;
        private Boolean pinGlobalTxToPhysicalConnection;
        private Boolean permitNoResults;
        private Integer defaultFetchSize;
        private Integer maxQuerySizeToLog;
        private Integer maxAllowedPacket;
        private String geometryDefaultType;
        private String restrictedAuth;
        private String initSql;
        private String transactionIsolation;
        private String socketFactory;
        private Integer connectTimeout;
        private String pipe;
        private String localSocket;
        private Boolean tcpKeepAlive;
        private Boolean uuidAsString;
        private Integer tcpKeepIdle;
        private Integer tcpKeepCount;
        private Integer tcpKeepInterval;
        private Boolean tcpAbortiveClose;
        private String localSocketAddress;
        private Integer socketTimeout;
        private Boolean useReadAheadInput;
        private String tlsSocketType;
        private String sslMode;
        private String serverSslCert;
        private String keyStore;
        private String trustStore;
        private String keyStorePassword;
        private String trustStorePassword;
        private String keyPassword;
        private String keyStoreType;
        private String trustStoreType;
        private String enabledSslCipherSuites;
        private String enabledSslProtocolSuites;
        private Boolean fallbackToSystemKeyStore;
        private Boolean fallbackToSystemTrustStore;
        private Boolean allowMultiQueries;
        private Boolean allowLocalInfile;
        private Boolean useCompression;
        private Boolean useAffectedRows;
        private Boolean useBulkStmts;
        private Boolean useBulkStmtsForInserts;
        private Boolean disablePipeline;
        private Boolean cachePrepStmts;
        private Integer prepStmtCacheSize;
        private Boolean useServerPrepStmts;
        private String credentialType;
        private String sessionVariables;
        private String connectionAttributes;
        private String servicePrincipalName;
        private Boolean disconnectOnExpiredPasswords;
        private Boolean blankTableNameMeta;
        private Boolean tinyInt1isBit;
        private Boolean transformedBitIsBoolean;
        private Boolean yearIsDateType;
        private Boolean dumpQueriesOnException;
        private Boolean includeInnodbStatusInDeadlockExceptions;
        private Boolean includeThreadDumpInDeadlockExceptions;
        private Integer retriesAllDown;
        private String galeraAllowedState;
        private Boolean transactionReplay;
        private Integer transactionReplaySize;
        private Boolean pool;
        private String poolName;
        private Integer maxPoolSize;
        private Integer minPoolSize;
        private Integer maxIdleTime;
        private Boolean registerJmxPool;
        private Integer poolValidMinDelay;
        private Boolean useResetConnection;
        private String serverRsaPublicKeyFile;
        private Boolean allowPublicKeyRetrieval;
        
        public Builder() {
            this._addresses = new ArrayList<HostAddress>();
        }
        
        public Builder user(final String user) {
            this.user = nullOrEmpty(user);
            return this;
        }
        
        public Builder serverSslCert(final String serverSslCert) {
            this.serverSslCert = nullOrEmpty(serverSslCert);
            return this;
        }
        
        public Builder keyStore(final String keyStore) {
            this.keyStore = nullOrEmpty(keyStore);
            return this;
        }
        
        public Builder trustStore(final String trustStore) {
            this.trustStore = nullOrEmpty(trustStore);
            return this;
        }
        
        public Builder keyStorePassword(final String keyStorePassword) {
            this.keyStorePassword = nullOrEmpty(keyStorePassword);
            return this;
        }
        
        public Builder trustStorePassword(final String trustStorePassword) {
            this.trustStorePassword = nullOrEmpty(trustStorePassword);
            return this;
        }
        
        public Builder keyPassword(final String keyPassword) {
            this.keyPassword = nullOrEmpty(keyPassword);
            return this;
        }
        
        public Builder keyStoreType(final String keyStoreType) {
            this.keyStoreType = nullOrEmpty(keyStoreType);
            return this;
        }
        
        public Builder trustStoreType(final String trustStoreType) {
            this.trustStoreType = nullOrEmpty(trustStoreType);
            return this;
        }
        
        public Builder password(final String password) {
            this.password = nullOrEmpty(password);
            return this;
        }
        
        public Builder enabledSslProtocolSuites(final String enabledSslProtocolSuites) {
            this.enabledSslProtocolSuites = nullOrEmpty(enabledSslProtocolSuites);
            return this;
        }
        
        public Builder fallbackToSystemKeyStore(final Boolean fallbackToSystemKeyStore) {
            this.fallbackToSystemKeyStore = fallbackToSystemKeyStore;
            return this;
        }
        
        public Builder fallbackToSystemTrustStore(final Boolean fallbackToSystemTrustStore) {
            this.fallbackToSystemTrustStore = fallbackToSystemTrustStore;
            return this;
        }
        
        public Builder database(final String database) {
            this.database = database;
            return this;
        }
        
        public Builder haMode(final HaMode haMode) {
            this._haMode = haMode;
            return this;
        }
        
        public Builder addHost(final String host, final int port) {
            this._addresses.add(HostAddress.from(nullOrEmpty(host), port));
            return this;
        }
        
        public Builder addHost(final String host, final int port, final String sslMode) {
            this._addresses.add(HostAddress.from(nullOrEmpty(host), port, sslMode));
            return this;
        }
        
        public Builder addHost(final String host, final int port, final boolean master) {
            this._addresses.add(HostAddress.from(nullOrEmpty(host), port, master));
            return this;
        }
        
        public Builder addHost(final String host, final int port, final boolean master, final String sslMode) {
            this._addresses.add(HostAddress.from(nullOrEmpty(host), port, master, sslMode));
            return this;
        }
        
        public Builder addPipeHost(final String pipe) {
            this._addresses.add(HostAddress.pipe(pipe));
            return this;
        }
        
        public Builder addLocalSocketHost(final String localSocket) {
            this._addresses.add(HostAddress.localSocket(localSocket));
            return this;
        }
        
        public Builder addresses(final HostAddress... hostAddress) {
            (this._addresses = new ArrayList<HostAddress>()).addAll(Arrays.asList(hostAddress));
            return this;
        }
        
        public Builder addresses(final List<HostAddress> hostAddress) {
            this._addresses.addAll(hostAddress);
            return this;
        }
        
        public Builder socketFactory(final String socketFactory) {
            this.socketFactory = socketFactory;
            return this;
        }
        
        public Builder connectTimeout(final Integer connectTimeout) {
            this.connectTimeout = connectTimeout;
            return this;
        }
        
        public Builder pipe(final String pipe) {
            this.pipe = nullOrEmpty(pipe);
            return this;
        }
        
        public Builder localSocket(final String localSocket) {
            this.localSocket = nullOrEmpty(localSocket);
            return this;
        }
        
        public Builder tcpKeepAlive(final Boolean tcpKeepAlive) {
            this.tcpKeepAlive = tcpKeepAlive;
            return this;
        }
        
        public Builder uuidAsString(final Boolean uuidAsString) {
            this.uuidAsString = uuidAsString;
            return this;
        }
        
        public Builder tcpKeepIdle(final Integer tcpKeepIdle) {
            this.tcpKeepIdle = tcpKeepIdle;
            return this;
        }
        
        public Builder tcpKeepCount(final Integer tcpKeepCount) {
            this.tcpKeepCount = tcpKeepCount;
            return this;
        }
        
        public Builder tcpKeepInterval(final Integer tcpKeepInterval) {
            this.tcpKeepInterval = tcpKeepInterval;
            return this;
        }
        
        public Builder tcpAbortiveClose(final Boolean tcpAbortiveClose) {
            this.tcpAbortiveClose = tcpAbortiveClose;
            return this;
        }
        
        public Builder geometryDefaultType(final String geometryDefault) {
            this.geometryDefaultType = nullOrEmpty(geometryDefault);
            return this;
        }
        
        public Builder restrictedAuth(final String restrictedAuth) {
            this.restrictedAuth = restrictedAuth;
            return this;
        }
        
        public Builder initSql(final String initSql) {
            this.initSql = initSql;
            return this;
        }
        
        public Builder localSocketAddress(final String localSocketAddress) {
            this.localSocketAddress = nullOrEmpty(localSocketAddress);
            return this;
        }
        
        public Builder socketTimeout(final Integer socketTimeout) {
            this.socketTimeout = socketTimeout;
            return this;
        }
        
        public Builder allowMultiQueries(final Boolean allowMultiQueries) {
            this.allowMultiQueries = allowMultiQueries;
            return this;
        }
        
        public Builder allowLocalInfile(final Boolean allowLocalInfile) {
            this.allowLocalInfile = allowLocalInfile;
            return this;
        }
        
        public Builder useCompression(final Boolean useCompression) {
            this.useCompression = useCompression;
            return this;
        }
        
        public Builder blankTableNameMeta(final Boolean blankTableNameMeta) {
            this.blankTableNameMeta = blankTableNameMeta;
            return this;
        }
        
        public Builder disconnectOnExpiredPasswords(final Boolean disconnectOnExpiredPasswords) {
            this.disconnectOnExpiredPasswords = disconnectOnExpiredPasswords;
            return this;
        }
        
        public Builder credentialType(final String credentialType) {
            this.credentialType = nullOrEmpty(credentialType);
            return this;
        }
        
        public Builder sslMode(final String sslMode) {
            this.sslMode = sslMode;
            return this;
        }
        
        public Builder transactionIsolation(final String transactionIsolation) {
            this.transactionIsolation = nullOrEmpty(transactionIsolation);
            return this;
        }
        
        public Builder enabledSslCipherSuites(final String enabledSslCipherSuites) {
            this.enabledSslCipherSuites = nullOrEmpty(enabledSslCipherSuites);
            return this;
        }
        
        public Builder sessionVariables(final String sessionVariables) {
            this.sessionVariables = nullOrEmpty(sessionVariables);
            return this;
        }
        
        public Builder tinyInt1isBit(final Boolean tinyInt1isBit) {
            this.tinyInt1isBit = tinyInt1isBit;
            return this;
        }
        
        public Builder transformedBitIsBoolean(final Boolean transformedBitIsBoolean) {
            this.transformedBitIsBoolean = transformedBitIsBoolean;
            return this;
        }
        
        public Builder yearIsDateType(final Boolean yearIsDateType) {
            this.yearIsDateType = yearIsDateType;
            return this;
        }
        
        public Builder timezone(final String timezone) {
            this.timezone = nullOrEmpty(timezone);
            return this;
        }
        
        public Builder connectionTimeZone(final String connectionTimeZone) {
            this.connectionTimeZone = nullOrEmpty(connectionTimeZone);
            return this;
        }
        
        public Builder connectionCollation(final String connectionCollation) {
            this.connectionCollation = nullOrEmpty(connectionCollation);
            return this;
        }
        
        public Builder forceConnectionTimeZoneToSession(final Boolean forceConnectionTimeZoneToSession) {
            this.forceConnectionTimeZoneToSession = forceConnectionTimeZoneToSession;
            return this;
        }
        
        public Builder preserveInstants(final Boolean preserveInstants) {
            this.preserveInstants = preserveInstants;
            return this;
        }
        
        public Builder dumpQueriesOnException(final Boolean dumpQueriesOnException) {
            this.dumpQueriesOnException = dumpQueriesOnException;
            return this;
        }
        
        public Builder prepStmtCacheSize(final Integer prepStmtCacheSize) {
            this.prepStmtCacheSize = prepStmtCacheSize;
            return this;
        }
        
        public Builder useAffectedRows(final Boolean useAffectedRows) {
            this.useAffectedRows = useAffectedRows;
            return this;
        }
        
        public Builder useServerPrepStmts(final Boolean useServerPrepStmts) {
            this.useServerPrepStmts = useServerPrepStmts;
            return this;
        }
        
        public Builder connectionAttributes(final String connectionAttributes) {
            this.connectionAttributes = nullOrEmpty(connectionAttributes);
            return this;
        }
        
        public Builder useBulkStmts(final Boolean useBulkStmts) {
            this.useBulkStmts = useBulkStmts;
            return this;
        }
        
        public Builder useBulkStmtsForInserts(final Boolean useBulkStmtsForInserts) {
            this.useBulkStmtsForInserts = useBulkStmtsForInserts;
            return this;
        }
        
        public Builder disablePipeline(final Boolean disablePipeline) {
            this.disablePipeline = disablePipeline;
            return this;
        }
        
        public Builder autocommit(final Boolean autocommit) {
            this.autocommit = autocommit;
            return this;
        }
        
        public Builder useMysqlMetadata(final Boolean useMysqlMetadata) {
            this.useMysqlMetadata = useMysqlMetadata;
            return this;
        }
        
        public Builder nullDatabaseMeansCurrent(final Boolean nullDatabaseMeansCurrent) {
            this.nullDatabaseMeansCurrent = nullDatabaseMeansCurrent;
            return this;
        }
        
        public Builder useCatalogTerm(final String useCatalogTerm) {
            this.useCatalogTerm = useCatalogTerm;
            return this;
        }
        
        public Builder createDatabaseIfNotExist(final Boolean createDatabaseIfNotExist) {
            this.createDatabaseIfNotExist = createDatabaseIfNotExist;
            return this;
        }
        
        public Builder useLocalSessionState(final Boolean useLocalSessionState) {
            this.useLocalSessionState = useLocalSessionState;
            return this;
        }
        
        public Builder returnMultiValuesGeneratedIds(final Boolean returnMultiValuesGeneratedIds) {
            this.returnMultiValuesGeneratedIds = returnMultiValuesGeneratedIds;
            return this;
        }
        
        public Builder jdbcCompliantTruncation(final Boolean jdbcCompliantTruncation) {
            this.jdbcCompliantTruncation = jdbcCompliantTruncation;
            return this;
        }
        
        public Builder permitRedirect(final Boolean permitRedirect) {
            this.permitRedirect = permitRedirect;
            return this;
        }
        
        public Builder pinGlobalTxToPhysicalConnection(final Boolean pinGlobalTxToPhysicalConnection) {
            this.pinGlobalTxToPhysicalConnection = pinGlobalTxToPhysicalConnection;
            return this;
        }
        
        public Builder permitNoResults(final Boolean permitNoResults) {
            this.permitNoResults = permitNoResults;
            return this;
        }
        
        public Builder includeInnodbStatusInDeadlockExceptions(final Boolean includeInnodbStatusInDeadlockExceptions) {
            this.includeInnodbStatusInDeadlockExceptions = includeInnodbStatusInDeadlockExceptions;
            return this;
        }
        
        public Builder includeThreadDumpInDeadlockExceptions(final Boolean includeThreadDumpInDeadlockExceptions) {
            this.includeThreadDumpInDeadlockExceptions = includeThreadDumpInDeadlockExceptions;
            return this;
        }
        
        public Builder servicePrincipalName(final String servicePrincipalName) {
            this.servicePrincipalName = nullOrEmpty(servicePrincipalName);
            return this;
        }
        
        public Builder defaultFetchSize(final Integer defaultFetchSize) {
            this.defaultFetchSize = defaultFetchSize;
            return this;
        }
        
        public Builder tlsSocketType(final String tlsSocketType) {
            this.tlsSocketType = nullOrEmpty(tlsSocketType);
            return this;
        }
        
        public Builder maxQuerySizeToLog(final Integer maxQuerySizeToLog) {
            this.maxQuerySizeToLog = maxQuerySizeToLog;
            return this;
        }
        
        public Builder maxAllowedPacket(final Integer maxAllowedPacket) {
            this.maxAllowedPacket = maxAllowedPacket;
            return this;
        }
        
        public Builder retriesAllDown(final Integer retriesAllDown) {
            this.retriesAllDown = retriesAllDown;
            return this;
        }
        
        public Builder galeraAllowedState(final String galeraAllowedState) {
            this.galeraAllowedState = nullOrEmpty(galeraAllowedState);
            return this;
        }
        
        public Builder pool(final Boolean pool) {
            this.pool = pool;
            return this;
        }
        
        public Builder poolName(final String poolName) {
            this.poolName = nullOrEmpty(poolName);
            return this;
        }
        
        public Builder maxPoolSize(final Integer maxPoolSize) {
            this.maxPoolSize = maxPoolSize;
            return this;
        }
        
        public Builder minPoolSize(final Integer minPoolSize) {
            this.minPoolSize = minPoolSize;
            return this;
        }
        
        public Builder maxIdleTime(final Integer maxIdleTime) {
            this.maxIdleTime = maxIdleTime;
            return this;
        }
        
        public Builder registerJmxPool(final Boolean registerJmxPool) {
            this.registerJmxPool = registerJmxPool;
            return this;
        }
        
        public Builder poolValidMinDelay(final Integer poolValidMinDelay) {
            this.poolValidMinDelay = poolValidMinDelay;
            return this;
        }
        
        public Builder useResetConnection(final Boolean useResetConnection) {
            this.useResetConnection = useResetConnection;
            return this;
        }
        
        public Builder serverRsaPublicKeyFile(final String serverRsaPublicKeyFile) {
            this.serverRsaPublicKeyFile = nullOrEmpty(serverRsaPublicKeyFile);
            return this;
        }
        
        public Builder allowPublicKeyRetrieval(final Boolean allowPublicKeyRetrieval) {
            this.allowPublicKeyRetrieval = allowPublicKeyRetrieval;
            return this;
        }
        
        public Builder useReadAheadInput(final Boolean useReadAheadInput) {
            this.useReadAheadInput = useReadAheadInput;
            return this;
        }
        
        public Builder cachePrepStmts(final Boolean cachePrepStmts) {
            this.cachePrepStmts = cachePrepStmts;
            return this;
        }
        
        public Builder transactionReplay(final Boolean transactionReplay) {
            this.transactionReplay = transactionReplay;
            return this;
        }
        
        public Builder transactionReplaySize(final Integer transactionReplaySize) {
            this.transactionReplaySize = transactionReplaySize;
            return this;
        }
        
        public Configuration build() {
            final Configuration conf = new Configuration(this, null);
            conf.initialUrl = Configuration.buildUrl(conf);
            return conf;
        }
    }
}
