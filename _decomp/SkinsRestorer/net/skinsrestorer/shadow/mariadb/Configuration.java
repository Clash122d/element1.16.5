// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb;

import java.util.Collection;
import net.skinsrestorer.shadow.mariadb.util.log.Loggers;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.ServiceLoader;
import java.util.Objects;
import java.util.function.Function;
import java.util.Comparator;
import java.util.Arrays;
import java.util.Map;
import java.io.InputStream;
import java.io.IOException;
import java.util.Locale;
import net.skinsrestorer.shadow.mariadb.util.options.OptionAliases;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.sql.SQLException;
import net.skinsrestorer.shadow.mariadb.plugin.credential.CredentialPluginLoader;
import java.sql.DriverManager;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;
import net.skinsrestorer.shadow.mariadb.plugin.CredentialPlugin;
import net.skinsrestorer.shadow.mariadb.export.SslMode;
import net.skinsrestorer.shadow.mariadb.util.constants.CatalogTerm;
import java.util.Properties;
import net.skinsrestorer.shadow.mariadb.export.HaMode;
import java.util.List;
import net.skinsrestorer.shadow.mariadb.util.log.Logger;

public class Configuration
{
    private static final Logger logger;
    private String user;
    private String password;
    private String database;
    private List<HostAddress> addresses;
    private HaMode haMode;
    private String initialUrl;
    private Properties nonMappedOptions;
    private String timezone;
    private Boolean autocommit;
    private boolean useMysqlMetadata;
    private CatalogTerm useCatalogTerm;
    private boolean createDatabaseIfNotExist;
    private boolean useLocalSessionState;
    private boolean returnMultiValuesGeneratedIds;
    private TransactionIsolation transactionIsolation;
    private int defaultFetchSize;
    private int maxQuerySizeToLog;
    private Integer maxAllowedPacket;
    private String geometryDefaultType;
    private String restrictedAuth;
    private String initSql;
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
    private String keyStorePassword;
    private String keyPassword;
    private String keyStoreType;
    private String trustStoreType;
    private String enabledSslCipherSuites;
    private String enabledSslProtocolSuites;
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
    
    private Configuration() {
        this.user = null;
        this.password = null;
        this.database = null;
        this.addresses = null;
        this.haMode = HaMode.NONE;
        this.initialUrl = null;
        this.nonMappedOptions = null;
        this.timezone = null;
        this.autocommit = null;
        this.useMysqlMetadata = false;
        this.useCatalogTerm = CatalogTerm.UseCatalog;
        this.createDatabaseIfNotExist = false;
        this.useLocalSessionState = false;
        this.returnMultiValuesGeneratedIds = false;
        this.transactionIsolation = null;
        this.defaultFetchSize = 0;
        this.maxQuerySizeToLog = 1024;
        this.maxAllowedPacket = null;
        this.geometryDefaultType = null;
        this.restrictedAuth = null;
        this.initSql = null;
        this.socketFactory = null;
        this.connectTimeout = ((DriverManager.getLoginTimeout() > 0) ? (DriverManager.getLoginTimeout() * 1000) : 30000);
        this.pipe = null;
        this.localSocket = null;
        this.uuidAsString = false;
        this.tcpKeepAlive = true;
        this.tcpKeepIdle = 0;
        this.tcpKeepCount = 0;
        this.tcpKeepInterval = 0;
        this.tcpAbortiveClose = false;
        this.localSocketAddress = null;
        this.socketTimeout = 0;
        this.useReadAheadInput = false;
        this.tlsSocketType = null;
        this.sslMode = SslMode.DISABLE;
        this.serverSslCert = null;
        this.keyStore = null;
        this.keyStorePassword = null;
        this.keyPassword = null;
        this.keyStoreType = null;
        this.trustStoreType = null;
        this.enabledSslCipherSuites = null;
        this.enabledSslProtocolSuites = null;
        this.allowMultiQueries = false;
        this.allowLocalInfile = true;
        this.useCompression = false;
        this.useAffectedRows = false;
        this.useBulkStmts = false;
        this.useBulkStmtsForInserts = true;
        this.disablePipeline = false;
        this.cachePrepStmts = true;
        this.prepStmtCacheSize = 250;
        this.useServerPrepStmts = false;
        this.credentialType = null;
        this.sessionVariables = null;
        this.connectionAttributes = null;
        this.servicePrincipalName = null;
        this.blankTableNameMeta = false;
        this.tinyInt1isBit = true;
        this.transformedBitIsBoolean = true;
        this.yearIsDateType = true;
        this.dumpQueriesOnException = false;
        this.includeInnodbStatusInDeadlockExceptions = false;
        this.includeThreadDumpInDeadlockExceptions = false;
        this.retriesAllDown = 120;
        this.galeraAllowedState = null;
        this.transactionReplay = false;
        this.transactionReplaySize = 64;
        this.pool = false;
        this.poolName = null;
        this.maxPoolSize = 8;
        this.minPoolSize = 8;
        this.maxIdleTime = 600000;
        this.registerJmxPool = true;
        this.poolValidMinDelay = 1000;
        this.useResetConnection = false;
        this.serverRsaPublicKeyFile = null;
        this.allowPublicKeyRetrieval = false;
        this.codecs = null;
    }
    
