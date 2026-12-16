// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import java.util.ServiceConfigurationError;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.sql.SQLWarning;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.CacheException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SerializationException;
import java.io.IOException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.JndiException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.io.File;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IntegralDataTypeHolder;
import javax.naming.NameNotFoundException;
import javax.naming.NamingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import java.util.Hashtable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.JndiNameException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Cause;
import java.net.URL;
import java.util.Set;
import java.io.FileNotFoundException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 1, max = 10000)
public interface CoreMessageLogger extends BasicLogger
{
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Already session bound on call to bind(); make sure you clean up your sessions", id = 2)
    void alreadySessionBound();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Autocommit mode: %s", id = 6)
    void autoCommitMode(final boolean p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "JTASessionContext being used with JDBC transactions; auto-flush will not operate correctly with getCurrentSession()", id = 8)
    void autoFlushWillNotWork();
    
    @Deprecated
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "On release of batch it still contained JDBC statements", id = 10)
    void batchContainedStatementsOnRelease();
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Bytecode provider: %s", id = 21)
    void bytecodeProvider(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "c3p0 properties were encountered, but the %s provider class was not found on the classpath; these properties are going to be ignored.", id = 22)
    void c3p0ProviderClassNotFound(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "I/O reported cached file could not be found: [%s]: %s", id = 23)
    void cachedFileNotFound(final String p0, final FileNotFoundException p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Cache provider: %s", id = 24)
    void cacheProvider(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Second-level cache region factory [%s]", id = 25)
    void regionFactory(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Second-level cache disabled", id = 26)
    void noRegionFactory();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Calling joinTransaction() on a non JTA EntityManager", id = 27)
    void callingJoinTransactionOnNonJtaEntityManager();
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Closing", id = 31)
    void closing();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Collections fetched (minimize this): %s", id = 32)
    void collectionsFetched(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Collections loaded: %s", id = 33)
    void collectionsLoaded(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Collections recreated: %s", id = 34)
    void collectionsRecreated(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Collections removed: %s", id = 35)
    void collectionsRemoved(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Collections updated: %s", id = 36)
    void collectionsUpdated(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Columns: %s", id = 37)
    void columns(final Set p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Composite-id class does not override equals(): %s", id = 38)
    void compositeIdClassDoesNotOverrideEquals(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Composite-id class does not override hashCode(): %s", id = 39)
    void compositeIdClassDoesNotOverrideHashCode(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Configuration resource: %s", id = 40)
    void configurationResource(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Configured SessionFactory: %s", id = 41)
    void configuredSessionFactory(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Configuring from file: %s", id = 42)
    void configuringFromFile(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Configuring from resource: %s", id = 43)
    void configuringFromResource(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Configuring from URL: %s", id = 44)
    void configuringFromUrl(final URL p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Configuring from XML document", id = 45)
    void configuringFromXmlDocument();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Connections obtained: %s", id = 48)
    void connectionsObtained(final long p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Container is providing a null PersistenceUnitRootUrl: discovery impossible", id = 50)
    void containerProvidingNullPersistenceUnitRootUrl();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Ignoring bag join fetch [%s] due to prior collection join fetch", id = 51)
    void containsJoinFetchedCollection(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Creating subcontext: %s", id = 53)
    void creatingSubcontextInfo(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Defining %s=true ignored in HEM", id = 59)
    void definingFlushBeforeCompletionIgnoredInHem(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "DEPRECATED: use [%s] instead with custom [%s] implementation", id = 65)
    void deprecatedUuidGenerator(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Disallowing insert statement comment for select-identity due to Oracle driver bug", id = 67)
    void disallowingInsertStatementComment();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Duplicate generator name %s", id = 69)
    void duplicateGeneratorName(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Duplicate generator table: %s", id = 70)
    void duplicateGeneratorTable(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Duplicate import: %s -> %s", id = 71)
    void duplicateImport(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Duplicate joins for class: %s", id = 72)
    void duplicateJoins(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "entity-listener duplication, first event definition will be used: %s", id = 73)
    void duplicateListener(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Found more than one <persistence-unit-metadata>, subsequent ignored", id = 74)
    void duplicateMetadata();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Entities deleted: %s", id = 76)
    void entitiesDeleted(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Entities fetched (minimize this): %s", id = 77)
    void entitiesFetched(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Entities inserted: %s", id = 78)
    void entitiesInserted(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Entities loaded: %s", id = 79)
    void entitiesLoaded(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Entities updated: %s", id = 80)
    void entitiesUpdated(final long p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Entity Manager closed by someone else (%s must not be used)", id = 82)
    void entityManagerClosedBySomeoneElse(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Entity [%s] is abstract-class/interface explicitly mapped as non-abstract; be sure to supply entity-names", id = 84)
    void entityMappedAsNonAbstract(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "%s %s found", id = 85)
    void exceptionHeaderFound(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "%s No %s found", id = 86)
    void exceptionHeaderNotFound(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Exception in interceptor afterTransactionCompletion()", id = 87)
    void exceptionInAfterTransactionCompletionInterceptor(@Cause final Throwable p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Exception in interceptor beforeTransactionCompletion()", id = 88)
    void exceptionInBeforeTransactionCompletionInterceptor(@Cause final Throwable p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Sub-resolver threw unexpected exception, continuing to next: %s", id = 89)
    void exceptionInSubResolver(final String p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Expected type: %s, actual value: %s", id = 91)
    void expectedType(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "An item was expired by the cache while it was locked (increase your cache timeout): %s", id = 92)
    void expired(final Object p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Bound factory to JNDI name: %s", id = 94)
    void factoryBoundToJndiName(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "A factory was renamed from [%s] to [%s] in JNDI", id = 96)
    void factoryJndiRename(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Unbound factory from JNDI name: %s", id = 97)
    void factoryUnboundFromJndiName(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "A factory was unbound from name: %s", id = 98)
    void factoryUnboundFromName(final String p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "an assertion failure occurred (this may indicate a bug in Hibernate, but is more likely due to unsafe use of the session): %s", id = 99)
    void failed(final Throwable p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Fetching database metadata", id = 102)
    void fetchingDatabaseMetadata();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Flushes: %s", id = 105)
    void flushes(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Forcing container resource cleanup on transaction completion", id = 106)
    void forcingContainerResourceCleanup();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Forcing table use for sequence-style generator due to pooled optimizer selection where db does not support pooled sequences", id = 107)
    void forcingTableUse();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Foreign keys: %s", id = 108)
    void foreignKeys(final Set p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Found mapping document in jar: %s", id = 109)
    void foundMappingDocument(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "GUID identifier generated: %s", id = 113)
    void guidGenerated(final String p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Handling transient entity in delete processing", id = 114)
    void handlingTransientEntity();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Config specified explicit optimizer of [%s], but [%s=%s]; using optimizer [%s] increment default of [%s].", id = 116)
    void honoringOptimizerSetting(final String p0, final String p1, final int p2, final String p3, final int p4);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "HQL: %s, time: %sms, rows: %s", id = 117)
    void hql(final String p0, final Long p1, final Long p2);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "HSQLDB supports only READ_UNCOMMITTED isolation", id = 118)
    void hsqldbSupportsOnlyReadCommittedIsolation();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "On EntityLoadContext#clear, hydratingEntities contained [%s] entries", id = 119)
    void hydratingEntitiesCount(final int p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Ignoring unique constraints specified on table generator [%s]", id = 120)
    void ignoringTableGeneratorConstraints(final String p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "IllegalArgumentException in class: %s, getter method of property: %s", id = 122)
    void illegalPropertyGetterArgument(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "IllegalArgumentException in class: %s, setter method of property: %s", id = 123)
    void illegalPropertySetterArgument(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Mapping metadata cache was not completely processed", id = 125)
    void incompleteMappingMetadataCacheProcessing();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Indexes: %s", id = 126)
    void indexes(final Set p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Could not bind JNDI listener", id = 127)
    void couldNotBindJndiListener();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Instantiating explicit connection provider: %s", id = 130)
    void instantiatingExplicitConnectionProvider(final String p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Array element type error\n%s", id = 132)
    void invalidArrayElementType(final String p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Application attempted to edit read only item: %s", id = 134)
    void invalidEditOfReadOnlyItem(final Object p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Invalid JNDI name: %s", id = 135)
    void invalidJndiName(final String p0, @Cause final JndiNameException p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "JACC contextID: %s", id = 140)
    void jaccContextId(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "java.sql.Types mapped the same code [%s] multiple times; was [%s]; now [%s]", id = 141)
    void JavaSqlTypesMappedSameCodeMultipleTimes(final int p0, final String p1, final String p2);
    
    @Message(value = "Bytecode enhancement failed: %s", id = 142)
    String bytecodeEnhancementFailed(final String p0);
    
    @Message(value = "Bytecode enhancement failed because no public, protected or package-private default constructor was found for entity: %s. Private constructors don't work with runtime proxies", id = 143)
    String bytecodeEnhancementFailedBecauseOfDefaultConstructor(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "%s = false breaks the EJB3 specification", id = 144)
    void jdbcAutoCommitFalseBreaksEjb3Spec(final String p0);
    
    @Message(value = "JDBC rollback failed", id = 151)
    String jdbcRollbackFailed();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "JNDI InitialContext properties:%s", id = 154)
    void jndiInitialContextProperties(final Hashtable p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "JNDI name %s does not handle a session factory reference", id = 155)
    void jndiNameDoesNotHandleSessionFactoryReference(final String p0, @Cause final ClassCastException p1);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Lazy property fetching available for: %s", id = 157)
    void lazyPropertyFetchingAvailable(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "In CollectionLoadContext#endLoadingCollections, localLoadingCollectionKeys contained [%s], but no LoadingCollectionEntry was found in loadContexts", id = 159)
    void loadingCollectionKeyNotFound(final CollectionKey p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "On CollectionLoadContext#cleanup, localLoadingCollectionKeys contained [%s] entries", id = 160)
    void localLoadingCollectionKeysCount(final int p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Logging statistics....", id = 161)
    void loggingStatistics();
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "*** Logical connection closed ***", id = 162)
    void logicalConnectionClosed();
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Logical connection releasing its physical connection", id = 163)
    void logicalConnectionReleasingPhysicalConnection();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Max query time: %sms", id = 173)
    void maxQueryTime(final long p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Function template anticipated %s arguments, but %s arguments encountered", id = 174)
    void missingArguments(final int p0, final int p1);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Error in named query: %s", id = 177)
    void namedQueryError(final String p0, @Cause final HibernateException p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Naming exception occurred accessing factory: %s", id = 178)
    void namingExceptionAccessingFactory(final NamingException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Narrowing proxy to %s - this operation breaks ==", id = 179)
    void narrowingProxy(final Class p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "FirstResult/maxResults specified on polymorphic query; applying in memory", id = 180)
    void needsLimit();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "No appropriate connection provider encountered, assuming application will be supplying connections", id = 181)
    void noAppropriateConnectionProvider();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "No default (no-argument) constructor for class: %s (class must be instantiated by Interceptor)", id = 182)
    void noDefaultConstructor(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "no persistent classes found for query class: %s", id = 183)
    void noPersistentClassesFound(final String p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "No session factory with JNDI name %s", id = 184)
    void noSessionFactoryWithJndiName(final String p0, @Cause final NameNotFoundException p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Optimistic lock failures: %s", id = 187)
    void optimisticLockFailures(final long p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Overriding %s is dangerous, this might break the EJB3 specification implementation", id = 193)
    void overridingTransactionStrategyDangerous(final String p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Package not found or no package-info.java: %s", id = 194)
    void packageNotFound(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "LinkageError while attempting to load package: %s", id = 195)
    void linkageError(final String p0, @Cause final LinkageError p1);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Error parsing XML: (%s) %s", id = 196)
    void parsingXmlError(final int p0, final String p1);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Error parsing XML: %s(%s) %s", id = 197)
    void parsingXmlErrorForFile(final String p0, final int p1, final String p2);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Warning parsing XML: (%s) %s", id = 198)
    void parsingXmlWarning(final int p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Warning parsing XML: %s(%s) %s", id = 199)
    void parsingXmlWarningForFile(final String p0, final int p1, final String p2);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Persistence provider caller does not implement the EJB3 spec correctly.PersistenceUnitInfo.getNewTempClassLoader() is null.", id = 200)
    void persistenceProviderCallerDoesNotImplementEjb3SpecCorrectly();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Pooled optimizer source reported [%s] as the initial value; use of 1 or greater highly recommended", id = 201)
    void pooledOptimizerReportedInitialValue(final IntegralDataTypeHolder p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "PreparedStatement was already in the batch, [%s].", id = 202)
    void preparedStatementAlreadyInBatch(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "processEqualityExpression() : No expression to process", id = 203)
    void processEqualityExpression();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Processing PersistenceUnitInfo [name: %s]", id = 204)
    void processingPersistenceUnitInfoName(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Loaded properties from resource hibernate.properties: %s", id = 205)
    void propertiesLoaded(final Properties p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "'hibernate.properties' not found", id = 206)
    void propertiesNotFound();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Property '%s' not found in class but described in <mapping-file/> (possible typo error)", id = 207)
    void propertyNotFound(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "proxool properties were encountered, but the %s provider class was not found on the classpath; these properties are going to be ignored.", id = 209)
    void proxoolProviderClassNotFound(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Queries executed to database: %s", id = 210)
    void queriesExecuted(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Query cache hits: %s", id = 213)
    void queryCacheHits(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Query cache misses: %s", id = 214)
    void queryCacheMisses(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Query cache puts: %s", id = 215)
    void queryCachePuts(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "RDMSOS2200Dialect version: 1.0", id = 218)
    void rdmsOs2200Dialect();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Reading mappings from cache file: %s", id = 219)
    void readingCachedMappings(final File p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Reading mappings from file: %s", id = 220)
    void readingMappingsFromFile(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Reading mappings from resource: %s", id = 221)
    void readingMappingsFromResource(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "read-only cache configured for mutable collection [%s]", id = 222)
    void readOnlyCacheConfiguredForMutableCollection(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Recognized obsolete hibernate namespace %s. Use namespace %s instead. Refer to Hibernate 3.6 Migration Guide", id = 223)
    void recognizedObsoleteHibernateNamespace(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Property [%s] has been renamed to [%s]; update your properties appropriately", id = 225)
    void renamedProperty(final Object p0, final Object p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Required a different provider: %s", id = 226)
    void requiredDifferentProvider(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Running hbm2ddl schema export", id = 227)
    void runningHbm2ddlSchemaExport();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Running hbm2ddl schema update", id = 228)
    void runningHbm2ddlSchemaUpdate();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Running schema validator", id = 229)
    void runningSchemaValidator();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Schema export complete", id = 230)
    void schemaExportComplete();
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Schema export unsuccessful", id = 231)
    void schemaExportUnsuccessful(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Schema update complete", id = 232)
    void schemaUpdateComplete();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Scoping types to session factory %s after already scoped %s", id = 233)
    void scopingTypesToSessionFactoryAfterAlreadyScoped(final SessionFactoryImplementor p0, final SessionFactoryImplementor p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Searching for mapping documents in jar: %s", id = 235)
    void searchingForMappingDocuments(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Second level cache hits: %s", id = 237)
    void secondLevelCacheHits(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Second level cache misses: %s", id = 238)
    void secondLevelCacheMisses(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Second level cache puts: %s", id = 239)
    void secondLevelCachePuts(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Service properties: %s", id = 240)
    void serviceProperties(final Properties p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Sessions closed: %s", id = 241)
    void sessionsClosed(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Sessions opened: %s", id = 242)
    void sessionsOpened(final long p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Manipulation query [%s] resulted in [%s] split queries", id = 245)
    void splitQueries(final String p0, final int p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "SQL Error: %s, SQLState: %s", id = 247)
    void sqlWarning(final int p0, final String p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Starting query cache at region: %s", id = 248)
    void startingQueryCache(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Starting service at JNDI name: %s", id = 249)
    void startingServiceAtJndiName(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Starting update timestamps cache at region: %s", id = 250)
    void startingUpdateTimestampsCache(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Start time: %s", id = 251)
    void startTime(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Statements closed: %s", id = 252)
    void statementsClosed(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Statements prepared: %s", id = 253)
    void statementsPrepared(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Stopping service", id = 255)
    void stoppingService();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "sub-resolver threw unexpected exception, continuing to next: %s", id = 257)
    void subResolverException(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Successful transactions: %s", id = 258)
    void successfulTransactions(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Synchronization [%s] was already registered", id = 259)
    void synchronizationAlreadyRegistered(final Synchronization p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Exception calling user Synchronization [%s]: %s", id = 260)
    void synchronizationFailed(final Synchronization p0, final Throwable p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Table found: %s", id = 261)
    void tableFound(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Table not found: %s", id = 262)
    void tableNotFound(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "More than one table found: %s", id = 263)
    void multipleTablesFound(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Transactions: %s", id = 266)
    void transactions(final long p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Transaction started on non-root session", id = 267)
    void transactionStartedOnNonRootSession();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Transaction strategy: %s", id = 268)
    void transactionStrategy(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Type [%s] defined no registration keys; ignoring", id = 269)
    void typeDefinedNoRegistrationKeys(final Object p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Type registration key [%s] overrode previous key: %s", id = 270)
    void typeRegistrationKeyOverridesPrevious(final String p0, final Type p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Naming exception occurred accessing Ejb3Configuration", id = 271)
    void unableToAccessEjb3Configuration(@Cause final NamingException p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Error while accessing session factory with JNDI name %s", id = 272)
    void unableToAccessSessionFactory(final String p0, @Cause final NamingException p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Error accessing type info result set: %s", id = 273)
    void unableToAccessTypeInfoResultSet(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to apply constraints on DDL for %s", id = 274)
    void unableToApplyConstraints(final String p0, @Cause final Exception p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not bind Ejb3Configuration to JNDI", id = 276)
    void unableToBindEjb3ConfigurationToJndi(@Cause final JndiException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not bind factory to JNDI", id = 277)
    void unableToBindFactoryToJndi(@Cause final JndiException p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Could not bind value '%s' to parameter: %s; %s", id = 278)
    void unableToBindValueToParameter(final String p0, final int p1, final String p2);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Unable to build enhancement metamodel for %s", id = 279)
    void unableToBuildEnhancementMetamodel(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Could not build SessionFactory using the MBean classpath - will try again using client classpath: %s", id = 280)
    void unableToBuildSessionFactoryUsingMBeanClasspath(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to clean up callable statement", id = 281)
    void unableToCleanUpCallableStatement(@Cause final SQLException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to clean up prepared statement", id = 282)
    void unableToCleanUpPreparedStatement(@Cause final SQLException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to cleanup temporary id table after use [%s]", id = 283)
    void unableToCleanupTemporaryIdTable(final Throwable p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Error closing InitialContext [%s]", id = 285)
    void unableToCloseInitialContext(final String p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Error closing input files: %s", id = 286)
    void unableToCloseInputFiles(final String p0, @Cause final IOException p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not close input stream", id = 287)
    void unableToCloseInputStream(@Cause final IOException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not close input stream for %s", id = 288)
    void unableToCloseInputStreamForResource(final String p0, @Cause final IOException p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Unable to close iterator", id = 289)
    void unableToCloseIterator(@Cause final SQLException p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not close jar: %s", id = 290)
    void unableToCloseJar(final String p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Error closing output file: %s", id = 291)
    void unableToCloseOutputFile(final String p0, @Cause final IOException p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "IOException occurred closing output stream", id = 292)
    void unableToCloseOutputStream(@Cause final IOException p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not close session", id = 294)
    void unableToCloseSession(@Cause final HibernateException p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not close session during rollback", id = 295)
    void unableToCloseSessionDuringRollback(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "IOException occurred closing stream", id = 296)
    void unableToCloseStream(@Cause final IOException p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not close stream on hibernate.properties: %s", id = 297)
    void unableToCloseStreamError(final IOException p0);
    
    @Message(value = "JTA commit failed", id = 298)
    String unableToCommitJta();
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not complete schema update", id = 299)
    void unableToCompleteSchemaUpdate(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not complete schema validation", id = 300)
    void unableToCompleteSchemaValidation(@Cause final SQLException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to configure SQLExceptionConverter: %s", id = 301)
    void unableToConfigureSqlExceptionConverter(final HibernateException p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Unable to construct current session context [%s]", id = 302)
    void unableToConstructCurrentSessionContext(final String p0, @Cause final Throwable p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to construct instance of specified SQLExceptionConverter: %s", id = 303)
    void unableToConstructSqlExceptionConverter(final Throwable p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not copy system properties, system properties will be ignored", id = 304)
    void unableToCopySystemProperties();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not create proxy factory for:%s", id = 305)
    void unableToCreateProxyFactory(final String p0, @Cause final HibernateException p1);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Error creating schema ", id = 306)
    void unableToCreateSchema(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not deserialize cache file [%s]: %s", id = 307)
    void unableToDeserializeCache(final String p0, final SerializationException p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to destroy cache: %s", id = 308)
    void unableToDestroyCache(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to destroy query cache: %s: %s", id = 309)
    void unableToDestroyQueryCache(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to destroy update timestamps cache: %s: %s", id = 310)
    void unableToDestroyUpdateTimestampsCache(final String p0, final String p1);
    
    @Message(value = "Could not determine transaction status", id = 312)
    String unableToDetermineTransactionStatus();
    
    @Message(value = "Could not determine transaction status after commit", id = 313)
    String unableToDetermineTransactionStatusAfterCommit();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to evictData temporary id table after use [%s]", id = 314)
    void unableToDropTemporaryIdTable(final String p0);
    
    @Deprecated
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Exception executing batch [%s], SQL: %s", id = 315)
    void unableToExecuteBatch(final Exception p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Error executing resolver [%s]: %s", id = 316)
    void unableToExecuteResolver(final DialectResolver p0, final String p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Could not find any META-INF/persistence.xml file in the classpath", id = 318)
    void unableToFindPersistenceXmlInClasspath();
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not get database metadata", id = 319)
    void unableToGetDatabaseMetadata(@Cause final SQLException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to instantiate configured schema name resolver [%s] %s", id = 320)
    void unableToInstantiateConfiguredSchemaNameResolver(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to interpret specified optimizer [%s], falling back to noop", id = 321)
    void unableToLocateCustomOptimizerClass(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to instantiate specified optimizer [%s], falling back to noop", id = 322)
    void unableToInstantiateOptimizer(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to instantiate UUID generation strategy class: %s", id = 325)
    void unableToInstantiateUuidGenerationStrategy(final Exception p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Cannot join transaction: do not override %s", id = 326)
    void unableToJoinTransaction(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Error performing load command", id = 327)
    void unableToLoadCommand(@Cause final HibernateException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to load/access derby driver class sysinfo to check versions: %s", id = 328)
    void unableToLoadDerbyDriver(final String p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Problem loading properties from hibernate.properties", id = 329)
    void unableToLoadProperties();
    
    @Message(value = "Unable to locate config file: %s", id = 330)
    String unableToLocateConfigFile(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to locate configured schema name resolver class [%s] %s", id = 331)
    void unableToLocateConfiguredSchemaNameResolver(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to locate MBeanServer on JMX service shutdown", id = 332)
    void unableToLocateMBeanServer();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to locate requested UUID generation strategy class: %s", id = 334)
    void unableToLocateUuidGenerationStrategy(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to log SQLWarnings: %s", id = 335)
    void unableToLogSqlWarnings(final SQLException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not log warnings", id = 336)
    void unableToLogWarnings(@Cause final SQLException p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Unable to mark for rollback on PersistenceException: ", id = 337)
    void unableToMarkForRollbackOnPersistenceException(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Unable to mark for rollback on TransientObjectException: ", id = 338)
    void unableToMarkForRollbackOnTransientObjectException(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not obtain connection metadata: %s", id = 339)
    void unableToObtainConnectionMetadata(final SQLException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not obtain connection to query metadata", id = 342)
    void unableToObtainConnectionToQueryMetadata(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not obtain initial context", id = 343)
    void unableToObtainInitialContext(@Cause final NamingException p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not parse the package-level metadata [%s]", id = 344)
    void unableToParseMetadata(final String p0);
    
    @Message(value = "JDBC commit failed", id = 345)
    String unableToPerformJdbcCommit();
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Error during managed flush [%s]", id = 346)
    void unableToPerformManagedFlush(final String p0);
    
    @Message(value = "Unable to query java.sql.DatabaseMetaData", id = 347)
    String unableToQueryDatabaseMetadata();
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Unable to read class: %s", id = 348)
    void unableToReadClass(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Could not read column value from result set: %s; %s", id = 349)
    void unableToReadColumnValueFromResultSet(final String p0, final String p1);
    
    @Message(value = "Could not read a hi value - you need to populate the table: %s", id = 350)
    String unableToReadHiValue(final String p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not read or init a hi value", id = 351)
    void unableToReadOrInitHiValue(@Cause final SQLException p0);
    
    @Deprecated
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Unable to release batch statement...", id = 352)
    void unableToReleaseBatchStatement();
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not release a cache lock: %s", id = 353)
    void unableToReleaseCacheLock(final CacheException p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Unable to release initial context: %s", id = 354)
    void unableToReleaseContext(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to release created MBeanServer: %s", id = 355)
    void unableToReleaseCreatedMBeanServer(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Unable to release isolated connection [%s]", id = 356)
    void unableToReleaseIsolatedConnection(final Throwable p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to release type info result set", id = 357)
    void unableToReleaseTypeInfoResultSet();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to erase previously added bag join fetch", id = 358)
    void unableToRemoveBagJoinFetch();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Could not resolve aggregate function [%s]; using standard definition", id = 359)
    void unableToResolveAggregateFunction(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Unable to resolve mapping file [%s]", id = 360)
    void unableToResolveMappingFile(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Unable to retrieve cache from JNDI [%s]: %s", id = 361)
    void unableToRetrieveCache(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to retrieve type info result set: %s", id = 362)
    void unableToRetrieveTypeInfoResultSet(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Unable to rollback connection on exception [%s]", id = 363)
    void unableToRollbackConnection(final Exception p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Unable to rollback isolated transaction on error [%s]: [%s]", id = 364)
    void unableToRollbackIsolatedTransaction(final Exception p0, final Exception p1);
    
    @Message(value = "JTA rollback failed", id = 365)
    String unableToRollbackJta();
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Error running schema update", id = 366)
    void unableToRunSchemaUpdate(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not set transaction to rollback only", id = 367)
    void unableToSetTransactionToRollbackOnly(@Cause final SystemException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Exception while stopping service", id = 368)
    void unableToStopHibernateService(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Error stopping service [%s]", id = 369)
    void unableToStopService(final Class p0, @Cause final Exception p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Exception switching from method: [%s] to a method using the column index. Reverting to using: [%<s]", id = 370)
    void unableToSwitchToMethodUsingColumnIndex(final Method p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not synchronize database state with session: %s", id = 371)
    void unableToSynchronizeDatabaseStateWithSession(final HibernateException p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not toggle autocommit", id = 372)
    void unableToToggleAutoCommit(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Unable to transform class: %s", id = 373)
    void unableToTransformClass(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not unbind factory from JNDI", id = 374)
    void unableToUnbindFactoryFromJndi(@Cause final JndiException p0);
    
    @Message(value = "Could not update hi value in: %s", id = 375)
    String unableToUpdateHiValue(final String p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Could not updateQuery hi value in: %s", id = 376)
    void unableToUpdateQueryHiValue(final String p0, @Cause final SQLException p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Error wrapping result set", id = 377)
    void unableToWrapResultSet(@Cause final SQLException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "I/O reported error writing cached file: %s: %s", id = 378)
    void unableToWriteCachedFile(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unexpected literal token type [%s] passed for numeric processing", id = 380)
    void unexpectedLiteralTokenType(final int p0);
    
    @Deprecated
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "JDBC driver did not return the expected number of row counts", id = 381)
    void unexpectedRowCounts();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unrecognized bytecode provider [%s]; using the default implementation [%s]", id = 382)
    void unknownBytecodeProvider(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unknown Ingres major version [%s]; using Ingres 9.2 dialect", id = 383)
    void unknownIngresVersion(final int p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unknown Oracle major version [%s]", id = 384)
    void unknownOracleVersion(final int p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unknown Microsoft SQL Server major version [%s] using [%s] dialect", id = 385)
    void unknownSqlServerVersion(final int p0, final Class<? extends Dialect> p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "ResultSet had no statement associated with it, but was not yet registered", id = 386)
    void unregisteredResultSetWithoutStatement();
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "ResultSet's statement was not registered", id = 387)
    void unregisteredStatement();
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Unsuccessful: %s", id = 388)
    void unsuccessful(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Overriding release mode as connection provider does not support 'after_statement'", id = 390)
    void unsupportedAfterStatement();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Ingres 10 is not yet fully supported; using Ingres 9.3 dialect", id = 391)
    void unsupportedIngresVersion();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Hibernate does not support SequenceGenerator.initialValue() unless '%s' set", id = 392)
    void unsupportedInitialValue(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "The %s.%s.%s version of H2 implements temporary table creation such that it commits current transaction; multi-table, bulk hql/jpaql will not work properly", id = 393)
    void unsupportedMultiTableBulkHqlJpaql(final int p0, final int p1, final int p2);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Oracle 11g is not yet fully supported; using Oracle 10g dialect", id = 394)
    void unsupportedOracleVersion();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Updating schema", id = 396)
    void updatingSchema();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Explicit segment value for id generator [%s.%s] suggested; using default [%s]", id = 398)
    void usingDefaultIdGeneratorSegmentValue(final String p0, final String p1, final String p2);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Using default transaction strategy (direct JDBC transactions)", id = 399)
    void usingDefaultTransactionStrategy();
    
    @Deprecated
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Using dialect: %s", id = 400)
    void usingDialect(final Dialect p0);
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Don't use old DTDs, read the Hibernate 3.x Migration Guide", id = 404)
    void usingOldDtd();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Using %s which does not generate IETF RFC 4122 compliant UUID values; consider using %s instead", id = 409)
    void usingUuidHexGenerator(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Hibernate Validator not found: ignoring", id = 410)
    void validatorNotFound();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Hibernate ORM core version %s", id = 412)
    void version(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Warnings creating temp table: %s", id = 413)
    void warningsCreatingTempTable(final SQLWarning p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Property hibernate.search.autoregister_listeners is set to false. No attempt will be made to register Hibernate Search event listeners.", id = 414)
    void willNotRegisterListeners();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Write locks via update not supported for non-versioned entities [%s]", id = 416)
    void writeLocksNotSupported(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Writing generated schema to file: %s", id = 417)
    void writingGeneratedSchemaToFile(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Adding override for %s: %s", id = 418)
    void addingOverrideFor(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Resolved SqlTypeDescriptor is for a different SQL code. %s has sqlCode=%s; type override %s has sqlCode=%s", id = 419)
    void resolvedSqlTypeDescriptorForDifferentSqlCode(final String p0, final String p1, final String p2, final String p3);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Closing un-released batch", id = 420)
    void closingUnreleasedBatch();
    
    @Deprecated
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Disabling contextual LOB creation as %s is true", id = 421)
    void disablingContextualLOBCreation(final String p0);
    
    @Deprecated
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Disabling contextual LOB creation as connection was null", id = 422)
    void disablingContextualLOBCreationSinceConnectionNull();
    
    @Deprecated
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Disabling contextual LOB creation as JDBC driver reported JDBC version [%s] less than 4", id = 423)
    void disablingContextualLOBCreationSinceOldJdbcVersion(final int p0);
    
    @Deprecated
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Disabling contextual LOB creation as createClob() method threw error: %s", id = 424)
    void disablingContextualLOBCreationSinceCreateClobFailed(final Throwable p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Could not close session; swallowing exception[%s] as transaction completed", id = 425)
    void unableToCloseSessionButSwallowingError(final HibernateException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "You should set hibernate.transaction.jta.platform if cache is enabled", id = 426)
    void setManagerLookupClass();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Encountered legacy TransactionManagerLookup specified; convert to newer %s contract specified via %s setting", id = 428)
    void legacyTransactionManagerStrategy(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Setting entity-identifier value binding where one already existed: %s.", id = 429)
    void entityIdentifierValueBindingExists(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "There were not column names specified for index %s on table %s", id = 432)
    void noColumnsSpecifiedForIndex(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "update timestamps cache puts: %s", id = 433)
    void timestampCachePuts(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "update timestamps cache hits: %s", id = 434)
    void timestampCacheHits(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "update timestamps cache misses: %s", id = 435)
    void timestampCacheMisses(final long p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Entity manager factory name (%s) is already registered.  If entity manager will be clustered or passivated, specify a unique value for property '%s'", id = 436)
    void entityManagerFactoryAlreadyRegistered(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Attempting to save one or more entities that have a non-nullable association with an unsaved transient entity. The unsaved transient entity must be saved in an operation prior to saving these dependent entities.\n\tUnsaved transient entity: (%s)\n\tDependent entities: (%s)\n\tNon-nullable association(s): (%s)", id = 437)
    void cannotResolveNonNullableTransientDependencies(final String p0, final Set<String> p1, final Set<String> p2);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "NaturalId cache puts: %s", id = 438)
    void naturalIdCachePuts(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "NaturalId cache hits: %s", id = 439)
    void naturalIdCacheHits(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "NaturalId cache misses: %s", id = 440)
    void naturalIdCacheMisses(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Max NaturalId query time: %sms", id = 441)
    void naturalIdMaxQueryTime(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "NaturalId queries executed to database: %s", id = 442)
    void naturalIdQueriesExecuted(final long p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Dialect [%s] limits the number of elements in an IN predicate to %s entries.  However, the given parameter list [%s] contained %s entries, which will likely cause failures to execute the query in the database", id = 443)
    void tooManyInExpressions(final String p0, final int p1, final String p2, final int p3);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Encountered request for locking however dialect reports that database prefers locking be done in a separate select (follow-on locking); results will be locked after initial query executes", id = 444)
    void usingFollowOnLocking();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Alias-specific lock modes requested, which is not currently supported with follow-on locking; all acquired locks will be [%s]", id = 445)
    void aliasSpecificLockingWithFollowOnLocking(final LockMode p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "embed-xml attributes were intended to be used for DOM4J entity mode. Since that entity mode has been removed, embed-xml attributes are no longer supported and should be removed from mappings.", id = 446)
    void embedXmlAttributesNoLongerSupported();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Explicit use of UPGRADE_SKIPLOCKED in lock() calls is not recommended; use normal UPGRADE locking instead", id = 447)
    void explicitSkipLockedLockCombo();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "'jakarta.persistence.validation.mode' named multiple values: %s", id = 448)
    void multipleValidationModes(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 449, value = "@Convert annotation applied to Map attribute [%s] did not explicitly specify attributeName using 'key'/'value' as required by spec; attempting to DoTheRightThing")
    void nonCompliantMapConversion(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 450, value = "Encountered request for Service by non-primary service role [%s -> %s]; please update usage")
    void alternateServiceRole(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 451, value = "Transaction afterCompletion called by a background thread; delaying afterCompletion processing until the original thread can handle it. [status=%s]")
    void rollbackFromBackgroundThread(final int p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Exception while loading a class or resource found during scanning", id = 452)
    void unableToLoadScannedClassOrResource(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Exception while discovering OSGi service implementations: %s", id = 453)
    void unableToDiscoverOsgiService(final String p0, @Cause final Exception p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Named parameters are used for a callable statement, but database metadata indicates named parameters are not supported.", id = 456)
    void unsupportedNamedParameters();
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Creating pooled optimizer (lo) with [incrementSize=%s; returnClass=%s]", id = 467)
    void creatingPooledLoOptimizer(final int p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Unable to interpret type [%s] as an AttributeConverter due to an exception: %s", id = 468)
    void logBadHbmAttributeConverterType(final String p0, final String p1);
    
    @Message(value = "The ClassLoaderService can not be reused. This instance was stopped already.", id = 469)
    HibernateException usingStoppedClassLoaderService();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "An unexpected session is defined for a collection, but the collection is not connected to that session. A persistent collection may only be associated with one session at a time. Overwriting session. %s", id = 470)
    void logUnexpectedSessionInCollectionNotConnected(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Cannot unset session in a collection because an unexpected session is defined. A persistent collection may only be associated with one session at a time. %s", id = 471)
    void logCannotUnsetUnexpectedSessionInCollection(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Hikari properties were encountered, but the Hikari ConnectionProvider was not found on the classpath; these properties are going to be ignored.", id = 472)
    void hikariProviderClassNotFound();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Omitting cached file [%s] as the mapping file is newer", id = 473)
    void cachedFileObsolete(final File p0);
    
    @Message(value = "Ambiguous persistent property methods detected on %s; mark one as @Transient: [%s] and [%s]", id = 474)
    String ambiguousPropertyMethods(final String p0, final String p1, final String p2);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Cannot locate column information using identifier [%s]; ignoring index [%s]", id = 475)
    void logCannotLocateIndexColumnInformation(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Executing script [%s]", id = 476)
    void executingScript(final String p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Starting delayed evictData of schema as part of SessionFactory shut-down'", id = 477)
    void startingDelayedSchemaDrop();
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Unsuccessful: %s", id = 478)
    void unsuccessfulSchemaManagementCommand(final String p0);
    
    @Message(value = "Collection [%s] was not processed by flush(). This is likely due to unsafe use of the session (e.g. used in multiple threads concurrently, updates during entity lifecycle hooks).", id = 479)
    String collectionNotProcessedByFlush(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "A ManagedEntity was associated with a stale PersistenceContext. A ManagedEntity may only be associated with one PersistenceContext at a time; %s", id = 480)
    void stalePersistenceContextInEntityEntry(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 481, value = "Encountered Java type [%s] for which we could not locate a JavaType and which does not appear to implement equals and/or hashCode.  This can lead to significant performance problems when performing equality/dirty checking involving this Java type.  Consider registering a custom JavaType or at least implementing equals/hashCode.")
    void unknownJavaTypeNoEqualsHashCode(final Class p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 483, value = "An experimental - and now also deprecated - feature has been enabled (hibernate.create_empty_composites.enabled=true) that instantiates empty composite/embedded objects when all of its attribute values are null. This feature has known issues and should not be used in production. See Hibernate Jira issue HHH-11936 for details.")
    void emptyCompositesEnabled();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Vibur properties were encountered, but the Vibur ConnectionProvider was not found on the classpath; these properties are going to be ignored.", id = 484)
    void viburProviderClassNotFound();
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Illegally attempted to associate a proxy for entity [%s] with id [%s] with two open sessions.", id = 485)
    void attemptToAssociateProxyWithTwoOpenSessions(final String p0, final Object p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Agroal properties were encountered, but the Agroal ConnectionProvider was not found on the classpath; these properties are going to be ignored.", id = 486)
    void agroalProviderClassNotFound();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "The query: [%s] attempts to update an immutable entity: %s", id = 487)
    void immutableEntityUpdateQuery(final String p0, final String p1);
    
    @Message(value = "Bytecode enhancement failed for class: %1$s. It might be due to the Java module system preventing Hibernate ORM from defining an enhanced class in the same package as class %1$s. In this case, the class should be opened and exported to Hibernate ORM.", id = 488)
    String bytecodeEnhancementFailedUnableToGetPrivateLookupFor(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)", id = 489)
    void noJtaPlatform();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Using JTA platform [%s]", id = 490)
    void usingJtaPlatform(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "'%1$s.%2$s' uses both @NotFound and FetchType.LAZY. @ManyToOne and @OneToOne associations mapped with @NotFound are forced to EAGER fetching.", id = 491)
    void ignoreNotFoundWithFetchTypeLazy(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Query plan cache hits: %s", id = 492)
    void queryPlanCacheHits(final long p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Query plan cache misses: %s", id = 493)
    void queryPlanCacheMisses(final long p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Attempt to merge an uninitialized collection with queued operations; queued operations will be ignored: %s", id = 494)
    void ignoreQueuedOperationsOnMerge(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Attaching an uninitialized collection with queued operations to a session: %s", id = 495)
    void queuedOperationWhenAttachToSession(final String p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Detaching an uninitialized collection with queued operations from a session: %s", id = 496)
    void queuedOperationWhenDetachFromSession(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "The increment size of the [%s] sequence is set to [%d] in the entity mapping while the associated database sequence increment size is [%d]. The database sequence increment size will take precedence to avoid identifier allocation conflicts.", id = 497)
    void sequenceIncrementSizeMismatch(final String p0, final int p1, final int p2);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Detaching an uninitialized collection with queued operations from a session due to rollback: %s", id = 498)
    void queuedOperationWhenDetachFromSessionOnRollback(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "The [%s] property of the [%s] entity was modified, but it won't be updated because the property is immutable.", id = 502)
    void ignoreImmutablePropertyModification(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Multiple configuration properties defined to create schema. Choose at most one among 'jakarta.persistence.create-database-schemas' or 'hibernate.hbm2ddl.create_namespaces'.", id = 504)
    void multipleSchemaCreationSettingsDefined();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Ignoring ServiceConfigurationError caught while trying to instantiate service '%s'.", id = 505)
    void ignoringServiceConfigurationError(final Class<?> p0, @Cause final ServiceConfigurationError p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Detaching an uninitialized collection with enabled filters from a session: %s", id = 506)
    void enabledFiltersWhenDetachFromSession(final String p0);
    
    @Message(value = "The Javassist based BytecodeProvider has been removed: remove the `hibernate.bytecode.provider` configuration property to switch to the default provider", id = 508)
    HibernateException usingRemovedJavassistBytecodeProvider();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Multi-table insert is not available due to missing identity and window function support for: %s", id = 509)
    void multiTableInsertNotAvailable(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Association with `fetch=\"join\"`/`@Fetch(FetchMode.JOIN)` and `lazy=\"true\"`/`FetchType.LAZY` found. This will be interpreted as lazy: %s", id = 510)
    void fetchModeJoinWithLazyWarning(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "The %2$s version for [%s] is no longer supported, hence certain features may not work properly. The minimum supported version is %3$s. Check the community dialects project for available legacy versions.", id = 511)
    void unsupportedDatabaseVersion(final String p0, final String p1, final String p2);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "The database version version for the Cockroach Dialect could not be determined. The minimum supported version (%s) has been set instead.", id = 512)
    void unableToDetermineCockroachDatabaseVersion(final String p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Unable to create the ReflectionOptimizer for [%s]: %s", id = 513)
    void unableToGenerateReflectionOptimizer(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "PostgreSQL JDBC driver classes are inaccessible and thus, certain DDL types like JSONB, JSON, GEOMETRY can not be used.", id = 514)
    void postgreSQLJdbcDriverNotAccessible();
    
    @Message(value = "Can't retrieve the generated identity value, because the dialect does not support selecting the last generated identity and 'hibernate.jdbc.use_get_generated_keys' was disabled", id = 515)
    HibernateException nullIdentitySelectString();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Failed to discover types for enhancement from class: %s", id = 516)
    void enhancementDiscoveryFailed(final String p0, @Cause final Throwable p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "UCP properties were encountered, but the UCP ConnectionProvider was not found on the classpath; these properties are going to be ignored.", id = 517)
    void ucpProviderClassNotFound();
}