    private Configuration(final String user, final String password, final String database, final List<HostAddress> addresses, final HaMode haMode, final Properties nonMappedOptions, final String timezone, final Boolean autocommit, final boolean useMysqlMetadata, final CatalogTerm useCatalogTerm, final boolean createDatabaseIfNotExist, final boolean useLocalSessionState, final boolean returnMultiValuesGeneratedIds, final TransactionIsolation transactionIsolation, final int defaultFetchSize, final int maxQuerySizeToLog, final Integer maxAllowedPacket, final String geometryDefaultType, final String restrictedAuth, final String initSql, final String socketFactory, final int connectTimeout, final String pipe, final String localSocket, final boolean tcpKeepAlive, final boolean uuidAsString, final int tcpKeepIdle, final int tcpKeepCount, final int tcpKeepInterval, final boolean tcpAbortiveClose, final String localSocketAddress, final int socketTimeout, final boolean useReadAheadInput, final String tlsSocketType, final SslMode sslMode, final String serverSslCert, final String keyStore, final String keyStorePassword, final String keyPassword, final String keyStoreType, final String trustStoreType, final String enabledSslCipherSuites, final String enabledSslProtocolSuites, final boolean allowMultiQueries, final boolean allowLocalInfile, final boolean useCompression, final boolean useAffectedRows, final boolean useBulkStmts, final boolean useBulkStmtsForInserts, final boolean disablePipeline, final boolean cachePrepStmts, final int prepStmtCacheSize, final boolean useServerPrepStmts, final CredentialPlugin credentialType, final String sessionVariables, final String connectionAttributes, final String servicePrincipalName, final boolean blankTableNameMeta, final boolean tinyInt1isBit, final boolean transformedBitIsBoolean, final boolean yearIsDateType, final boolean dumpQueriesOnException, final boolean includeInnodbStatusInDeadlockExceptions, final boolean includeThreadDumpInDeadlockExceptions, final int retriesAllDown, final String galeraAllowedState, final boolean transactionReplay, final int transactionReplaySize, final boolean pool, final String poolName, final int maxPoolSize, final int minPoolSize, final int maxIdleTime, final boolean registerJmxPool, final int poolValidMinDelay, final boolean useResetConnection, final String serverRsaPublicKeyFile, final boolean allowPublicKeyRetrieval) {
        this.user = null;
        this.password = null;
        this.database = null;
        this.addresses = null;
        this.haMode = HaMode.NONE;
        this.initialUrl = null;
        this.nonMappedOptions = null;
        this.timezone = null;
        this.autocommit = null;
        this.useMysqlMetadata = false;
        this.useCatalogTerm = CatalogTerm.UseCatalog;
        this.createDatabaseIfNotExist = false;
        this.useLocalSessionState = false;
        this.returnMultiValuesGeneratedIds = false;
        this.transactionIsolation = null;
        this.defaultFetchSize = 0;
        this.maxQuerySizeToLog = 1024;
        this.maxAllowedPacket = null;
        this.geometryDefaultType = null;
        this.restrictedAuth = null;
        this.initSql = null;
        this.socketFactory = null;
        this.connectTimeout = ((DriverManager.getLoginTimeout() > 0) ? (DriverManager.getLoginTimeout() * 1000) : 30000);
        this.pipe = null;
        this.localSocket = null;
        this.uuidAsString = false;
        this.tcpKeepAlive = true;
        this.tcpKeepIdle = 0;
        this.tcpKeepCount = 0;
        this.tcpKeepInterval = 0;
        this.tcpAbortiveClose = false;
        this.localSocketAddress = null;
        this.socketTimeout = 0;
        this.useReadAheadInput = false;
        this.tlsSocketType = null;
        this.sslMode = SslMode.DISABLE;
        this.serverSslCert = null;
        this.keyStore = null;
        this.keyStorePassword = null;
        this.keyPassword = null;
        this.keyStoreType = null;
        this.trustStoreType = null;
        this.enabledSslCipherSuites = null;
        this.enabledSslProtocolSuites = null;
        this.allowMultiQueries = false;
        this.allowLocalInfile = true;
        this.useCompression = false;
        this.useAffectedRows = false;
        this.useBulkStmts = false;
        this.useBulkStmtsForInserts = true;
        this.disablePipeline = false;
        this.cachePrepStmts = true;
        this.prepStmtCacheSize = 250;
        this.useServerPrepStmts = false;
        this.credentialType = null;
        this.sessionVariables = null;
        this.connectionAttributes = null;
        this.servicePrincipalName = null;
        this.blankTableNameMeta = false;
        this.tinyInt1isBit = true;
        this.transformedBitIsBoolean = true;
        this.yearIsDateType = true;
        this.dumpQueriesOnException = false;
        this.includeInnodbStatusInDeadlockExceptions = false;
        this.includeThreadDumpInDeadlockExceptions = false;
        this.retriesAllDown = 120;
        this.galeraAllowedState = null;
        this.transactionReplay = false;
        this.transactionReplaySize = 64;
        this.pool = false;
        this.poolName = null;
        this.maxPoolSize = 8;
        this.minPoolSize = 8;
        this.maxIdleTime = 600000;
        this.registerJmxPool = true;
        this.poolValidMinDelay = 1000;
        this.useResetConnection = false;
        this.serverRsaPublicKeyFile = null;
        this.allowPublicKeyRetrieval = false;
        this.codecs = null;
        this.user = user;
        this.password = password;
        this.database = database;
        this.addresses = addresses;
        this.haMode = haMode;
        this.nonMappedOptions = nonMappedOptions;
        this.timezone = timezone;
        this.autocommit = autocommit;
        this.useMysqlMetadata = useMysqlMetadata;
        this.useCatalogTerm = useCatalogTerm;
        this.createDatabaseIfNotExist = createDatabaseIfNotExist;
        this.returnMultiValuesGeneratedIds = returnMultiValuesGeneratedIds;
        this.useLocalSessionState = useLocalSessionState;
        this.transactionIsolation = transactionIsolation;
        this.defaultFetchSize = defaultFetchSize;
        this.maxQuerySizeToLog = maxQuerySizeToLog;
        this.maxAllowedPacket = maxAllowedPacket;
        this.geometryDefaultType = geometryDefaultType;
        this.restrictedAuth = restrictedAuth;
        this.initSql = initSql;
        this.socketFactory = socketFactory;
        this.connectTimeout = connectTimeout;
        this.pipe = pipe;
        this.localSocket = localSocket;
        this.tcpKeepAlive = tcpKeepAlive;
        this.uuidAsString = uuidAsString;
        this.tcpKeepIdle = tcpKeepIdle;
        this.tcpKeepCount = tcpKeepCount;
        this.tcpKeepInterval = tcpKeepInterval;
        this.tcpAbortiveClose = tcpAbortiveClose;
        this.localSocketAddress = localSocketAddress;
        this.socketTimeout = socketTimeout;
        this.useReadAheadInput = useReadAheadInput;
        this.tlsSocketType = tlsSocketType;
        this.sslMode = sslMode;
        this.serverSslCert = serverSslCert;
        this.keyStore = keyStore;
        this.keyStorePassword = keyStorePassword;
        this.keyPassword = keyPassword;
        this.keyStoreType = keyStoreType;
        this.trustStoreType = trustStoreType;
        this.enabledSslCipherSuites = enabledSslCipherSuites;
        this.enabledSslProtocolSuites = enabledSslProtocolSuites;
        this.allowMultiQueries = allowMultiQueries;
        this.allowLocalInfile = allowLocalInfile;
        this.useCompression = useCompression;
        this.useAffectedRows = useAffectedRows;
        this.useBulkStmts = useBulkStmts;
        this.useBulkStmtsForInserts = useBulkStmtsForInserts;
        this.disablePipeline = disablePipeline;
        this.cachePrepStmts = cachePrepStmts;
        this.prepStmtCacheSize = prepStmtCacheSize;
        this.useServerPrepStmts = useServerPrepStmts;
        this.credentialType = credentialType;
        this.sessionVariables = sessionVariables;
        this.connectionAttributes = connectionAttributes;
        this.servicePrincipalName = servicePrincipalName;
        this.blankTableNameMeta = blankTableNameMeta;
        this.tinyInt1isBit = tinyInt1isBit;
        this.transformedBitIsBoolean = transformedBitIsBoolean;
        this.yearIsDateType = yearIsDateType;
        this.dumpQueriesOnException = dumpQueriesOnException;
        this.includeInnodbStatusInDeadlockExceptions = includeInnodbStatusInDeadlockExceptions;
        this.includeThreadDumpInDeadlockExceptions = includeThreadDumpInDeadlockExceptions;
        this.retriesAllDown = retriesAllDown;
        this.galeraAllowedState = galeraAllowedState;
        this.transactionReplay = transactionReplay;
        this.transactionReplaySize = transactionReplaySize;
        this.pool = pool;
        this.poolName = poolName;
        this.maxPoolSize = maxPoolSize;
        this.minPoolSize = minPoolSize;
        this.maxIdleTime = maxIdleTime;
        this.registerJmxPool = registerJmxPool;
        this.poolValidMinDelay = poolValidMinDelay;
        this.useResetConnection = useResetConnection;
        this.serverRsaPublicKeyFile = serverRsaPublicKeyFile;
        this.allowPublicKeyRetrieval = allowPublicKeyRetrieval;
        this.initialUrl = buildUrl(this);
    }
    
    private Configuration(final String database, final List<HostAddress> addresses, final HaMode haMode, final String user, final String password, final String enabledSslProtocolSuites, final String socketFactory, final Integer connectTimeout, final String pipe, final String localSocket, final Boolean tcpKeepAlive, final Boolean uuidAsString, final Integer tcpKeepIdle, final Integer tcpKeepCount, final Integer tcpKeepInterval, final Boolean tcpAbortiveClose, final String localSocketAddress, final Integer socketTimeout, final Boolean allowMultiQueries, final Boolean allowLocalInfile, final Boolean useCompression, final Boolean blankTableNameMeta, final String credentialType, final String sslMode, final String transactionIsolation, final String enabledSslCipherSuites, final String sessionVariables, final Boolean tinyInt1isBit, final Boolean transformedBitIsBoolean, final Boolean yearIsDateType, final String timezone, final Boolean dumpQueriesOnException, final Integer prepStmtCacheSize, final Boolean useAffectedRows, final Boolean useServerPrepStmts, final String connectionAttributes, final Boolean useBulkStmts, final Boolean useBulkStmtsForInserts, final Boolean disablePipeline, final Boolean autocommit, final Boolean useMysqlMetadata, final String useCatalogTerm, final Boolean createDatabaseIfNotExist, final Boolean useLocalSessionState, final Boolean returnMultiValuesGeneratedIds, final Boolean includeInnodbStatusInDeadlockExceptions, final Boolean includeThreadDumpInDeadlockExceptions, final String servicePrincipalName, final Integer defaultFetchSize, final String tlsSocketType, final Integer maxQuerySizeToLog, final Integer maxAllowedPacket, final Integer retriesAllDown, final String galeraAllowedState, final Boolean pool, final String poolName, final Integer maxPoolSize, final Integer minPoolSize, final Integer maxIdleTime, final Boolean registerJmxPool, final Integer poolValidMinDelay, final Boolean useResetConnection, final String serverRsaPublicKeyFile, final Boolean allowPublicKeyRetrieval, final String serverSslCert, final String keyStore, final String keyStorePassword, final String keyPassword, final String keyStoreType, final String trustStoreType, final Boolean useReadAheadInput, final Boolean cachePrepStmts, final Boolean transactionReplay, final Integer transactionReplaySize, final String geometryDefaultType, final String restrictedAuth, final String initSql, final Properties nonMappedOptions) throws SQLException {
        this.user = null;
        this.password = null;
        this.database = null;
        this.addresses = null;
        this.haMode = HaMode.NONE;
        this.initialUrl = null;
        this.nonMappedOptions = null;
        this.timezone = null;
        this.autocommit = null;
        this.useMysqlMetadata = false;
        this.useCatalogTerm = CatalogTerm.UseCatalog;
        this.createDatabaseIfNotExist = false;
        this.useLocalSessionState = false;
        this.returnMultiValuesGeneratedIds = false;
        this.transactionIsolation = null;
        this.defaultFetchSize = 0;
        this.maxQuerySizeToLog = 1024;
        this.maxAllowedPacket = null;
        this.geometryDefaultType = null;
        this.restrictedAuth = null;
        this.initSql = null;
        this.socketFactory = null;
        this.connectTimeout = ((DriverManager.getLoginTimeout() > 0) ? (DriverManager.getLoginTimeout() * 1000) : 30000);
        this.pipe = null;
        this.localSocket = null;
        this.uuidAsString = false;
        this.tcpKeepAlive = true;
        this.tcpKeepIdle = 0;
        this.tcpKeepCount = 0;
        this.tcpKeepInterval = 0;
        this.tcpAbortiveClose = false;
        this.localSocketAddress = null;
        this.socketTimeout = 0;
        this.useReadAheadInput = false;
        this.tlsSocketType = null;
        this.sslMode = SslMode.DISABLE;
        this.serverSslCert = null;
        this.keyStore = null;
        this.keyStorePassword = null;
        this.keyPassword = null;
        this.keyStoreType = null;
        this.trustStoreType = null;
        this.enabledSslCipherSuites = null;
        this.enabledSslProtocolSuites = null;
        this.allowMultiQueries = false;
        this.allowLocalInfile = true;
        this.useCompression = false;
        this.useAffectedRows = false;
        this.useBulkStmts = false;
        this.useBulkStmtsForInserts = true;
        this.disablePipeline = false;
        this.cachePrepStmts = true;
        this.prepStmtCacheSize = 250;
        this.useServerPrepStmts = false;
        this.credentialType = null;
        this.sessionVariables = null;
        this.connectionAttributes = null;
        this.servicePrincipalName = null;
        this.blankTableNameMeta = false;
        this.tinyInt1isBit = true;
        this.transformedBitIsBoolean = true;
        this.yearIsDateType = true;
        this.dumpQueriesOnException = false;
        this.includeInnodbStatusInDeadlockExceptions = false;
        this.includeThreadDumpInDeadlockExceptions = false;
        this.retriesAllDown = 120;
        this.galeraAllowedState = null;
        this.transactionReplay = false;
        this.transactionReplaySize = 64;
        this.pool = false;
        this.poolName = null;
        this.maxPoolSize = 8;
        this.minPoolSize = 8;
        this.maxIdleTime = 600000;
        this.registerJmxPool = true;
        this.poolValidMinDelay = 1000;
        this.useResetConnection = false;
        this.serverRsaPublicKeyFile = null;
        this.allowPublicKeyRetrieval = false;
        this.codecs = null;
        this.database = database;
        this.addresses = addresses;
        this.nonMappedOptions = nonMappedOptions;
        if (haMode != null) {
            this.haMode = haMode;
        }
        this.credentialType = CredentialPluginLoader.get(credentialType);
        this.user = user;
        this.password = password;
        this.enabledSslProtocolSuites = enabledSslProtocolSuites;
        this.socketFactory = socketFactory;
        if (connectTimeout != null) {
            this.connectTimeout = connectTimeout;
        }
        this.pipe = pipe;
        this.localSocket = localSocket;
        if (tcpKeepAlive != null) {
            this.tcpKeepAlive = tcpKeepAlive;
        }
        if (uuidAsString != null) {
            this.uuidAsString = uuidAsString;
        }
        if (tcpKeepIdle != null) {
            this.tcpKeepIdle = tcpKeepIdle;
        }
        if (tcpKeepCount != null) {
            this.tcpKeepCount = tcpKeepCount;
        }
        if (tcpKeepInterval != null) {
            this.tcpKeepInterval = tcpKeepInterval;
        }
        if (tcpAbortiveClose != null) {
            this.tcpAbortiveClose = tcpAbortiveClose;
        }
        this.localSocketAddress = localSocketAddress;
        if (socketTimeout != null) {
            this.socketTimeout = socketTimeout;
        }
        if (allowMultiQueries != null) {
            this.allowMultiQueries = allowMultiQueries;
        }
        if (allowLocalInfile != null) {
            this.allowLocalInfile = allowLocalInfile;
        }
        if (useCompression != null) {
            this.useCompression = useCompression;
        }
        if (blankTableNameMeta != null) {
            this.blankTableNameMeta = blankTableNameMeta;
        }
        if (this.credentialType != null && this.credentialType.mustUseSsl() && (sslMode == null || SslMode.from(sslMode) == SslMode.DISABLE)) {
            this.sslMode = SslMode.VERIFY_FULL;
        }
        else {
            this.sslMode = ((sslMode != null) ? SslMode.from(sslMode) : SslMode.DISABLE);
        }
        if (transactionIsolation != null) {
            this.transactionIsolation = TransactionIsolation.from(transactionIsolation);
        }
        this.enabledSslCipherSuites = enabledSslCipherSuites;
        this.sessionVariables = sessionVariables;
        if (tinyInt1isBit != null) {
            this.tinyInt1isBit = tinyInt1isBit;
        }
        if (transformedBitIsBoolean != null) {
            this.transformedBitIsBoolean = transformedBitIsBoolean;
        }
        if (yearIsDateType != null) {
            this.yearIsDateType = yearIsDateType;
        }
        this.timezone = timezone;
        if (dumpQueriesOnException != null) {
            this.dumpQueriesOnException = dumpQueriesOnException;
        }
        if (prepStmtCacheSize != null) {
            this.prepStmtCacheSize = prepStmtCacheSize;
        }
        if (useAffectedRows != null) {
            this.useAffectedRows = useAffectedRows;
        }
        if (useServerPrepStmts != null) {
            this.useServerPrepStmts = useServerPrepStmts;
        }
        this.connectionAttributes = connectionAttributes;
        if (useBulkStmts != null) {
            this.useBulkStmts = useBulkStmts;
        }
        if (useBulkStmtsForInserts != null) {
            this.useBulkStmtsForInserts = useBulkStmtsForInserts;
        }
        if (disablePipeline != null) {
            this.disablePipeline = disablePipeline;
        }
        if (autocommit != null) {
            this.autocommit = autocommit;
        }
        if (useMysqlMetadata != null) {
            this.useMysqlMetadata = useMysqlMetadata;
        }
        if (useCatalogTerm != null) {
            if (!"CATALOG".equalsIgnoreCase(useCatalogTerm) && !"SCHEMA".equalsIgnoreCase(useCatalogTerm)) {
                throw new IllegalArgumentException("useCatalogTerm can only have CATALOG/SCHEMA value, current set value is " + useCatalogTerm);
            }
            this.useCatalogTerm = ("CATALOG".equalsIgnoreCase(useCatalogTerm) ? CatalogTerm.UseCatalog : CatalogTerm.UseSchema);
        }
        if (createDatabaseIfNotExist != null) {
            this.createDatabaseIfNotExist = createDatabaseIfNotExist;
        }
        if (useLocalSessionState != null) {
            this.useLocalSessionState = useLocalSessionState;
        }
        if (returnMultiValuesGeneratedIds != null) {
            this.returnMultiValuesGeneratedIds = returnMultiValuesGeneratedIds;
        }
        if (includeInnodbStatusInDeadlockExceptions != null) {
            this.includeInnodbStatusInDeadlockExceptions = includeInnodbStatusInDeadlockExceptions;
        }
        if (includeThreadDumpInDeadlockExceptions != null) {
            this.includeThreadDumpInDeadlockExceptions = includeThreadDumpInDeadlockExceptions;
        }
        if (servicePrincipalName != null) {
            this.servicePrincipalName = servicePrincipalName;
        }
        if (defaultFetchSize != null) {
            this.defaultFetchSize = defaultFetchSize;
        }
        if (tlsSocketType != null) {
            this.tlsSocketType = tlsSocketType;
        }
        if (maxQuerySizeToLog != null) {
            this.maxQuerySizeToLog = maxQuerySizeToLog;
        }
        if (maxAllowedPacket != null) {
            this.maxAllowedPacket = maxAllowedPacket;
        }
        if (retriesAllDown != null) {
            this.retriesAllDown = retriesAllDown;
        }
        if (galeraAllowedState != null) {
            this.galeraAllowedState = galeraAllowedState;
        }
        if (pool != null) {
            this.pool = pool;
        }
        if (poolName != null) {
            this.poolName = poolName;
        }
        if (maxPoolSize != null) {
            this.maxPoolSize = maxPoolSize;
        }
        if (minPoolSize != null) {
            this.minPoolSize = minPoolSize;
        }
        else {
            this.minPoolSize = this.maxPoolSize;
        }
        if (maxIdleTime != null) {
            this.maxIdleTime = maxIdleTime;
        }
        if (registerJmxPool != null) {
            this.registerJmxPool = registerJmxPool;
        }
        if (poolValidMinDelay != null) {
            this.poolValidMinDelay = poolValidMinDelay;
        }
        if (useResetConnection != null) {
            this.useResetConnection = useResetConnection;
        }
        if (serverRsaPublicKeyFile != null) {
            this.serverRsaPublicKeyFile = serverRsaPublicKeyFile;
        }
        if (allowPublicKeyRetrieval != null) {
            this.allowPublicKeyRetrieval = allowPublicKeyRetrieval;
        }
        if (useReadAheadInput != null) {
            this.useReadAheadInput = useReadAheadInput;
        }
        if (cachePrepStmts != null) {
            this.cachePrepStmts = cachePrepStmts;
        }
        if (transactionReplay != null) {
            this.transactionReplay = transactionReplay;
        }
        if (transactionReplaySize != null) {
            this.transactionReplaySize = transactionReplaySize;
        }
        if (geometryDefaultType != null) {
            this.geometryDefaultType = geometryDefaultType;
        }
        if (restrictedAuth != null) {
            this.restrictedAuth = restrictedAuth;
        }
        if (initSql != null) {
            this.initSql = initSql;
        }
        if (serverSslCert != null) {
            this.serverSslCert = serverSslCert;
        }
        if (keyStore != null) {
            this.keyStore = keyStore;
        }
        if (keyStorePassword != null) {
            this.keyStorePassword = keyStorePassword;
        }
        if (keyPassword != null) {
            this.keyPassword = keyPassword;
        }
        if (keyStoreType != null) {
            this.keyStoreType = keyStoreType;
        }
        if (trustStoreType != null) {
            this.trustStoreType = trustStoreType;
        }
        boolean first = true;
        for (final HostAddress host : addresses) {
            final boolean primary = haMode != HaMode.REPLICATION || first;
            if (host.primary == null) {
                host.primary = primary;
            }
            first = false;
        }
        final Field[] fields = Configuration.class.getDeclaredFields();
        try {
            for (final Field field : fields) {
                if (field.getType().equals(Integer.TYPE)) {
                    final int val = field.getInt(this);
                    if (val < 0) {
                        throw new SQLException(String.format("Value for %s must be >= 1 (value is %s)", field.getName(), val));
                    }
                }
            }
        }
        catch (final IllegalArgumentException | IllegalAccessException ex) {}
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
            final int separator = url.indexOf("//");
            if (separator == -1) {
                throw new IllegalArgumentException("url parsing error : '//' is not present in the url " + url);
            }
            builder.haMode(parseHaMode(url, separator));
            final String urlSecondPart = url.substring(separator + 2);
            final int dbIndex = urlSecondPart.indexOf("/");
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
                final int optIndex = additionalParameters.indexOf("?");
                String database;
                if (optIndex < 0) {
                    database = ((additionalParameters.length() > 1) ? additionalParameters.substring(1) : null);
                }
                else {
                    if (optIndex == 0) {
                        database = null;
                    }
                    else {
                        database = additionalParameters.substring(1, optIndex);
                        if (database.isEmpty()) {
                            database = null;
                        }
                    }
                    final String urlParameters = additionalParameters.substring(optIndex + 1);
                    if (urlParameters != null && !urlParameters.isEmpty()) {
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
                builder.database(database);
            }
            else {
                builder.database(null);
            }
            mapPropertiesToOption(builder, properties);
            builder._addresses = HostAddress.parse(hostAddressesString, builder._haMode);
            return builder.build();
        }
        catch (final IllegalArgumentException i) {
            throw new SQLException("error parsing url : " + i.getMessage(), i);
        }
    }
    
    private static void mapPropertiesToOption(final Builder builder, final Properties properties) {
        final Properties nonMappedOptions = new Properties();
        try {
            for (final Object keyObj : properties.keySet()) {
                String realKey = OptionAliases.OPTIONS_ALIASES.get(keyObj.toString().toLowerCase(Locale.ROOT));
                if (realKey == null) {
                    realKey = keyObj.toString();
                }
                final Object propertyValue = properties.get(keyObj);
                if (propertyValue != null && realKey != null) {
                    boolean used = false;
                    for (final Field field : Builder.class.getDeclaredFields()) {
                        if (realKey.toLowerCase(Locale.ROOT).equals(field.getName().toLowerCase(Locale.ROOT))) {
                            field.setAccessible(true);
                            used = true;
                            if (field.getGenericType().equals(String.class) && !propertyValue.toString().isEmpty()) {
                                field.set(builder, propertyValue);
                            }
                            else if (field.getGenericType().equals(Boolean.class)) {
                                final String lowerCase = propertyValue.toString().toLowerCase();
                                switch (lowerCase) {
                                    case "":
                                    case "1":
                                    case "true": {
                                        field.set(builder, Boolean.TRUE);
                                        break;
                                    }
                                    case "0":
                                    case "false": {
                                        field.set(builder, Boolean.FALSE);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalArgumentException(String.format("Optional parameter %s must be boolean (true/false or 0/1) was '%s'", keyObj, propertyValue));
                                    }
                                }
                            }
                            else if (field.getGenericType().equals(Integer.class)) {
                                try {
                                    final Integer value = Integer.parseInt(propertyValue.toString());
                                    field.set(builder, value);
                                }
                                catch (final NumberFormatException n) {
                                    throw new IllegalArgumentException(String.format("Optional parameter %s must be Integer, was '%s'", keyObj, propertyValue));
                                }
                            }
                        }
                    }
                    if (used) {
                        continue;
                    }
                    nonMappedOptions.put(realKey, propertyValue);
                }
            }
            if (isSet("useSsl", nonMappedOptions) || isSet("useSSL", nonMappedOptions)) {
                final Properties deprecatedDesc = new Properties();
                try (final InputStream inputStream = Driver.class.getClassLoader().getResourceAsStream("deprecated.properties")) {
                    deprecatedDesc.load(inputStream);
                }
                catch (final IOException ex) {}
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
        }
        catch (final IllegalAccessException | SecurityException s) {
            throw new IllegalArgumentException("Unexpected error", s);
        }
        builder._nonMappedOptions = nonMappedOptions;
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
        final StringBuilder sb = new StringBuilder();
        final StringBuilder sbUnknownOpts = new StringBuilder();
        if (conf.nonMappedOptions.isEmpty()) {
            sbUnknownOpts.append("None");
        }
        else {
            for (final Map.Entry<Object, Object> entry : conf.nonMappedOptions.entrySet()) {
                sbUnknownOpts.append("\n * ").append(entry.getKey()).append(" : ").append(entry.getValue());
            }
        }
        sb.append("Configuration:").append("\n * resulting Url : ").append(conf.initialUrl).append("\nUnknown options : ").append((CharSequence)sbUnknownOpts).append("\n").append("\nNon default options : ");
        final Configuration defaultConf = parse("jdbc:mariadb://localhost/");
        final StringBuilder sbDefaultOpts = new StringBuilder();
        final StringBuilder sbDifferentOpts = new StringBuilder();
        try {
            final List<String> propertyToSkip = Arrays.asList("initialUrl", "logger", "codecs", "$jacocoData");
            final Field[] fields = Configuration.class.getDeclaredFields();
            Arrays.sort(fields, Comparator.comparing((Function<? super Field, ? extends Comparable>)Field::getName));
            for (final Field field : fields) {
                if (!propertyToSkip.contains(field.getName())) {
                    final Object fieldValue = field.get(conf);
                    if (fieldValue == null) {
                        (Objects.equals(fieldValue, field.get(defaultConf)) ? sbDefaultOpts : sbDifferentOpts).append("\n * ").append(field.getName()).append(" : ").append(fieldValue);
                    }
                    else if (field.getName().equals("haMode")) {
                        (Objects.equals(fieldValue, field.get(defaultConf)) ? sbDefaultOpts : sbDifferentOpts).append("\n * ").append(field.getName()).append(" : ").append(fieldValue);
                    }
                    else {
                        final String simpleName = fieldValue.getClass().getSimpleName();
                        switch (simpleName) {
                            case "String":
                            case "Boolean":
                            case "HaMode":
                            case "TransactionIsolation":
                            case "Integer":
                            case "SslMode":
                            case "CatalogTerm": {
                                (Objects.equals(fieldValue, field.get(defaultConf)) ? sbDefaultOpts : sbDifferentOpts).append("\n * ").append(field.getName()).append(" : ").append(fieldValue);
                                break;
                            }
                            case "ArrayList": {
                                (Objects.equals(fieldValue.toString(), field.get(defaultConf).toString()) ? sbDefaultOpts : sbDifferentOpts).append("\n * ").append(field.getName()).append(" : ").append(fieldValue);
                                break;
                            }
                            case "Properties": {
                                break;
                            }
                            default: {
                                throw new IllegalArgumentException("field type not expected for fields " + field.getName());
                            }
                        }
                    }
                }
            }
            final String diff = sbDifferentOpts.toString();
            if (diff.isEmpty()) {
                sb.append("None\n");
            }
            else {
                sb.append(diff);
            }
            sb.append("\n\ndefault options :");
            final String same = sbDefaultOpts.toString();
            if (same.isEmpty()) {
                sb.append("None\n");
            }
            else {
                sb.append(same);
            }
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            throw new IllegalArgumentException("Wrong parsing", e);
        }
        return sb.toString();
    }
    
    protected static String buildUrl(final Configuration conf) {
        final Configuration defaultConf = new Configuration();
        final StringBuilder sb = new StringBuilder();
        sb.append("jdbc:mariadb:");
        if (conf.haMode != HaMode.NONE) {
            sb.append(conf.haMode.toString().toLowerCase(Locale.ROOT)).append(":");
        }
        sb.append("//");
        for (int i = 0; i < conf.addresses.size(); ++i) {
            final HostAddress hostAddress = conf.addresses.get(i);
            if (i > 0) {
                sb.append(",");
            }
            if ((conf.haMode == HaMode.NONE && hostAddress.primary) || (conf.haMode == HaMode.REPLICATION && ((i == 0 && hostAddress.primary) || (i != 0 && !hostAddress.primary)))) {
                sb.append(hostAddress.host);
                if (hostAddress.port != 3306) {
                    sb.append(":").append(hostAddress.port);
                }
            }
            else {
                sb.append("address=(host=").append(hostAddress.host).append(")").append("(port=").append(hostAddress.port).append(")");
                sb.append("(type=").append(hostAddress.primary ? "primary" : "replica").append(")");
            }
        }
        sb.append("/");
        if (conf.database != null) {
            sb.append(conf.database);
        }
        try {
            boolean first = true;
            final Field[] declaredFields;
            final Field[] fields = declaredFields = Configuration.class.getDeclaredFields();
            for (final Field field : declaredFields) {
                if (!"database".equals(field.getName()) && !"haMode".equals(field.getName()) && !"$jacocoData".equals(field.getName())) {
                    if (!"addresses".equals(field.getName())) {
                        final Object obj = field.get(conf);
                        if (obj != null && (!(obj instanceof Properties) || ((Properties)obj).size() > 0)) {
                            if ("password".equals(field.getName())) {
                                sb.append(first ? '?' : '&');
                                first = false;
                                sb.append(field.getName()).append('=');
                                sb.append("***");
                            }
                            else if (field.getType().equals(String.class)) {
                                sb.append(first ? '?' : '&');
                                first = false;
                                sb.append(field.getName()).append('=');
                                sb.append((String)obj);
                            }
                            else if (field.getType().equals(Boolean.TYPE)) {
                                final boolean defaultValue = field.getBoolean(defaultConf);
                                if (!obj.equals(defaultValue)) {
                                    sb.append(first ? '?' : '&');
                                    first = false;
                                    sb.append(field.getName()).append('=');
                                    sb.append(obj);
                                }
                            }
                            else if (field.getType().equals(Integer.TYPE)) {
                                try {
                                    final int defaultValue2 = field.getInt(defaultConf);
                                    if (!obj.equals(defaultValue2)) {
                                        sb.append(first ? '?' : '&');
                                        sb.append(field.getName()).append('=').append(obj);
                                        first = false;
                                    }
                                }
                                catch (final IllegalAccessException ex) {}
                            }
                            else if (field.getType().equals(Properties.class)) {
                                sb.append(first ? '?' : '&');
                                first = false;
                                boolean firstProp = true;
                                final Properties properties = (Properties)obj;
                                for (final Object key : properties.keySet()) {
                                    if (firstProp) {
                                        firstProp = false;
                                    }
                                    else {
                                        sb.append('&');
                                    }
                                    sb.append(key).append('=');
                                    sb.append(properties.get(key));
                                }
                            }
                            else if (field.getType().equals(CredentialPlugin.class)) {
                                final Object defaultValue3 = field.get(defaultConf);
                                if (!obj.equals(defaultValue3)) {
                                    sb.append(first ? '?' : '&');
                                    first = false;
                                    sb.append(field.getName()).append('=');
                                    sb.append(((CredentialPlugin)obj).type());
                                }
                            }
                            else {
                                final Object defaultValue3 = field.get(defaultConf);
                                if (!obj.equals(defaultValue3)) {
                                    sb.append(first ? '?' : '&');
                                    first = false;
                                    sb.append(field.getName()).append('=');
                                    sb.append(obj);
                                }
                            }
                        }
                    }
                }
            }
        }
        catch (final IllegalAccessException n) {
            n.printStackTrace();
        }
        catch (final SecurityException s) {
            throw new IllegalArgumentException("Security too restrictive : " + s.getMessage());
        }
        conf.loadCodecs();
        return sb.toString();
    }
    
    private static String nullOrEmpty(final String val) {
        return (val == null || val.isEmpty()) ? null : val;
    }
    
    public Configuration clone(final String username, final String password) {
        return new Configuration((username != null && username.isEmpty()) ? null : username, (password != null && password.isEmpty()) ? null : password, this.database, this.addresses, this.haMode, this.nonMappedOptions, this.timezone, this.autocommit, this.useMysqlMetadata, this.useCatalogTerm, this.createDatabaseIfNotExist, this.useLocalSessionState, this.returnMultiValuesGeneratedIds, this.transactionIsolation, this.defaultFetchSize, this.maxQuerySizeToLog, this.maxAllowedPacket, this.geometryDefaultType, this.restrictedAuth, this.initSql, this.socketFactory, this.connectTimeout, this.pipe, this.localSocket, this.tcpKeepAlive, this.uuidAsString, this.tcpKeepIdle, this.tcpKeepCount, this.tcpKeepInterval, this.tcpAbortiveClose, this.localSocketAddress, this.socketTimeout, this.useReadAheadInput, this.tlsSocketType, this.sslMode, this.serverSslCert, this.keyStore, this.keyStorePassword, this.keyPassword, this.keyStoreType, this.trustStoreType, this.enabledSslCipherSuites, this.enabledSslProtocolSuites, this.allowMultiQueries, this.allowLocalInfile, this.useCompression, this.useAffectedRows, this.useBulkStmts, this.useBulkStmtsForInserts, this.disablePipeline, this.cachePrepStmts, this.prepStmtCacheSize, this.useServerPrepStmts, this.credentialType, this.sessionVariables, this.connectionAttributes, this.servicePrincipalName, this.blankTableNameMeta, this.tinyInt1isBit, this.transformedBitIsBoolean, this.yearIsDateType, this.dumpQueriesOnException, this.includeInnodbStatusInDeadlockExceptions, this.includeThreadDumpInDeadlockExceptions, this.retriesAllDown, this.galeraAllowedState, this.transactionReplay, this.transactionReplaySize, this.pool, this.poolName, this.maxPoolSize, this.minPoolSize, this.maxIdleTime, this.registerJmxPool, this.poolValidMinDelay, this.useResetConnection, this.serverRsaPublicKeyFile, this.allowPublicKeyRetrieval);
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
    
    public String keyStorePassword() {
        return this.keyStorePassword;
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
        private Boolean autocommit;
        private Boolean useMysqlMetadata;
        private String useCatalogTerm;
        private Boolean createDatabaseIfNotExist;
        private Boolean useLocalSessionState;
        private Boolean returnMultiValuesGeneratedIds;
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
        private String keyStorePassword;
        private String keyPassword;
        private String keyStoreType;
        private String trustStoreType;
        private String enabledSslCipherSuites;
        private String enabledSslProtocolSuites;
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
        
        public Builder keyStorePassword(final String keyStorePassword) {
            this.keyStorePassword = nullOrEmpty(keyStorePassword);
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
        
        public Builder addHost(final String host, final int port, final boolean master) {
            this._addresses.add(HostAddress.from(nullOrEmpty(host), port, master));
            return this;
        }
        
        public Builder addresses(final HostAddress... hostAddress) {
            (this._addresses = new ArrayList<HostAddress>()).addAll(Arrays.asList(hostAddress));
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
        
        public Configuration build() throws SQLException {
            final Configuration conf = new Configuration(this.database, this._addresses, this._haMode, this.user, this.password, this.enabledSslProtocolSuites, this.socketFactory, this.connectTimeout, this.pipe, this.localSocket, this.tcpKeepAlive, this.uuidAsString, this.tcpKeepIdle, this.tcpKeepCount, this.tcpKeepInterval, this.tcpAbortiveClose, this.localSocketAddress, this.socketTimeout, this.allowMultiQueries, this.allowLocalInfile, this.useCompression, this.blankTableNameMeta, this.credentialType, this.sslMode, this.transactionIsolation, this.enabledSslCipherSuites, this.sessionVariables, this.tinyInt1isBit, this.transformedBitIsBoolean, this.yearIsDateType, this.timezone, this.dumpQueriesOnException, this.prepStmtCacheSize, this.useAffectedRows, this.useServerPrepStmts, this.connectionAttributes, this.useBulkStmts, this.useBulkStmtsForInserts, this.disablePipeline, this.autocommit, this.useMysqlMetadata, this.useCatalogTerm, this.createDatabaseIfNotExist, this.useLocalSessionState, this.returnMultiValuesGeneratedIds, this.includeInnodbStatusInDeadlockExceptions, this.includeThreadDumpInDeadlockExceptions, this.servicePrincipalName, this.defaultFetchSize, this.tlsSocketType, this.maxQuerySizeToLog, this.maxAllowedPacket, this.retriesAllDown, this.galeraAllowedState, this.pool, this.poolName, this.maxPoolSize, this.minPoolSize, this.maxIdleTime, this.registerJmxPool, this.poolValidMinDelay, this.useResetConnection, this.serverRsaPublicKeyFile, this.allowPublicKeyRetrieval, this.serverSslCert, this.keyStore, this.keyStorePassword, this.keyPassword, this.keyStoreType, this.trustStoreType, this.useReadAheadInput, this.cachePrepStmts, this.transactionReplay, this.transactionReplaySize, this.geometryDefaultType, this.restrictedAuth, this.initSql, this._nonMappedOptions, null);
            conf.initialUrl = Configuration.buildUrl(conf);
            return conf;
        }
    }
}
