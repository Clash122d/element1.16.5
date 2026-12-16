// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import java.util.ServiceConfigurationError;
import java.util.Arrays;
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
import java.util.Set;
import java.io.FileNotFoundException;
import java.net.URISyntaxException;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class EntityManagerMessageLogger_$logger extends DelegatingBasicLogger implements EntityManagerMessageLogger, CoreMessageLogger, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public EntityManagerMessageLogger_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return EntityManagerMessageLogger_$logger.LOCALE;
    }
    
    @Override
    public final void boundEjb3ConfigurationToJndiName(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.boundEjb3ConfigurationToJndiName$str(), name);
    }
    
    protected String boundEjb3ConfigurationToJndiName$str() {
        return "HHH015001: Bound Ejb3Configuration to JNDI name: %s";
    }
    
    @Override
    public final void ejb3ConfigurationName(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.ejb3ConfigurationName$str(), name);
    }
    
    protected String ejb3ConfigurationName$str() {
        return "HHH015002: Ejb3Configuration name: %s";
    }
    
    @Override
    public final void ejb3ConfigurationRenamedFromName(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.ejb3ConfigurationRenamedFromName$str(), name);
    }
    
    protected String ejb3ConfigurationRenamedFromName$str() {
        return "HHH015003: An Ejb3Configuration was renamed from name: %s";
    }
    
    @Override
    public final void ejb3ConfigurationUnboundFromName(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.ejb3ConfigurationUnboundFromName$str(), name);
    }
    
    protected String ejb3ConfigurationUnboundFromName$str() {
        return "HHH015004: An Ejb3Configuration was unbound from name: %s";
    }
    
    @Override
    public final void explodedJarDoesNotExist(final URL jarUrl) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.explodedJarDoesNotExist$str(), jarUrl);
    }
    
    protected String explodedJarDoesNotExist$str() {
        return "HHH015005: Exploded jar file does not exist (ignored): %s";
    }
    
    @Override
    public final void explodedJarNotDirectory(final URL jarUrl) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.explodedJarNotDirectory$str(), jarUrl);
    }
    
    protected String explodedJarNotDirectory$str() {
        return "HHH015006: Exploded jar file not a directory (ignored): %s";
    }
    
    @Override
    public final void illegalArgumentOnStaticMetamodelFieldInjection(final String name, final String name2, final String name3, final String name4) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.illegalArgumentOnStaticMetamodelFieldInjection$str(), name, name2, name3, name4);
    }
    
    protected String illegalArgumentOnStaticMetamodelFieldInjection$str() {
        return "HHH015007: Illegal argument on static metamodel field injection : %s#%s; expected type :  %s; encountered type : %s";
    }
    
    @Override
    public final void malformedUrl(final URL jarUrl, final URISyntaxException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.malformedUrl$str(), jarUrl);
    }
    
    protected String malformedUrl$str() {
        return "HHH015008: Malformed URL: %s";
    }
    
    @Override
    public final void malformedUrlWarning(final URL jarUrl, final URISyntaxException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.malformedUrlWarning$str(), jarUrl);
    }
    
    protected String malformedUrlWarning$str() {
        return "HHH015009: Malformed URL: %s";
    }
    
    @Override
    public final void unableToFindFile(final URL jarUrl, final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToFindFile$str(), jarUrl);
    }
    
    protected String unableToFindFile$str() {
        return "HHH015010: Unable to find file (ignored): %s";
    }
    
    @Override
    public final void unableToLocateStaticMetamodelField(final String name, final String name2) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToLocateStaticMetamodelField$str(), name, name2);
    }
    
    protected String unableToLocateStaticMetamodelField$str() {
        return "HHH015011: Unable to locate static metamodel field : %s#%s; this may or may not indicate a problem with the static metamodel";
    }
    
    @Override
    public final void usingProvidedDataSource() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.usingProvidedDataSource$str(), new Object[0]);
    }
    
    protected String usingProvidedDataSource$str() {
        return "HHH015012: Using provided datasource";
    }
    
    @Override
    public final void ignoringEntityNotFound(final String entityName, final String identifier) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.ignoringEntityNotFound$str(), entityName, identifier);
    }
    
    protected String ignoringEntityNotFound$str() {
        return "HHH015013: Returning null (as required by JPA spec) rather than throwing EntityNotFoundException, as the entity (type=%s, id=%s) does not exist";
    }
    
    @Override
    public final void deprecatedJpaPositionalParameterAccess(final Integer jpaPositionalParameter) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedJpaPositionalParameterAccess$str(), jpaPositionalParameter);
    }
    
    protected String deprecatedJpaPositionalParameterAccess$str() {
        return "HHH015014: DEPRECATION - attempt to refer to JPA positional parameter [?%1$s] using String name [\"%1$s\"] rather than int position [%1$s] (generally in Query#setParameter, Query#getParameter or Query#getParameterValue calls).  Hibernate previously allowed such usage, but it is considered deprecated.";
    }
    
    @Override
    public final void unusedMappedSuperclass(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unusedMappedSuperclass$str(), name);
    }
    
    protected String unusedMappedSuperclass$str() {
        return "HHH015015: Encountered a MappedSuperclass [%s] not used in any entity hierarchy";
    }
    
    @Override
    public final void deprecatedPersistenceProvider(final String deprecated, final String replacement) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedPersistenceProvider$str(), deprecated, replacement);
    }
    
    protected String deprecatedPersistenceProvider$str() {
        return "HHH015016: Encountered a deprecated jakarta.persistence.spi.PersistenceProvider [%s]; [%s] will be used instead.";
    }
    
    @Override
    public final void deprecatedInstrumentationProperty() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedInstrumentationProperty$str(), new Object[0]);
    }
    
    protected String deprecatedInstrumentationProperty$str() {
        return "HHH015017: 'hibernate.ejb.use_class_enhancer' property is deprecated. Use 'hibernate.enhance.enable[...]' properties instead to enable each individual feature.";
    }
    
    @Override
    public final void duplicatedPersistenceUnitName(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.duplicatedPersistenceUnitName$str(), name);
    }
    
    protected String duplicatedPersistenceUnitName$str() {
        return "HHH015018: Encountered multiple persistence-unit stanzas defining same name [%s]; persistence-unit names must be unique";
    }
    
    @Override
    public final void alreadySessionBound() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.alreadySessionBound$str(), new Object[0]);
    }
    
    protected String alreadySessionBound$str() {
        return "HHH000002: Already session bound on call to bind(); make sure you clean up your sessions";
    }
    
    @Override
    public final void autoCommitMode(final boolean autocommit) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.autoCommitMode$str(), (Object)autocommit);
    }
    
    protected String autoCommitMode$str() {
        return "HHH000006: Autocommit mode: %s";
    }
    
    @Override
    public final void autoFlushWillNotWork() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.autoFlushWillNotWork$str(), new Object[0]);
    }
    
    protected String autoFlushWillNotWork$str() {
        return "HHH000008: JTASessionContext being used with JDBC transactions; auto-flush will not operate correctly with getCurrentSession()";
    }
    
    @Override
    public final void batchContainedStatementsOnRelease() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.batchContainedStatementsOnRelease$str(), new Object[0]);
    }
    
    protected String batchContainedStatementsOnRelease$str() {
        return "HHH000010: On release of batch it still contained JDBC statements";
    }
    
    @Override
    public final void bytecodeProvider(final String provider) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.bytecodeProvider$str(), provider);
    }
    
    protected String bytecodeProvider$str() {
        return "HHH000021: Bytecode provider: %s";
    }
    
    @Override
    public final void c3p0ProviderClassNotFound(final String c3p0ProviderClassName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.c3p0ProviderClassNotFound$str(), c3p0ProviderClassName);
    }
    
    protected String c3p0ProviderClassNotFound$str() {
        return "HHH000022: c3p0 properties were encountered, but the %s provider class was not found on the classpath; these properties are going to be ignored.";
    }
    
    @Override
    public final void cachedFileNotFound(final String path, final FileNotFoundException error) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.cachedFileNotFound$str(), path, error);
    }
    
    protected String cachedFileNotFound$str() {
        return "HHH000023: I/O reported cached file could not be found: [%s]: %s";
    }
    
    @Override
    public final void cacheProvider(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.cacheProvider$str(), name);
    }
    
    protected String cacheProvider$str() {
        return "HHH000024: Cache provider: %s";
    }
    
    @Override
    public final void regionFactory(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.regionFactory$str(), name);
    }
    
    protected String regionFactory$str() {
        return "HHH000025: Second-level cache region factory [%s]";
    }
    
    @Override
    public final void noRegionFactory() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.noRegionFactory$str(), new Object[0]);
    }
    
    protected String noRegionFactory$str() {
        return "HHH000026: Second-level cache disabled";
    }
    
    @Override
    public final void callingJoinTransactionOnNonJtaEntityManager() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.callingJoinTransactionOnNonJtaEntityManager$str(), new Object[0]);
    }
    
    protected String callingJoinTransactionOnNonJtaEntityManager$str() {
        return "HHH000027: Calling joinTransaction() on a non JTA EntityManager";
    }
    
    @Override
    public final void closing() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.closing$str(), new Object[0]);
    }
    
    protected String closing$str() {
        return "HHH000031: Closing";
    }
    
    @Override
    public final void collectionsFetched(final long collectionFetchCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.collectionsFetched$str(), (Object)collectionFetchCount);
    }
    
    protected String collectionsFetched$str() {
        return "HHH000032: Collections fetched (minimize this): %s";
    }
    
    @Override
    public final void collectionsLoaded(final long collectionLoadCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.collectionsLoaded$str(), (Object)collectionLoadCount);
    }
    
    protected String collectionsLoaded$str() {
        return "HHH000033: Collections loaded: %s";
    }
    
    @Override
    public final void collectionsRecreated(final long collectionRecreateCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.collectionsRecreated$str(), (Object)collectionRecreateCount);
    }
    
    protected String collectionsRecreated$str() {
        return "HHH000034: Collections recreated: %s";
    }
    
    @Override
    public final void collectionsRemoved(final long collectionRemoveCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.collectionsRemoved$str(), (Object)collectionRemoveCount);
    }
    
    protected String collectionsRemoved$str() {
        return "HHH000035: Collections removed: %s";
    }
    
    @Override
    public final void collectionsUpdated(final long collectionUpdateCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.collectionsUpdated$str(), (Object)collectionUpdateCount);
    }
    
    protected String collectionsUpdated$str() {
        return "HHH000036: Collections updated: %s";
    }
    
    @Override
    public final void columns(final Set keySet) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.columns$str(), keySet);
    }
    
    protected String columns$str() {
        return "HHH000037: Columns: %s";
    }
    
    @Override
    public final void compositeIdClassDoesNotOverrideEquals(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.compositeIdClassDoesNotOverrideEquals$str(), name);
    }
    
    protected String compositeIdClassDoesNotOverrideEquals$str() {
        return "HHH000038: Composite-id class does not override equals(): %s";
    }
    
    @Override
    public final void compositeIdClassDoesNotOverrideHashCode(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.compositeIdClassDoesNotOverrideHashCode$str(), name);
    }
    
    protected String compositeIdClassDoesNotOverrideHashCode$str() {
        return "HHH000039: Composite-id class does not override hashCode(): %s";
    }
    
    @Override
    public final void configurationResource(final String resource) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.configurationResource$str(), resource);
    }
    
    protected String configurationResource$str() {
        return "HHH000040: Configuration resource: %s";
    }
    
    @Override
    public final void configuredSessionFactory(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.configuredSessionFactory$str(), name);
    }
    
    protected String configuredSessionFactory$str() {
        return "HHH000041: Configured SessionFactory: %s";
    }
    
    @Override
    public final void configuringFromFile(final String file) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.configuringFromFile$str(), file);
    }
    
    protected String configuringFromFile$str() {
        return "HHH000042: Configuring from file: %s";
    }
    
    @Override
    public final void configuringFromResource(final String resource) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.configuringFromResource$str(), resource);
    }
    
    protected String configuringFromResource$str() {
        return "HHH000043: Configuring from resource: %s";
    }
    
    @Override
    public final void configuringFromUrl(final URL url) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.configuringFromUrl$str(), url);
    }
    
    protected String configuringFromUrl$str() {
        return "HHH000044: Configuring from URL: %s";
    }
    
    @Override
    public final void configuringFromXmlDocument() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.configuringFromXmlDocument$str(), new Object[0]);
    }
    
    protected String configuringFromXmlDocument$str() {
        return "HHH000045: Configuring from XML document";
    }
    
    @Override
    public final void connectionsObtained(final long connectCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.connectionsObtained$str(), (Object)connectCount);
    }
    
    protected String connectionsObtained$str() {
        return "HHH000048: Connections obtained: %s";
    }
    
    @Override
    public final void containerProvidingNullPersistenceUnitRootUrl() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.containerProvidingNullPersistenceUnitRootUrl$str(), new Object[0]);
    }
    
    protected String containerProvidingNullPersistenceUnitRootUrl$str() {
        return "HHH000050: Container is providing a null PersistenceUnitRootUrl: discovery impossible";
    }
    
    @Override
    public final void containsJoinFetchedCollection(final String role) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.containsJoinFetchedCollection$str(), role);
    }
    
    protected String containsJoinFetchedCollection$str() {
        return "HHH000051: Ignoring bag join fetch [%s] due to prior collection join fetch";
    }
    
    @Override
    public final void creatingSubcontextInfo(final String intermediateContextName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.creatingSubcontextInfo$str(), intermediateContextName);
    }
    
    protected String creatingSubcontextInfo$str() {
        return "HHH000053: Creating subcontext: %s";
    }
    
    @Override
    public final void definingFlushBeforeCompletionIgnoredInHem(final String flushBeforeCompletion) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.definingFlushBeforeCompletionIgnoredInHem$str(), flushBeforeCompletion);
    }
    
    protected String definingFlushBeforeCompletionIgnoredInHem$str() {
        return "HHH000059: Defining %s=true ignored in HEM";
    }
    
    @Override
    public final void deprecatedUuidGenerator(final String name, final String name2) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedUuidGenerator$str(), name, name2);
    }
    
    protected String deprecatedUuidGenerator$str() {
        return "HHH000065: DEPRECATED: use [%s] instead with custom [%s] implementation";
    }
    
    @Override
    public final void disallowingInsertStatementComment() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.disallowingInsertStatementComment$str(), new Object[0]);
    }
    
    protected String disallowingInsertStatementComment$str() {
        return "HHH000067: Disallowing insert statement comment for select-identity due to Oracle driver bug";
    }
    
    @Override
    public final void duplicateGeneratorName(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.duplicateGeneratorName$str(), name);
    }
    
    protected String duplicateGeneratorName$str() {
        return "HHH000069: Duplicate generator name %s";
    }
    
    @Override
    public final void duplicateGeneratorTable(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.duplicateGeneratorTable$str(), name);
    }
    
    protected String duplicateGeneratorTable$str() {
        return "HHH000070: Duplicate generator table: %s";
    }
    
    @Override
    public final void duplicateImport(final String entityName, final String rename) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.duplicateImport$str(), entityName, rename);
    }
    
    protected String duplicateImport$str() {
        return "HHH000071: Duplicate import: %s -> %s";
    }
    
    @Override
    public final void duplicateJoins(final String entityName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.duplicateJoins$str(), entityName);
    }
    
    protected String duplicateJoins$str() {
        return "HHH000072: Duplicate joins for class: %s";
    }
    
    @Override
    public final void duplicateListener(final String className) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.duplicateListener$str(), className);
    }
    
    protected String duplicateListener$str() {
        return "HHH000073: entity-listener duplication, first event definition will be used: %s";
    }
    
    @Override
    public final void duplicateMetadata() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.duplicateMetadata$str(), new Object[0]);
    }
    
    protected String duplicateMetadata$str() {
        return "HHH000074: Found more than one <persistence-unit-metadata>, subsequent ignored";
    }
    
    @Override
    public final void entitiesDeleted(final long entityDeleteCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.entitiesDeleted$str(), (Object)entityDeleteCount);
    }
    
    protected String entitiesDeleted$str() {
        return "HHH000076: Entities deleted: %s";
    }
    
    @Override
    public final void entitiesFetched(final long entityFetchCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.entitiesFetched$str(), (Object)entityFetchCount);
    }
    
    protected String entitiesFetched$str() {
        return "HHH000077: Entities fetched (minimize this): %s";
    }
    
    @Override
    public final void entitiesInserted(final long entityInsertCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.entitiesInserted$str(), (Object)entityInsertCount);
    }
    
    protected String entitiesInserted$str() {
        return "HHH000078: Entities inserted: %s";
    }
    
    @Override
    public final void entitiesLoaded(final long entityLoadCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.entitiesLoaded$str(), (Object)entityLoadCount);
    }
    
    protected String entitiesLoaded$str() {
        return "HHH000079: Entities loaded: %s";
    }
    
    @Override
    public final void entitiesUpdated(final long entityUpdateCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.entitiesUpdated$str(), (Object)entityUpdateCount);
    }
    
    protected String entitiesUpdated$str() {
        return "HHH000080: Entities updated: %s";
    }
    
    @Override
    public final void entityManagerClosedBySomeoneElse(final String autoCloseSession) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.entityManagerClosedBySomeoneElse$str(), autoCloseSession);
    }
    
    protected String entityManagerClosedBySomeoneElse$str() {
        return "HHH000082: Entity Manager closed by someone else (%s must not be used)";
    }
    
    @Override
    public final void entityMappedAsNonAbstract(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.entityMappedAsNonAbstract$str(), name);
    }
    
    protected String entityMappedAsNonAbstract$str() {
        return "HHH000084: Entity [%s] is abstract-class/interface explicitly mapped as non-abstract; be sure to supply entity-names";
    }
    
    @Override
    public final void exceptionHeaderFound(final String exceptionHeader, final String metaInfOrmXml) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.exceptionHeaderFound$str(), exceptionHeader, metaInfOrmXml);
    }
    
    protected String exceptionHeaderFound$str() {
        return "HHH000085: %s %s found";
    }
    
    @Override
    public final void exceptionHeaderNotFound(final String exceptionHeader, final String metaInfOrmXml) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.exceptionHeaderNotFound$str(), exceptionHeader, metaInfOrmXml);
    }
    
    protected String exceptionHeaderNotFound$str() {
        return "HHH000086: %s No %s found";
    }
    
    @Override
    public final void exceptionInAfterTransactionCompletionInterceptor(final Throwable e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.exceptionInAfterTransactionCompletionInterceptor$str(), new Object[0]);
    }
    
    protected String exceptionInAfterTransactionCompletionInterceptor$str() {
        return "HHH000087: Exception in interceptor afterTransactionCompletion()";
    }
    
    @Override
    public final void exceptionInBeforeTransactionCompletionInterceptor(final Throwable e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.exceptionInBeforeTransactionCompletionInterceptor$str(), new Object[0]);
    }
    
    protected String exceptionInBeforeTransactionCompletionInterceptor$str() {
        return "HHH000088: Exception in interceptor beforeTransactionCompletion()";
    }
    
    @Override
    public final void exceptionInSubResolver(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.exceptionInSubResolver$str(), message);
    }
    
    protected String exceptionInSubResolver$str() {
        return "HHH000089: Sub-resolver threw unexpected exception, continuing to next: %s";
    }
    
    @Override
    public final void expectedType(final String name, final String string) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.expectedType$str(), name, string);
    }
    
    protected String expectedType$str() {
        return "HHH000091: Expected type: %s, actual value: %s";
    }
    
    @Override
    public final void expired(final Object key) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.expired$str(), key);
    }
    
    protected String expired$str() {
        return "HHH000092: An item was expired by the cache while it was locked (increase your cache timeout): %s";
    }
    
    @Override
    public final void factoryBoundToJndiName(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.factoryBoundToJndiName$str(), name);
    }
    
    protected String factoryBoundToJndiName$str() {
        return "HHH000094: Bound factory to JNDI name: %s";
    }
    
    @Override
    public final void factoryJndiRename(final String oldName, final String newName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.factoryJndiRename$str(), oldName, newName);
    }
    
    protected String factoryJndiRename$str() {
        return "HHH000096: A factory was renamed from [%s] to [%s] in JNDI";
    }
    
    @Override
    public final void factoryUnboundFromJndiName(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.factoryUnboundFromJndiName$str(), name);
    }
    
    protected String factoryUnboundFromJndiName$str() {
        return "HHH000097: Unbound factory from JNDI name: %s";
    }
    
    @Override
    public final void factoryUnboundFromName(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.factoryUnboundFromName$str(), name);
    }
    
    protected String factoryUnboundFromName$str() {
        return "HHH000098: A factory was unbound from name: %s";
    }
    
    @Override
    public final void failed(final Throwable throwable) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.failed$str(), throwable);
    }
    
    protected String failed$str() {
        return "HHH000099: an assertion failure occurred (this may indicate a bug in Hibernate, but is more likely due to unsafe use of the session): %s";
    }
    
    @Override
    public final void fetchingDatabaseMetadata() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.fetchingDatabaseMetadata$str(), new Object[0]);
    }
    
    protected String fetchingDatabaseMetadata$str() {
        return "HHH000102: Fetching database metadata";
    }
    
    @Override
    public final void flushes(final long flushCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.flushes$str(), (Object)flushCount);
    }
    
    protected String flushes$str() {
        return "HHH000105: Flushes: %s";
    }
    
    @Override
    public final void forcingContainerResourceCleanup() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.forcingContainerResourceCleanup$str(), new Object[0]);
    }
    
    protected String forcingContainerResourceCleanup$str() {
        return "HHH000106: Forcing container resource cleanup on transaction completion";
    }
    
    @Override
    public final void forcingTableUse() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.forcingTableUse$str(), new Object[0]);
    }
    
    protected String forcingTableUse$str() {
        return "HHH000107: Forcing table use for sequence-style generator due to pooled optimizer selection where db does not support pooled sequences";
    }
    
    @Override
    public final void foreignKeys(final Set keySet) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.foreignKeys$str(), keySet);
    }
    
    protected String foreignKeys$str() {
        return "HHH000108: Foreign keys: %s";
    }
    
    @Override
    public final void foundMappingDocument(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.foundMappingDocument$str(), name);
    }
    
    protected String foundMappingDocument$str() {
        return "HHH000109: Found mapping document in jar: %s";
    }
    
    @Override
    public final void guidGenerated(final String result) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.guidGenerated$str(), result);
    }
    
    protected String guidGenerated$str() {
        return "HHH000113: GUID identifier generated: %s";
    }
    
    @Override
    public final void handlingTransientEntity() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.handlingTransientEntity$str(), new Object[0]);
    }
    
    protected String handlingTransientEntity$str() {
        return "HHH000114: Handling transient entity in delete processing";
    }
    
    @Override
    public final void honoringOptimizerSetting(final String none, final String incrementParam, final int incrementSize, final String positiveOrNegative, final int defaultIncrementSize) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.honoringOptimizerSetting$str(), none, incrementParam, incrementSize, positiveOrNegative, defaultIncrementSize);
    }
    
    protected String honoringOptimizerSetting$str() {
        return "HHH000116: Config specified explicit optimizer of [%s], but [%s=%s]; using optimizer [%s] increment default of [%s].";
    }
    
    @Override
    public final void hql(final String hql, final Long valueOf, final Long valueOf2) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.hql$str(), hql, valueOf, valueOf2);
    }
    
    protected String hql$str() {
        return "HHH000117: HQL: %s, time: %sms, rows: %s";
    }
    
    @Override
    public final void hsqldbSupportsOnlyReadCommittedIsolation() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.hsqldbSupportsOnlyReadCommittedIsolation$str(), new Object[0]);
    }
    
    protected String hsqldbSupportsOnlyReadCommittedIsolation$str() {
        return "HHH000118: HSQLDB supports only READ_UNCOMMITTED isolation";
    }
    
    @Override
    public final void hydratingEntitiesCount(final int size) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.hydratingEntitiesCount$str(), (Object)size);
    }
    
    protected String hydratingEntitiesCount$str() {
        return "HHH000119: On EntityLoadContext#clear, hydratingEntities contained [%s] entries";
    }
    
    @Override
    public final void ignoringTableGeneratorConstraints(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.ignoringTableGeneratorConstraints$str(), name);
    }
    
    protected String ignoringTableGeneratorConstraints$str() {
        return "HHH000120: Ignoring unique constraints specified on table generator [%s]";
    }
    
    @Override
    public final void illegalPropertyGetterArgument(final String name, final String propertyName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.illegalPropertyGetterArgument$str(), name, propertyName);
    }
    
    protected String illegalPropertyGetterArgument$str() {
        return "HHH000122: IllegalArgumentException in class: %s, getter method of property: %s";
    }
    
    @Override
    public final void illegalPropertySetterArgument(final String name, final String propertyName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.illegalPropertySetterArgument$str(), name, propertyName);
    }
    
    protected String illegalPropertySetterArgument$str() {
        return "HHH000123: IllegalArgumentException in class: %s, setter method of property: %s";
    }
    
    @Override
    public final void incompleteMappingMetadataCacheProcessing() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.incompleteMappingMetadataCacheProcessing$str(), new Object[0]);
    }
    
    protected String incompleteMappingMetadataCacheProcessing$str() {
        return "HHH000125: Mapping metadata cache was not completely processed";
    }
    
    @Override
    public final void indexes(final Set keySet) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.indexes$str(), keySet);
    }
    
    protected String indexes$str() {
        return "HHH000126: Indexes: %s";
    }
    
    @Override
    public final void couldNotBindJndiListener() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.couldNotBindJndiListener$str(), new Object[0]);
    }
    
    protected String couldNotBindJndiListener$str() {
        return "HHH000127: Could not bind JNDI listener";
    }
    
    @Override
    public final void instantiatingExplicitConnectionProvider(final String providerClassName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.instantiatingExplicitConnectionProvider$str(), providerClassName);
    }
    
    protected String instantiatingExplicitConnectionProvider$str() {
        return "HHH000130: Instantiating explicit connection provider: %s";
    }
    
    @Override
    public final void invalidArrayElementType(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.invalidArrayElementType$str(), message);
    }
    
    protected String invalidArrayElementType$str() {
        return "HHH000132: Array element type error\n%s";
    }
    
    @Override
    public final void invalidEditOfReadOnlyItem(final Object key) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.invalidEditOfReadOnlyItem$str(), key);
    }
    
    protected String invalidEditOfReadOnlyItem$str() {
        return "HHH000134: Application attempted to edit read only item: %s";
    }
    
    @Override
    public final void invalidJndiName(final String name, final JndiNameException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.invalidJndiName$str(), name);
    }
    
    protected String invalidJndiName$str() {
        return "HHH000135: Invalid JNDI name: %s";
    }
    
    @Override
    public final void jaccContextId(final String contextId) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.jaccContextId$str(), contextId);
    }
    
    protected String jaccContextId$str() {
        return "HHH000140: JACC contextID: %s";
    }
    
    @Override
    public final void JavaSqlTypesMappedSameCodeMultipleTimes(final int code, final String old, final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.JavaSqlTypesMappedSameCodeMultipleTimes$str(), (Object)code, old, name);
    }
    
    protected String JavaSqlTypesMappedSameCodeMultipleTimes$str() {
        return "HHH000141: java.sql.Types mapped the same code [%s] multiple times; was [%s]; now [%s]";
    }
    
    protected String bytecodeEnhancementFailed$str() {
        return "HHH000142: Bytecode enhancement failed: %s";
    }
    
    @Override
    public final String bytecodeEnhancementFailed(final String entityName) {
        return String.format(this.getLoggingLocale(), this.bytecodeEnhancementFailed$str(), entityName);
    }
    
    protected String bytecodeEnhancementFailedBecauseOfDefaultConstructor$str() {
        return "HHH000143: Bytecode enhancement failed because no public, protected or package-private default constructor was found for entity: %s. Private constructors don't work with runtime proxies";
    }
    
    @Override
    public final String bytecodeEnhancementFailedBecauseOfDefaultConstructor(final String entityName) {
        return String.format(this.getLoggingLocale(), this.bytecodeEnhancementFailedBecauseOfDefaultConstructor$str(), entityName);
    }
    
    @Override
    public final void jdbcAutoCommitFalseBreaksEjb3Spec(final String autocommit) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.jdbcAutoCommitFalseBreaksEjb3Spec$str(), autocommit);
    }
    
    protected String jdbcAutoCommitFalseBreaksEjb3Spec$str() {
        return "HHH000144: %s = false breaks the EJB3 specification";
    }
    
    protected String jdbcRollbackFailed$str() {
        return "HHH000151: JDBC rollback failed";
    }
    
    @Override
    public final String jdbcRollbackFailed() {
        return String.format(this.getLoggingLocale(), this.jdbcRollbackFailed$str(), new Object[0]);
    }
    
    @Override
    public final void jndiInitialContextProperties(final Hashtable hash) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.jndiInitialContextProperties$str(), hash);
    }
    
    protected String jndiInitialContextProperties$str() {
        return "HHH000154: JNDI InitialContext properties:%s";
    }
    
    @Override
    public final void jndiNameDoesNotHandleSessionFactoryReference(final String sfJNDIName, final ClassCastException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.jndiNameDoesNotHandleSessionFactoryReference$str(), sfJNDIName);
    }
    
    protected String jndiNameDoesNotHandleSessionFactoryReference$str() {
        return "HHH000155: JNDI name %s does not handle a session factory reference";
    }
    
    @Override
    public final void lazyPropertyFetchingAvailable(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.lazyPropertyFetchingAvailable$str(), name);
    }
    
    protected String lazyPropertyFetchingAvailable$str() {
        return "HHH000157: Lazy property fetching available for: %s";
    }
    
    @Override
    public final void loadingCollectionKeyNotFound(final CollectionKey collectionKey) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.loadingCollectionKeyNotFound$str(), collectionKey);
    }
    
    protected String loadingCollectionKeyNotFound$str() {
        return "HHH000159: In CollectionLoadContext#endLoadingCollections, localLoadingCollectionKeys contained [%s], but no LoadingCollectionEntry was found in loadContexts";
    }
    
    @Override
    public final void localLoadingCollectionKeysCount(final int size) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.localLoadingCollectionKeysCount$str(), (Object)size);
    }
    
    protected String localLoadingCollectionKeysCount$str() {
        return "HHH000160: On CollectionLoadContext#cleanup, localLoadingCollectionKeys contained [%s] entries";
    }
    
    @Override
    public final void loggingStatistics() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.loggingStatistics$str(), new Object[0]);
    }
    
    protected String loggingStatistics$str() {
        return "HHH000161: Logging statistics....";
    }
    
    @Override
    public final void logicalConnectionClosed() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.logicalConnectionClosed$str(), new Object[0]);
    }
    
    protected String logicalConnectionClosed$str() {
        return "HHH000162: *** Logical connection closed ***";
    }
    
    @Override
    public final void logicalConnectionReleasingPhysicalConnection() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.logicalConnectionReleasingPhysicalConnection$str(), new Object[0]);
    }
    
    protected String logicalConnectionReleasingPhysicalConnection$str() {
        return "HHH000163: Logical connection releasing its physical connection";
    }
    
    @Override
    public final void maxQueryTime(final long queryExecutionMaxTime) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.maxQueryTime$str(), (Object)queryExecutionMaxTime);
    }
    
    protected String maxQueryTime$str() {
        return "HHH000173: Max query time: %sms";
    }
    
    @Override
    public final void missingArguments(final int anticipatedNumberOfArguments, final int numberOfArguments) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.missingArguments$str(), (Object)anticipatedNumberOfArguments, numberOfArguments);
    }
    
    protected String missingArguments$str() {
        return "HHH000174: Function template anticipated %s arguments, but %s arguments encountered";
    }
    
    @Override
    public final void namedQueryError(final String queryName, final HibernateException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.namedQueryError$str(), queryName);
    }
    
    protected String namedQueryError$str() {
        return "HHH000177: Error in named query: %s";
    }
    
    @Override
    public final void namingExceptionAccessingFactory(final NamingException exception) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.namingExceptionAccessingFactory$str(), exception);
    }
    
    protected String namingExceptionAccessingFactory$str() {
        return "HHH000178: Naming exception occurred accessing factory: %s";
    }
    
    @Override
    public final void narrowingProxy(final Class concreteProxyClass) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.narrowingProxy$str(), concreteProxyClass);
    }
    
    protected String narrowingProxy$str() {
        return "HHH000179: Narrowing proxy to %s - this operation breaks ==";
    }
    
    @Override
    public final void needsLimit() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.needsLimit$str(), new Object[0]);
    }
    
    protected String needsLimit$str() {
        return "HHH000180: FirstResult/maxResults specified on polymorphic query; applying in memory";
    }
    
    @Override
    public final void noAppropriateConnectionProvider() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.noAppropriateConnectionProvider$str(), new Object[0]);
    }
    
    protected String noAppropriateConnectionProvider$str() {
        return "HHH000181: No appropriate connection provider encountered, assuming application will be supplying connections";
    }
    
    @Override
    public final void noDefaultConstructor(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.noDefaultConstructor$str(), name);
    }
    
    protected String noDefaultConstructor$str() {
        return "HHH000182: No default (no-argument) constructor for class: %s (class must be instantiated by Interceptor)";
    }
    
    @Override
    public final void noPersistentClassesFound(final String query) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.noPersistentClassesFound$str(), query);
    }
    
    protected String noPersistentClassesFound$str() {
        return "HHH000183: no persistent classes found for query class: %s";
    }
    
    @Override
    public final void noSessionFactoryWithJndiName(final String sfJNDIName, final NameNotFoundException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.noSessionFactoryWithJndiName$str(), sfJNDIName);
    }
    
    protected String noSessionFactoryWithJndiName$str() {
        return "HHH000184: No session factory with JNDI name %s";
    }
    
    @Override
    public final void optimisticLockFailures(final long optimisticFailureCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.optimisticLockFailures$str(), (Object)optimisticFailureCount);
    }
    
    protected String optimisticLockFailures$str() {
        return "HHH000187: Optimistic lock failures: %s";
    }
    
    @Override
    public final void overridingTransactionStrategyDangerous(final String transactionStrategy) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.overridingTransactionStrategyDangerous$str(), transactionStrategy);
    }
    
    protected String overridingTransactionStrategyDangerous$str() {
        return "HHH000193: Overriding %s is dangerous, this might break the EJB3 specification implementation";
    }
    
    @Override
    public final void packageNotFound(final String packageName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.packageNotFound$str(), packageName);
    }
    
    protected String packageNotFound$str() {
        return "HHH000194: Package not found or no package-info.java: %s";
    }
    
    @Override
    public final void linkageError(final String packageName, final LinkageError e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.linkageError$str(), packageName);
    }
    
    protected String linkageError$str() {
        return "HHH000195: LinkageError while attempting to load package: %s";
    }
    
    @Override
    public final void parsingXmlError(final int lineNumber, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.parsingXmlError$str(), (Object)lineNumber, message);
    }
    
    protected String parsingXmlError$str() {
        return "HHH000196: Error parsing XML: (%s) %s";
    }
    
    @Override
    public final void parsingXmlErrorForFile(final String file, final int lineNumber, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.parsingXmlErrorForFile$str(), file, lineNumber, message);
    }
    
    protected String parsingXmlErrorForFile$str() {
        return "HHH000197: Error parsing XML: %s(%s) %s";
    }
    
    @Override
    public final void parsingXmlWarning(final int lineNumber, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.parsingXmlWarning$str(), (Object)lineNumber, message);
    }
    
    protected String parsingXmlWarning$str() {
        return "HHH000198: Warning parsing XML: (%s) %s";
    }
    
    @Override
    public final void parsingXmlWarningForFile(final String file, final int lineNumber, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.parsingXmlWarningForFile$str(), file, lineNumber, message);
    }
    
    protected String parsingXmlWarningForFile$str() {
        return "HHH000199: Warning parsing XML: %s(%s) %s";
    }
    
    @Override
    public final void persistenceProviderCallerDoesNotImplementEjb3SpecCorrectly() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.persistenceProviderCallerDoesNotImplementEjb3SpecCorrectly$str(), new Object[0]);
    }
    
    protected String persistenceProviderCallerDoesNotImplementEjb3SpecCorrectly$str() {
        return "HHH000200: Persistence provider caller does not implement the EJB3 spec correctly.PersistenceUnitInfo.getNewTempClassLoader() is null.";
    }
    
    @Override
    public final void pooledOptimizerReportedInitialValue(final IntegralDataTypeHolder value) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.pooledOptimizerReportedInitialValue$str(), value);
    }
    
    protected String pooledOptimizerReportedInitialValue$str() {
        return "HHH000201: Pooled optimizer source reported [%s] as the initial value; use of 1 or greater highly recommended";
    }
    
    @Override
    public final void preparedStatementAlreadyInBatch(final String sql) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.preparedStatementAlreadyInBatch$str(), sql);
    }
    
    protected String preparedStatementAlreadyInBatch$str() {
        return "HHH000202: PreparedStatement was already in the batch, [%s].";
    }
    
    @Override
    public final void processEqualityExpression() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.processEqualityExpression$str(), new Object[0]);
    }
    
    protected String processEqualityExpression$str() {
        return "HHH000203: processEqualityExpression() : No expression to process";
    }
    
    @Override
    public final void processingPersistenceUnitInfoName(final String persistenceUnitName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.processingPersistenceUnitInfoName$str(), persistenceUnitName);
    }
    
    protected String processingPersistenceUnitInfoName$str() {
        return "HHH000204: Processing PersistenceUnitInfo [name: %s]";
    }
    
    @Override
    public final void propertiesLoaded(final Properties maskOut) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.propertiesLoaded$str(), maskOut);
    }
    
    protected String propertiesLoaded$str() {
        return "HHH000205: Loaded properties from resource hibernate.properties: %s";
    }
    
    @Override
    public final void propertiesNotFound() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.propertiesNotFound$str(), new Object[0]);
    }
    
    protected String propertiesNotFound$str() {
        return "HHH000206: 'hibernate.properties' not found";
    }
    
    @Override
    public final void propertyNotFound(final String property) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.propertyNotFound$str(), property);
    }
    
    protected String propertyNotFound$str() {
        return "HHH000207: Property '%s' not found in class but described in <mapping-file/> (possible typo error)";
    }
    
    @Override
    public final void proxoolProviderClassNotFound(final String proxoolProviderClassName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.proxoolProviderClassNotFound$str(), proxoolProviderClassName);
    }
    
    protected String proxoolProviderClassNotFound$str() {
        return "HHH000209: proxool properties were encountered, but the %s provider class was not found on the classpath; these properties are going to be ignored.";
    }
    
    @Override
    public final void queriesExecuted(final long queryExecutionCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.queriesExecuted$str(), (Object)queryExecutionCount);
    }
    
    protected String queriesExecuted$str() {
        return "HHH000210: Queries executed to database: %s";
    }
    
    @Override
    public final void queryCacheHits(final long queryCacheHitCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.queryCacheHits$str(), (Object)queryCacheHitCount);
    }
    
    protected String queryCacheHits$str() {
        return "HHH000213: Query cache hits: %s";
    }
    
    @Override
    public final void queryCacheMisses(final long queryCacheMissCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.queryCacheMisses$str(), (Object)queryCacheMissCount);
    }
    
    protected String queryCacheMisses$str() {
        return "HHH000214: Query cache misses: %s";
    }
    
    @Override
    public final void queryCachePuts(final long queryCachePutCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.queryCachePuts$str(), (Object)queryCachePutCount);
    }
    
    protected String queryCachePuts$str() {
        return "HHH000215: Query cache puts: %s";
    }
    
    @Override
    public final void rdmsOs2200Dialect() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.rdmsOs2200Dialect$str(), new Object[0]);
    }
    
    protected String rdmsOs2200Dialect$str() {
        return "HHH000218: RDMSOS2200Dialect version: 1.0";
    }
    
    @Override
    public final void readingCachedMappings(final File cachedFile) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.readingCachedMappings$str(), cachedFile);
    }
    
    protected String readingCachedMappings$str() {
        return "HHH000219: Reading mappings from cache file: %s";
    }
    
    @Override
    public final void readingMappingsFromFile(final String path) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.readingMappingsFromFile$str(), path);
    }
    
    protected String readingMappingsFromFile$str() {
        return "HHH000220: Reading mappings from file: %s";
    }
    
    @Override
    public final void readingMappingsFromResource(final String resourceName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.readingMappingsFromResource$str(), resourceName);
    }
    
    protected String readingMappingsFromResource$str() {
        return "HHH000221: Reading mappings from resource: %s";
    }
    
    @Override
    public final void readOnlyCacheConfiguredForMutableCollection(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.readOnlyCacheConfiguredForMutableCollection$str(), name);
    }
    
    protected String readOnlyCacheConfiguredForMutableCollection$str() {
        return "HHH000222: read-only cache configured for mutable collection [%s]";
    }
    
    @Override
    public final void recognizedObsoleteHibernateNamespace(final String oldHibernateNamespace, final String hibernateNamespace) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.recognizedObsoleteHibernateNamespace$str(), oldHibernateNamespace, hibernateNamespace);
    }
    
    protected String recognizedObsoleteHibernateNamespace$str() {
        return "HHH000223: Recognized obsolete hibernate namespace %s. Use namespace %s instead. Refer to Hibernate 3.6 Migration Guide";
    }
    
    @Override
    public final void renamedProperty(final Object propertyName, final Object newPropertyName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.renamedProperty$str(), propertyName, newPropertyName);
    }
    
    protected String renamedProperty$str() {
        return "HHH000225: Property [%s] has been renamed to [%s]; update your properties appropriately";
    }
    
    @Override
    public final void requiredDifferentProvider(final String provider) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.requiredDifferentProvider$str(), provider);
    }
    
    protected String requiredDifferentProvider$str() {
        return "HHH000226: Required a different provider: %s";
    }
    
    @Override
    public final void runningHbm2ddlSchemaExport() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.runningHbm2ddlSchemaExport$str(), new Object[0]);
    }
    
    protected String runningHbm2ddlSchemaExport$str() {
        return "HHH000227: Running hbm2ddl schema export";
    }
    
    @Override
    public final void runningHbm2ddlSchemaUpdate() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.runningHbm2ddlSchemaUpdate$str(), new Object[0]);
    }
    
    protected String runningHbm2ddlSchemaUpdate$str() {
        return "HHH000228: Running hbm2ddl schema update";
    }
    
    @Override
    public final void runningSchemaValidator() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.runningSchemaValidator$str(), new Object[0]);
    }
    
    protected String runningSchemaValidator$str() {
        return "HHH000229: Running schema validator";
    }
    
    @Override
    public final void schemaExportComplete() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.schemaExportComplete$str(), new Object[0]);
    }
    
    protected String schemaExportComplete$str() {
        return "HHH000230: Schema export complete";
    }
    
    @Override
    public final void schemaExportUnsuccessful(final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.schemaExportUnsuccessful$str(), new Object[0]);
    }
    
    protected String schemaExportUnsuccessful$str() {
        return "HHH000231: Schema export unsuccessful";
    }
    
    @Override
    public final void schemaUpdateComplete() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.schemaUpdateComplete$str(), new Object[0]);
    }
    
    protected String schemaUpdateComplete$str() {
        return "HHH000232: Schema update complete";
    }
    
    @Override
    public final void scopingTypesToSessionFactoryAfterAlreadyScoped(final SessionFactoryImplementor factory, final SessionFactoryImplementor factory2) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.scopingTypesToSessionFactoryAfterAlreadyScoped$str(), factory, factory2);
    }
    
    protected String scopingTypesToSessionFactoryAfterAlreadyScoped$str() {
        return "HHH000233: Scoping types to session factory %s after already scoped %s";
    }
    
    @Override
    public final void searchingForMappingDocuments(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.searchingForMappingDocuments$str(), name);
    }
    
    protected String searchingForMappingDocuments$str() {
        return "HHH000235: Searching for mapping documents in jar: %s";
    }
    
    @Override
    public final void secondLevelCacheHits(final long secondLevelCacheHitCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.secondLevelCacheHits$str(), (Object)secondLevelCacheHitCount);
    }
    
    protected String secondLevelCacheHits$str() {
        return "HHH000237: Second level cache hits: %s";
    }
    
    @Override
    public final void secondLevelCacheMisses(final long secondLevelCacheMissCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.secondLevelCacheMisses$str(), (Object)secondLevelCacheMissCount);
    }
    
    protected String secondLevelCacheMisses$str() {
        return "HHH000238: Second level cache misses: %s";
    }
    
    @Override
    public final void secondLevelCachePuts(final long secondLevelCachePutCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.secondLevelCachePuts$str(), (Object)secondLevelCachePutCount);
    }
    
    protected String secondLevelCachePuts$str() {
        return "HHH000239: Second level cache puts: %s";
    }
    
    @Override
    public final void serviceProperties(final Properties properties) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.serviceProperties$str(), properties);
    }
    
    protected String serviceProperties$str() {
        return "HHH000240: Service properties: %s";
    }
    
    @Override
    public final void sessionsClosed(final long sessionCloseCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.sessionsClosed$str(), (Object)sessionCloseCount);
    }
    
    protected String sessionsClosed$str() {
        return "HHH000241: Sessions closed: %s";
    }
    
    @Override
    public final void sessionsOpened(final long sessionOpenCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.sessionsOpened$str(), (Object)sessionOpenCount);
    }
    
    protected String sessionsOpened$str() {
        return "HHH000242: Sessions opened: %s";
    }
    
    @Override
    public final void splitQueries(final String sourceQuery, final int length) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.splitQueries$str(), sourceQuery, length);
    }
    
    protected String splitQueries$str() {
        return "HHH000245: Manipulation query [%s] resulted in [%s] split queries";
    }
    
    @Override
    public final void sqlWarning(final int errorCode, final String sqlState) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.sqlWarning$str(), (Object)errorCode, sqlState);
    }
    
    protected String sqlWarning$str() {
        return "HHH000247: SQL Error: %s, SQLState: %s";
    }
    
    @Override
    public final void startingQueryCache(final String region) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.startingQueryCache$str(), region);
    }
    
    protected String startingQueryCache$str() {
        return "HHH000248: Starting query cache at region: %s";
    }
    
    @Override
    public final void startingServiceAtJndiName(final String boundName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.startingServiceAtJndiName$str(), boundName);
    }
    
    protected String startingServiceAtJndiName$str() {
        return "HHH000249: Starting service at JNDI name: %s";
    }
    
    @Override
    public final void startingUpdateTimestampsCache(final String region) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.startingUpdateTimestampsCache$str(), region);
    }
    
    protected String startingUpdateTimestampsCache$str() {
        return "HHH000250: Starting update timestamps cache at region: %s";
    }
    
    @Override
    public final void startTime(final long startTime) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.startTime$str(), (Object)startTime);
    }
    
    protected String startTime$str() {
        return "HHH000251: Start time: %s";
    }
    
    @Override
    public final void statementsClosed(final long closeStatementCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.statementsClosed$str(), (Object)closeStatementCount);
    }
    
    protected String statementsClosed$str() {
        return "HHH000252: Statements closed: %s";
    }
    
    @Override
    public final void statementsPrepared(final long prepareStatementCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.statementsPrepared$str(), (Object)prepareStatementCount);
    }
    
    protected String statementsPrepared$str() {
        return "HHH000253: Statements prepared: %s";
    }
    
    @Override
    public final void stoppingService() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.stoppingService$str(), new Object[0]);
    }
    
    protected String stoppingService$str() {
        return "HHH000255: Stopping service";
    }
    
    @Override
    public final void subResolverException(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.subResolverException$str(), message);
    }
    
    protected String subResolverException$str() {
        return "HHH000257: sub-resolver threw unexpected exception, continuing to next: %s";
    }
    
    @Override
    public final void successfulTransactions(final long committedTransactionCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.successfulTransactions$str(), (Object)committedTransactionCount);
    }
    
    protected String successfulTransactions$str() {
        return "HHH000258: Successful transactions: %s";
    }
    
    @Override
    public final void synchronizationAlreadyRegistered(final Synchronization synchronization) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.synchronizationAlreadyRegistered$str(), synchronization);
    }
    
    protected String synchronizationAlreadyRegistered$str() {
        return "HHH000259: Synchronization [%s] was already registered";
    }
    
    @Override
    public final void synchronizationFailed(final Synchronization synchronization, final Throwable t) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.synchronizationFailed$str(), synchronization, t);
    }
    
    protected String synchronizationFailed$str() {
        return "HHH000260: Exception calling user Synchronization [%s]: %s";
    }
    
    @Override
    public final void tableFound(final String string) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.tableFound$str(), string);
    }
    
    protected String tableFound$str() {
        return "HHH000261: Table found: %s";
    }
    
    @Override
    public final void tableNotFound(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.tableNotFound$str(), name);
    }
    
    protected String tableNotFound$str() {
        return "HHH000262: Table not found: %s";
    }
    
    @Override
    public final void multipleTablesFound(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.multipleTablesFound$str(), name);
    }
    
    protected String multipleTablesFound$str() {
        return "HHH000263: More than one table found: %s";
    }
    
    @Override
    public final void transactions(final long transactionCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.transactions$str(), (Object)transactionCount);
    }
    
    protected String transactions$str() {
        return "HHH000266: Transactions: %s";
    }
    
    @Override
    public final void transactionStartedOnNonRootSession() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.transactionStartedOnNonRootSession$str(), new Object[0]);
    }
    
    protected String transactionStartedOnNonRootSession$str() {
        return "HHH000267: Transaction started on non-root session";
    }
    
    @Override
    public final void transactionStrategy(final String strategyClassName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.transactionStrategy$str(), strategyClassName);
    }
    
    protected String transactionStrategy$str() {
        return "HHH000268: Transaction strategy: %s";
    }
    
    @Override
    public final void typeDefinedNoRegistrationKeys(final Object type) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.typeDefinedNoRegistrationKeys$str(), type);
    }
    
    protected String typeDefinedNoRegistrationKeys$str() {
        return "HHH000269: Type [%s] defined no registration keys; ignoring";
    }
    
    @Override
    public final void typeRegistrationKeyOverridesPrevious(final String key, final Type old) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.typeRegistrationKeyOverridesPrevious$str(), key, old);
    }
    
    protected String typeRegistrationKeyOverridesPrevious$str() {
        return "HHH000270: Type registration key [%s] overrode previous key: %s";
    }
    
    @Override
    public final void unableToAccessEjb3Configuration(final NamingException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToAccessEjb3Configuration$str(), new Object[0]);
    }
    
    protected String unableToAccessEjb3Configuration$str() {
        return "HHH000271: Naming exception occurred accessing Ejb3Configuration";
    }
    
    @Override
    public final void unableToAccessSessionFactory(final String sfJNDIName, final NamingException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToAccessSessionFactory$str(), sfJNDIName);
    }
    
    protected String unableToAccessSessionFactory$str() {
        return "HHH000272: Error while accessing session factory with JNDI name %s";
    }
    
    @Override
    public final void unableToAccessTypeInfoResultSet(final String string) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToAccessTypeInfoResultSet$str(), string);
    }
    
    protected String unableToAccessTypeInfoResultSet$str() {
        return "HHH000273: Error accessing type info result set: %s";
    }
    
    @Override
    public final void unableToApplyConstraints(final String className, final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToApplyConstraints$str(), className);
    }
    
    protected String unableToApplyConstraints$str() {
        return "HHH000274: Unable to apply constraints on DDL for %s";
    }
    
    @Override
    public final void unableToBindEjb3ConfigurationToJndi(final JndiException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToBindEjb3ConfigurationToJndi$str(), new Object[0]);
    }
    
    protected String unableToBindEjb3ConfigurationToJndi$str() {
        return "HHH000276: Could not bind Ejb3Configuration to JNDI";
    }
    
    @Override
    public final void unableToBindFactoryToJndi(final JndiException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToBindFactoryToJndi$str(), new Object[0]);
    }
    
    protected String unableToBindFactoryToJndi$str() {
        return "HHH000277: Could not bind factory to JNDI";
    }
    
    @Override
    public final void unableToBindValueToParameter(final String nullSafeToString, final int index, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToBindValueToParameter$str(), nullSafeToString, index, message);
    }
    
    protected String unableToBindValueToParameter$str() {
        return "HHH000278: Could not bind value '%s' to parameter: %s; %s";
    }
    
    @Override
    public final void unableToBuildEnhancementMetamodel(final String className) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToBuildEnhancementMetamodel$str(), className);
    }
    
    protected String unableToBuildEnhancementMetamodel$str() {
        return "HHH000279: Unable to build enhancement metamodel for %s";
    }
    
    @Override
    public final void unableToBuildSessionFactoryUsingMBeanClasspath(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToBuildSessionFactoryUsingMBeanClasspath$str(), message);
    }
    
    protected String unableToBuildSessionFactoryUsingMBeanClasspath$str() {
        return "HHH000280: Could not build SessionFactory using the MBean classpath - will try again using client classpath: %s";
    }
    
    @Override
    public final void unableToCleanUpCallableStatement(final SQLException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToCleanUpCallableStatement$str(), new Object[0]);
    }
    
    protected String unableToCleanUpCallableStatement$str() {
        return "HHH000281: Unable to clean up callable statement";
    }
    
    @Override
    public final void unableToCleanUpPreparedStatement(final SQLException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToCleanUpPreparedStatement$str(), new Object[0]);
    }
    
    protected String unableToCleanUpPreparedStatement$str() {
        return "HHH000282: Unable to clean up prepared statement";
    }
    
    @Override
    public final void unableToCleanupTemporaryIdTable(final Throwable t) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToCleanupTemporaryIdTable$str(), t);
    }
    
    protected String unableToCleanupTemporaryIdTable$str() {
        return "HHH000283: Unable to cleanup temporary id table after use [%s]";
    }
    
    @Override
    public final void unableToCloseInitialContext(final String string) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToCloseInitialContext$str(), string);
    }
    
    protected String unableToCloseInitialContext$str() {
        return "HHH000285: Error closing InitialContext [%s]";
    }
    
    @Override
    public final void unableToCloseInputFiles(final String name, final IOException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToCloseInputFiles$str(), name);
    }
    
    protected String unableToCloseInputFiles$str() {
        return "HHH000286: Error closing input files: %s";
    }
    
    @Override
    public final void unableToCloseInputStream(final IOException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToCloseInputStream$str(), new Object[0]);
    }
    
    protected String unableToCloseInputStream$str() {
        return "HHH000287: Could not close input stream";
    }
    
    @Override
    public final void unableToCloseInputStreamForResource(final String resourceName, final IOException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToCloseInputStreamForResource$str(), resourceName);
    }
    
    protected String unableToCloseInputStreamForResource$str() {
        return "HHH000288: Could not close input stream for %s";
    }
    
    @Override
    public final void unableToCloseIterator(final SQLException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, e, this.unableToCloseIterator$str(), new Object[0]);
    }
    
    protected String unableToCloseIterator$str() {
        return "HHH000289: Unable to close iterator";
    }
    
    @Override
    public final void unableToCloseJar(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToCloseJar$str(), message);
    }
    
    protected String unableToCloseJar$str() {
        return "HHH000290: Could not close jar: %s";
    }
    
    @Override
    public final void unableToCloseOutputFile(final String outputFile, final IOException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToCloseOutputFile$str(), outputFile);
    }
    
    protected String unableToCloseOutputFile$str() {
        return "HHH000291: Error closing output file: %s";
    }
    
    @Override
    public final void unableToCloseOutputStream(final IOException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToCloseOutputStream$str(), new Object[0]);
    }
    
    protected String unableToCloseOutputStream$str() {
        return "HHH000292: IOException occurred closing output stream";
    }
    
    @Override
    public final void unableToCloseSession(final HibernateException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToCloseSession$str(), new Object[0]);
    }
    
    protected String unableToCloseSession$str() {
        return "HHH000294: Could not close session";
    }
    
    @Override
    public final void unableToCloseSessionDuringRollback(final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToCloseSessionDuringRollback$str(), new Object[0]);
    }
    
    protected String unableToCloseSessionDuringRollback$str() {
        return "HHH000295: Could not close session during rollback";
    }
    
    @Override
    public final void unableToCloseStream(final IOException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToCloseStream$str(), new Object[0]);
    }
    
    protected String unableToCloseStream$str() {
        return "HHH000296: IOException occurred closing stream";
    }
    
    @Override
    public final void unableToCloseStreamError(final IOException error) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToCloseStreamError$str(), error);
    }
    
    protected String unableToCloseStreamError$str() {
        return "HHH000297: Could not close stream on hibernate.properties: %s";
    }
    
    protected String unableToCommitJta$str() {
        return "HHH000298: JTA commit failed";
    }
    
    @Override
    public final String unableToCommitJta() {
        return String.format(this.getLoggingLocale(), this.unableToCommitJta$str(), new Object[0]);
    }
    
    @Override
    public final void unableToCompleteSchemaUpdate(final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToCompleteSchemaUpdate$str(), new Object[0]);
    }
    
    protected String unableToCompleteSchemaUpdate$str() {
        return "HHH000299: Could not complete schema update";
    }
    
    @Override
    public final void unableToCompleteSchemaValidation(final SQLException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToCompleteSchemaValidation$str(), new Object[0]);
    }
    
    protected String unableToCompleteSchemaValidation$str() {
        return "HHH000300: Could not complete schema validation";
    }
    
    @Override
    public final void unableToConfigureSqlExceptionConverter(final HibernateException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToConfigureSqlExceptionConverter$str(), e);
    }
    
    protected String unableToConfigureSqlExceptionConverter$str() {
        return "HHH000301: Unable to configure SQLExceptionConverter: %s";
    }
    
    @Override
    public final void unableToConstructCurrentSessionContext(final String impl, final Throwable e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToConstructCurrentSessionContext$str(), impl);
    }
    
    protected String unableToConstructCurrentSessionContext$str() {
        return "HHH000302: Unable to construct current session context [%s]";
    }
    
    @Override
    public final void unableToConstructSqlExceptionConverter(final Throwable t) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToConstructSqlExceptionConverter$str(), t);
    }
    
    protected String unableToConstructSqlExceptionConverter$str() {
        return "HHH000303: Unable to construct instance of specified SQLExceptionConverter: %s";
    }
    
    @Override
    public final void unableToCopySystemProperties() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToCopySystemProperties$str(), new Object[0]);
    }
    
    protected String unableToCopySystemProperties$str() {
        return "HHH000304: Could not copy system properties, system properties will be ignored";
    }
    
    @Override
    public final void unableToCreateProxyFactory(final String entityName, final HibernateException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToCreateProxyFactory$str(), entityName);
    }
    
    protected String unableToCreateProxyFactory$str() {
        return "HHH000305: Could not create proxy factory for:%s";
    }
    
    @Override
    public final void unableToCreateSchema(final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToCreateSchema$str(), new Object[0]);
    }
    
    protected String unableToCreateSchema$str() {
        return "HHH000306: Error creating schema ";
    }
    
    @Override
    public final void unableToDeserializeCache(final String path, final SerializationException error) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToDeserializeCache$str(), path, error);
    }
    
    protected String unableToDeserializeCache$str() {
        return "HHH000307: Could not deserialize cache file [%s]: %s";
    }
    
    @Override
    public final void unableToDestroyCache(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToDestroyCache$str(), message);
    }
    
    protected String unableToDestroyCache$str() {
        return "HHH000308: Unable to destroy cache: %s";
    }
    
    @Override
    public final void unableToDestroyQueryCache(final String region, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToDestroyQueryCache$str(), region, message);
    }
    
    protected String unableToDestroyQueryCache$str() {
        return "HHH000309: Unable to destroy query cache: %s: %s";
    }
    
    @Override
    public final void unableToDestroyUpdateTimestampsCache(final String region, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToDestroyUpdateTimestampsCache$str(), region, message);
    }
    
    protected String unableToDestroyUpdateTimestampsCache$str() {
        return "HHH000310: Unable to destroy update timestamps cache: %s: %s";
    }
    
    protected String unableToDetermineTransactionStatus$str() {
        return "HHH000312: Could not determine transaction status";
    }
    
    @Override
    public final String unableToDetermineTransactionStatus() {
        return String.format(this.getLoggingLocale(), this.unableToDetermineTransactionStatus$str(), new Object[0]);
    }
    
    protected String unableToDetermineTransactionStatusAfterCommit$str() {
        return "HHH000313: Could not determine transaction status after commit";
    }
    
    @Override
    public final String unableToDetermineTransactionStatusAfterCommit() {
        return String.format(this.getLoggingLocale(), this.unableToDetermineTransactionStatusAfterCommit$str(), new Object[0]);
    }
    
    @Override
    public final void unableToDropTemporaryIdTable(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToDropTemporaryIdTable$str(), message);
    }
    
    protected String unableToDropTemporaryIdTable$str() {
        return "HHH000314: Unable to evictData temporary id table after use [%s]";
    }
    
    @Override
    public final void unableToExecuteBatch(final Exception e, final String sql) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToExecuteBatch$str(), e, sql);
    }
    
    protected String unableToExecuteBatch$str() {
        return "HHH000315: Exception executing batch [%s], SQL: %s";
    }
    
    @Override
    public final void unableToExecuteResolver(final DialectResolver abstractDialectResolver, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToExecuteResolver$str(), abstractDialectResolver, message);
    }
    
    protected String unableToExecuteResolver$str() {
        return "HHH000316: Error executing resolver [%s]: %s";
    }
    
    @Override
    public final void unableToFindPersistenceXmlInClasspath() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToFindPersistenceXmlInClasspath$str(), new Object[0]);
    }
    
    protected String unableToFindPersistenceXmlInClasspath$str() {
        return "HHH000318: Could not find any META-INF/persistence.xml file in the classpath";
    }
    
    @Override
    public final void unableToGetDatabaseMetadata(final SQLException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToGetDatabaseMetadata$str(), new Object[0]);
    }
    
    protected String unableToGetDatabaseMetadata$str() {
        return "HHH000319: Could not get database metadata";
    }
    
    @Override
    public final void unableToInstantiateConfiguredSchemaNameResolver(final String resolverClassName, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToInstantiateConfiguredSchemaNameResolver$str(), resolverClassName, message);
    }
    
    protected String unableToInstantiateConfiguredSchemaNameResolver$str() {
        return "HHH000320: Unable to instantiate configured schema name resolver [%s] %s";
    }
    
    @Override
    public final void unableToLocateCustomOptimizerClass(final String type) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToLocateCustomOptimizerClass$str(), type);
    }
    
    protected String unableToLocateCustomOptimizerClass$str() {
        return "HHH000321: Unable to interpret specified optimizer [%s], falling back to noop";
    }
    
    @Override
    public final void unableToInstantiateOptimizer(final String type) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToInstantiateOptimizer$str(), type);
    }
    
    protected String unableToInstantiateOptimizer$str() {
        return "HHH000322: Unable to instantiate specified optimizer [%s], falling back to noop";
    }
    
    @Override
    public final void unableToInstantiateUuidGenerationStrategy(final Exception ignore) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToInstantiateUuidGenerationStrategy$str(), ignore);
    }
    
    protected String unableToInstantiateUuidGenerationStrategy$str() {
        return "HHH000325: Unable to instantiate UUID generation strategy class: %s";
    }
    
    @Override
    public final void unableToJoinTransaction(final String transactionStrategy) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToJoinTransaction$str(), transactionStrategy);
    }
    
    protected String unableToJoinTransaction$str() {
        return "HHH000326: Cannot join transaction: do not override %s";
    }
    
    @Override
    public final void unableToLoadCommand(final HibernateException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, e, this.unableToLoadCommand$str(), new Object[0]);
    }
    
    protected String unableToLoadCommand$str() {
        return "HHH000327: Error performing load command";
    }
    
    @Override
    public final void unableToLoadDerbyDriver(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToLoadDerbyDriver$str(), message);
    }
    
    protected String unableToLoadDerbyDriver$str() {
        return "HHH000328: Unable to load/access derby driver class sysinfo to check versions: %s";
    }
    
    @Override
    public final void unableToLoadProperties() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToLoadProperties$str(), new Object[0]);
    }
    
    protected String unableToLoadProperties$str() {
        return "HHH000329: Problem loading properties from hibernate.properties";
    }
    
    protected String unableToLocateConfigFile$str() {
        return "HHH000330: Unable to locate config file: %s";
    }
    
    @Override
    public final String unableToLocateConfigFile(final String path) {
        return String.format(this.getLoggingLocale(), this.unableToLocateConfigFile$str(), path);
    }
    
    @Override
    public final void unableToLocateConfiguredSchemaNameResolver(final String resolverClassName, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToLocateConfiguredSchemaNameResolver$str(), resolverClassName, message);
    }
    
    protected String unableToLocateConfiguredSchemaNameResolver$str() {
        return "HHH000331: Unable to locate configured schema name resolver class [%s] %s";
    }
    
    @Override
    public final void unableToLocateMBeanServer() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToLocateMBeanServer$str(), new Object[0]);
    }
    
    protected String unableToLocateMBeanServer$str() {
        return "HHH000332: Unable to locate MBeanServer on JMX service shutdown";
    }
    
    @Override
    public final void unableToLocateUuidGenerationStrategy(final String strategyClassName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToLocateUuidGenerationStrategy$str(), strategyClassName);
    }
    
    protected String unableToLocateUuidGenerationStrategy$str() {
        return "HHH000334: Unable to locate requested UUID generation strategy class: %s";
    }
    
    @Override
    public final void unableToLogSqlWarnings(final SQLException sqle) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToLogSqlWarnings$str(), sqle);
    }
    
    protected String unableToLogSqlWarnings$str() {
        return "HHH000335: Unable to log SQLWarnings: %s";
    }
    
    @Override
    public final void unableToLogWarnings(final SQLException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToLogWarnings$str(), new Object[0]);
    }
    
    protected String unableToLogWarnings$str() {
        return "HHH000336: Could not log warnings";
    }
    
    @Override
    public final void unableToMarkForRollbackOnPersistenceException(final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToMarkForRollbackOnPersistenceException$str(), new Object[0]);
    }
    
    protected String unableToMarkForRollbackOnPersistenceException$str() {
        return "HHH000337: Unable to mark for rollback on PersistenceException: ";
    }
    
    @Override
    public final void unableToMarkForRollbackOnTransientObjectException(final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToMarkForRollbackOnTransientObjectException$str(), new Object[0]);
    }
    
    protected String unableToMarkForRollbackOnTransientObjectException$str() {
        return "HHH000338: Unable to mark for rollback on TransientObjectException: ";
    }
    
    @Override
    public final void unableToObtainConnectionMetadata(final SQLException error) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToObtainConnectionMetadata$str(), error);
    }
    
    protected String unableToObtainConnectionMetadata$str() {
        return "HHH000339: Could not obtain connection metadata: %s";
    }
    
    @Override
    public final void unableToObtainConnectionToQueryMetadata(final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToObtainConnectionToQueryMetadata$str(), new Object[0]);
    }
    
    protected String unableToObtainConnectionToQueryMetadata$str() {
        return "HHH000342: Could not obtain connection to query metadata";
    }
    
    @Override
    public final void unableToObtainInitialContext(final NamingException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToObtainInitialContext$str(), new Object[0]);
    }
    
    protected String unableToObtainInitialContext$str() {
        return "HHH000343: Could not obtain initial context";
    }
    
    @Override
    public final void unableToParseMetadata(final String packageName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToParseMetadata$str(), packageName);
    }
    
    protected String unableToParseMetadata$str() {
        return "HHH000344: Could not parse the package-level metadata [%s]";
    }
    
    protected String unableToPerformJdbcCommit$str() {
        return "HHH000345: JDBC commit failed";
    }
    
    @Override
    public final String unableToPerformJdbcCommit() {
        return String.format(this.getLoggingLocale(), this.unableToPerformJdbcCommit$str(), new Object[0]);
    }
    
    @Override
    public final void unableToPerformManagedFlush(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToPerformManagedFlush$str(), message);
    }
    
    protected String unableToPerformManagedFlush$str() {
        return "HHH000346: Error during managed flush [%s]";
    }
    
    protected String unableToQueryDatabaseMetadata$str() {
        return "HHH000347: Unable to query java.sql.DatabaseMetaData";
    }
    
    @Override
    public final String unableToQueryDatabaseMetadata() {
        return String.format(this.getLoggingLocale(), this.unableToQueryDatabaseMetadata$str(), new Object[0]);
    }
    
    @Override
    public final void unableToReadClass(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToReadClass$str(), message);
    }
    
    protected String unableToReadClass$str() {
        return "HHH000348: Unable to read class: %s";
    }
    
    @Override
    public final void unableToReadColumnValueFromResultSet(final String name, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToReadColumnValueFromResultSet$str(), name, message);
    }
    
    protected String unableToReadColumnValueFromResultSet$str() {
        return "HHH000349: Could not read column value from result set: %s; %s";
    }
    
    protected String unableToReadHiValue$str() {
        return "HHH000350: Could not read a hi value - you need to populate the table: %s";
    }
    
    @Override
    public final String unableToReadHiValue(final String tableName) {
        return String.format(this.getLoggingLocale(), this.unableToReadHiValue$str(), tableName);
    }
    
    @Override
    public final void unableToReadOrInitHiValue(final SQLException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToReadOrInitHiValue$str(), new Object[0]);
    }
    
    protected String unableToReadOrInitHiValue$str() {
        return "HHH000351: Could not read or init a hi value";
    }
    
    @Override
    public final void unableToReleaseBatchStatement() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToReleaseBatchStatement$str(), new Object[0]);
    }
    
    protected String unableToReleaseBatchStatement$str() {
        return "HHH000352: Unable to release batch statement...";
    }
    
    @Override
    public final void unableToReleaseCacheLock(final CacheException ce) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToReleaseCacheLock$str(), ce);
    }
    
    protected String unableToReleaseCacheLock$str() {
        return "HHH000353: Could not release a cache lock: %s";
    }
    
    @Override
    public final void unableToReleaseContext(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToReleaseContext$str(), message);
    }
    
    protected String unableToReleaseContext$str() {
        return "HHH000354: Unable to release initial context: %s";
    }
    
    @Override
    public final void unableToReleaseCreatedMBeanServer(final String string) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToReleaseCreatedMBeanServer$str(), string);
    }
    
    protected String unableToReleaseCreatedMBeanServer$str() {
        return "HHH000355: Unable to release created MBeanServer: %s";
    }
    
    @Override
    public final void unableToReleaseIsolatedConnection(final Throwable ignore) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToReleaseIsolatedConnection$str(), ignore);
    }
    
    protected String unableToReleaseIsolatedConnection$str() {
        return "HHH000356: Unable to release isolated connection [%s]";
    }
    
    @Override
    public final void unableToReleaseTypeInfoResultSet() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToReleaseTypeInfoResultSet$str(), new Object[0]);
    }
    
    protected String unableToReleaseTypeInfoResultSet$str() {
        return "HHH000357: Unable to release type info result set";
    }
    
    @Override
    public final void unableToRemoveBagJoinFetch() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToRemoveBagJoinFetch$str(), new Object[0]);
    }
    
    protected String unableToRemoveBagJoinFetch$str() {
        return "HHH000358: Unable to erase previously added bag join fetch";
    }
    
    @Override
    public final void unableToResolveAggregateFunction(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToResolveAggregateFunction$str(), name);
    }
    
    protected String unableToResolveAggregateFunction$str() {
        return "HHH000359: Could not resolve aggregate function [%s]; using standard definition";
    }
    
    @Override
    public final void unableToResolveMappingFile(final String xmlFile) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToResolveMappingFile$str(), xmlFile);
    }
    
    protected String unableToResolveMappingFile$str() {
        return "HHH000360: Unable to resolve mapping file [%s]";
    }
    
    @Override
    public final void unableToRetrieveCache(final String namespace, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToRetrieveCache$str(), namespace, message);
    }
    
    protected String unableToRetrieveCache$str() {
        return "HHH000361: Unable to retrieve cache from JNDI [%s]: %s";
    }
    
    @Override
    public final void unableToRetrieveTypeInfoResultSet(final String string) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToRetrieveTypeInfoResultSet$str(), string);
    }
    
    protected String unableToRetrieveTypeInfoResultSet$str() {
        return "HHH000362: Unable to retrieve type info result set: %s";
    }
    
    @Override
    public final void unableToRollbackConnection(final Exception ignore) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToRollbackConnection$str(), ignore);
    }
    
    protected String unableToRollbackConnection$str() {
        return "HHH000363: Unable to rollback connection on exception [%s]";
    }
    
    @Override
    public final void unableToRollbackIsolatedTransaction(final Exception e, final Exception ignore) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToRollbackIsolatedTransaction$str(), e, ignore);
    }
    
    protected String unableToRollbackIsolatedTransaction$str() {
        return "HHH000364: Unable to rollback isolated transaction on error [%s]: [%s]";
    }
    
    protected String unableToRollbackJta$str() {
        return "HHH000365: JTA rollback failed";
    }
    
    @Override
    public final String unableToRollbackJta() {
        return String.format(this.getLoggingLocale(), this.unableToRollbackJta$str(), new Object[0]);
    }
    
    @Override
    public final void unableToRunSchemaUpdate(final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToRunSchemaUpdate$str(), new Object[0]);
    }
    
    protected String unableToRunSchemaUpdate$str() {
        return "HHH000366: Error running schema update";
    }
    
    @Override
    public final void unableToSetTransactionToRollbackOnly(final SystemException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToSetTransactionToRollbackOnly$str(), new Object[0]);
    }
    
    protected String unableToSetTransactionToRollbackOnly$str() {
        return "HHH000367: Could not set transaction to rollback only";
    }
    
    @Override
    public final void unableToStopHibernateService(final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToStopHibernateService$str(), new Object[0]);
    }
    
    protected String unableToStopHibernateService$str() {
        return "HHH000368: Exception while stopping service";
    }
    
    @Override
    public final void unableToStopService(final Class class1, final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, e, this.unableToStopService$str(), class1);
    }
    
    protected String unableToStopService$str() {
        return "HHH000369: Error stopping service [%s]";
    }
    
    @Override
    public final void unableToSwitchToMethodUsingColumnIndex(final Method method) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToSwitchToMethodUsingColumnIndex$str(), method);
    }
    
    protected String unableToSwitchToMethodUsingColumnIndex$str() {
        return "HHH000370: Exception switching from method: [%s] to a method using the column index. Reverting to using: [%<s]";
    }
    
    @Override
    public final void unableToSynchronizeDatabaseStateWithSession(final HibernateException he) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToSynchronizeDatabaseStateWithSession$str(), he);
    }
    
    protected String unableToSynchronizeDatabaseStateWithSession$str() {
        return "HHH000371: Could not synchronize database state with session: %s";
    }
    
    @Override
    public final void unableToToggleAutoCommit(final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToToggleAutoCommit$str(), new Object[0]);
    }
    
    protected String unableToToggleAutoCommit$str() {
        return "HHH000372: Could not toggle autocommit";
    }
    
    @Override
    public final void unableToTransformClass(final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unableToTransformClass$str(), message);
    }
    
    protected String unableToTransformClass$str() {
        return "HHH000373: Unable to transform class: %s";
    }
    
    @Override
    public final void unableToUnbindFactoryFromJndi(final JndiException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToUnbindFactoryFromJndi$str(), new Object[0]);
    }
    
    protected String unableToUnbindFactoryFromJndi$str() {
        return "HHH000374: Could not unbind factory from JNDI";
    }
    
    protected String unableToUpdateHiValue$str() {
        return "HHH000375: Could not update hi value in: %s";
    }
    
    @Override
    public final String unableToUpdateHiValue(final String tableName) {
        return String.format(this.getLoggingLocale(), this.unableToUpdateHiValue$str(), tableName);
    }
    
    @Override
    public final void unableToUpdateQueryHiValue(final String tableName, final SQLException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, e, this.unableToUpdateQueryHiValue$str(), tableName);
    }
    
    protected String unableToUpdateQueryHiValue$str() {
        return "HHH000376: Could not updateQuery hi value in: %s";
    }
    
    @Override
    public final void unableToWrapResultSet(final SQLException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, e, this.unableToWrapResultSet$str(), new Object[0]);
    }
    
    protected String unableToWrapResultSet$str() {
        return "HHH000377: Error wrapping result set";
    }
    
    @Override
    public final void unableToWriteCachedFile(final String path, final String message) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToWriteCachedFile$str(), path, message);
    }
    
    protected String unableToWriteCachedFile$str() {
        return "HHH000378: I/O reported error writing cached file: %s: %s";
    }
    
    @Override
    public final void unexpectedLiteralTokenType(final int type) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unexpectedLiteralTokenType$str(), (Object)type);
    }
    
    protected String unexpectedLiteralTokenType$str() {
        return "HHH000380: Unexpected literal token type [%s] passed for numeric processing";
    }
    
    @Override
    public final void unexpectedRowCounts() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unexpectedRowCounts$str(), new Object[0]);
    }
    
    protected String unexpectedRowCounts$str() {
        return "HHH000381: JDBC driver did not return the expected number of row counts";
    }
    
    @Override
    public final void unknownBytecodeProvider(final String providerName, final String defaultProvider) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unknownBytecodeProvider$str(), providerName, defaultProvider);
    }
    
    protected String unknownBytecodeProvider$str() {
        return "HHH000382: Unrecognized bytecode provider [%s]; using the default implementation [%s]";
    }
    
    @Override
    public final void unknownIngresVersion(final int databaseMajorVersion) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unknownIngresVersion$str(), (Object)databaseMajorVersion);
    }
    
    protected String unknownIngresVersion$str() {
        return "HHH000383: Unknown Ingres major version [%s]; using Ingres 9.2 dialect";
    }
    
    @Override
    public final void unknownOracleVersion(final int databaseMajorVersion) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unknownOracleVersion$str(), (Object)databaseMajorVersion);
    }
    
    protected String unknownOracleVersion$str() {
        return "HHH000384: Unknown Oracle major version [%s]";
    }
    
    @Override
    public final void unknownSqlServerVersion(final int databaseMajorVersion, final Class<? extends Dialect> dialectClass) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unknownSqlServerVersion$str(), (Object)databaseMajorVersion, dialectClass);
    }
    
    protected String unknownSqlServerVersion$str() {
        return "HHH000385: Unknown Microsoft SQL Server major version [%s] using [%s] dialect";
    }
    
    @Override
    public final void unregisteredResultSetWithoutStatement() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unregisteredResultSetWithoutStatement$str(), new Object[0]);
    }
    
    protected String unregisteredResultSetWithoutStatement$str() {
        return "HHH000386: ResultSet had no statement associated with it, but was not yet registered";
    }
    
    @Override
    public final void unregisteredStatement() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.unregisteredStatement$str(), new Object[0]);
    }
    
    protected String unregisteredStatement$str() {
        return "HHH000387: ResultSet's statement was not registered";
    }
    
    @Override
    public final void unsuccessful(final String sql) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unsuccessful$str(), sql);
    }
    
    protected String unsuccessful$str() {
        return "HHH000388: Unsuccessful: %s";
    }
    
    @Override
    public final void unsupportedAfterStatement() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unsupportedAfterStatement$str(), new Object[0]);
    }
    
    protected String unsupportedAfterStatement$str() {
        return "HHH000390: Overriding release mode as connection provider does not support 'after_statement'";
    }
    
    @Override
    public final void unsupportedIngresVersion() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unsupportedIngresVersion$str(), new Object[0]);
    }
    
    protected String unsupportedIngresVersion$str() {
        return "HHH000391: Ingres 10 is not yet fully supported; using Ingres 9.3 dialect";
    }
    
    @Override
    public final void unsupportedInitialValue(final String propertyName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unsupportedInitialValue$str(), propertyName);
    }
    
    protected String unsupportedInitialValue$str() {
        return "HHH000392: Hibernate does not support SequenceGenerator.initialValue() unless '%s' set";
    }
    
    @Override
    public final void unsupportedMultiTableBulkHqlJpaql(final int majorVersion, final int minorVersion, final int buildId) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unsupportedMultiTableBulkHqlJpaql$str(), (Object)majorVersion, minorVersion, buildId);
    }
    
    protected String unsupportedMultiTableBulkHqlJpaql$str() {
        return "HHH000393: The %s.%s.%s version of H2 implements temporary table creation such that it commits current transaction; multi-table, bulk hql/jpaql will not work properly";
    }
    
    @Override
    public final void unsupportedOracleVersion() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unsupportedOracleVersion$str(), new Object[0]);
    }
    
    protected String unsupportedOracleVersion$str() {
        return "HHH000394: Oracle 11g is not yet fully supported; using Oracle 10g dialect";
    }
    
    @Override
    public final void updatingSchema() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.updatingSchema$str(), new Object[0]);
    }
    
    protected String updatingSchema$str() {
        return "HHH000396: Updating schema";
    }
    
    @Override
    public final void usingDefaultIdGeneratorSegmentValue(final String tableName, final String segmentColumnName, final String defaultToUse) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.usingDefaultIdGeneratorSegmentValue$str(), tableName, segmentColumnName, defaultToUse);
    }
    
    protected String usingDefaultIdGeneratorSegmentValue$str() {
        return "HHH000398: Explicit segment value for id generator [%s.%s] suggested; using default [%s]";
    }
    
    @Override
    public final void usingDefaultTransactionStrategy() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.usingDefaultTransactionStrategy$str(), new Object[0]);
    }
    
    protected String usingDefaultTransactionStrategy$str() {
        return "HHH000399: Using default transaction strategy (direct JDBC transactions)";
    }
    
    @Override
    public final void usingDialect(final Dialect dialect) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.usingDialect$str(), dialect);
    }
    
    protected String usingDialect$str() {
        return "HHH000400: Using dialect: %s";
    }
    
    @Override
    public final void usingOldDtd() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.usingOldDtd$str(), new Object[0]);
    }
    
    protected String usingOldDtd$str() {
        return "HHH000404: Don't use old DTDs, read the Hibernate 3.x Migration Guide";
    }
    
    @Override
    public final void usingUuidHexGenerator(final String name, final String name2) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.usingUuidHexGenerator$str(), name, name2);
    }
    
    protected String usingUuidHexGenerator$str() {
        return "HHH000409: Using %s which does not generate IETF RFC 4122 compliant UUID values; consider using %s instead";
    }
    
    @Override
    public final void validatorNotFound() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.validatorNotFound$str(), new Object[0]);
    }
    
    protected String validatorNotFound$str() {
        return "HHH000410: Hibernate Validator not found: ignoring";
    }
    
    @Override
    public final void version(final String versionString) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.version$str(), versionString);
    }
    
    protected String version$str() {
        return "HHH000412: Hibernate ORM core version %s";
    }
    
    @Override
    public final void warningsCreatingTempTable(final SQLWarning warning) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.warningsCreatingTempTable$str(), warning);
    }
    
    protected String warningsCreatingTempTable$str() {
        return "HHH000413: Warnings creating temp table: %s";
    }
    
    @Override
    public final void willNotRegisterListeners() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.willNotRegisterListeners$str(), new Object[0]);
    }
    
    protected String willNotRegisterListeners$str() {
        return "HHH000414: Property hibernate.search.autoregister_listeners is set to false. No attempt will be made to register Hibernate Search event listeners.";
    }
    
    @Override
    public final void writeLocksNotSupported(final String entityName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.writeLocksNotSupported$str(), entityName);
    }
    
    protected String writeLocksNotSupported$str() {
        return "HHH000416: Write locks via update not supported for non-versioned entities [%s]";
    }
    
    @Override
    public final void writingGeneratedSchemaToFile(final String outputFile) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.writingGeneratedSchemaToFile$str(), outputFile);
    }
    
    protected String writingGeneratedSchemaToFile$str() {
        return "HHH000417: Writing generated schema to file: %s";
    }
    
    @Override
    public final void addingOverrideFor(final String name, final String name2) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.addingOverrideFor$str(), name, name2);
    }
    
    protected String addingOverrideFor$str() {
        return "HHH000418: Adding override for %s: %s";
    }
    
    @Override
    public final void resolvedSqlTypeDescriptorForDifferentSqlCode(final String name, final String valueOf, final String name2, final String valueOf2) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.resolvedSqlTypeDescriptorForDifferentSqlCode$str(), name, valueOf, name2, valueOf2);
    }
    
    protected String resolvedSqlTypeDescriptorForDifferentSqlCode$str() {
        return "HHH000419: Resolved SqlTypeDescriptor is for a different SQL code. %s has sqlCode=%s; type override %s has sqlCode=%s";
    }
    
    @Override
    public final void closingUnreleasedBatch() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.closingUnreleasedBatch$str(), new Object[0]);
    }
    
    protected String closingUnreleasedBatch$str() {
        return "HHH000420: Closing un-released batch";
    }
    
    @Override
    public final void disablingContextualLOBCreation(final String nonContextualLobCreation) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.disablingContextualLOBCreation$str(), nonContextualLobCreation);
    }
    
    protected String disablingContextualLOBCreation$str() {
        return "HHH000421: Disabling contextual LOB creation as %s is true";
    }
    
    @Override
    public final void disablingContextualLOBCreationSinceConnectionNull() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.disablingContextualLOBCreationSinceConnectionNull$str(), new Object[0]);
    }
    
    protected String disablingContextualLOBCreationSinceConnectionNull$str() {
        return "HHH000422: Disabling contextual LOB creation as connection was null";
    }
    
    @Override
    public final void disablingContextualLOBCreationSinceOldJdbcVersion(final int jdbcMajorVersion) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.disablingContextualLOBCreationSinceOldJdbcVersion$str(), (Object)jdbcMajorVersion);
    }
    
    protected String disablingContextualLOBCreationSinceOldJdbcVersion$str() {
        return "HHH000423: Disabling contextual LOB creation as JDBC driver reported JDBC version [%s] less than 4";
    }
    
    @Override
    public final void disablingContextualLOBCreationSinceCreateClobFailed(final Throwable t) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.disablingContextualLOBCreationSinceCreateClobFailed$str(), t);
    }
    
    protected String disablingContextualLOBCreationSinceCreateClobFailed$str() {
        return "HHH000424: Disabling contextual LOB creation as createClob() method threw error: %s";
    }
    
    @Override
    public final void unableToCloseSessionButSwallowingError(final HibernateException e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.unableToCloseSessionButSwallowingError$str(), e);
    }
    
    protected String unableToCloseSessionButSwallowingError$str() {
        return "HHH000425: Could not close session; swallowing exception[%s] as transaction completed";
    }
    
    @Override
    public final void setManagerLookupClass() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.setManagerLookupClass$str(), new Object[0]);
    }
    
    protected String setManagerLookupClass$str() {
        return "HHH000426: You should set hibernate.transaction.jta.platform if cache is enabled";
    }
    
    @Override
    public final void legacyTransactionManagerStrategy(final String name, final String jtaPlatform) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.legacyTransactionManagerStrategy$str(), name, jtaPlatform);
    }
    
    protected String legacyTransactionManagerStrategy$str() {
        return "HHH000428: Encountered legacy TransactionManagerLookup specified; convert to newer %s contract specified via %s setting";
    }
    
    @Override
    public final void entityIdentifierValueBindingExists(final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.entityIdentifierValueBindingExists$str(), name);
    }
    
    protected String entityIdentifierValueBindingExists$str() {
        return "HHH000429: Setting entity-identifier value binding where one already existed: %s.";
    }
    
    @Override
    public final void noColumnsSpecifiedForIndex(final String indexName, final String tableName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.noColumnsSpecifiedForIndex$str(), indexName, tableName);
    }
    
    protected String noColumnsSpecifiedForIndex$str() {
        return "HHH000432: There were not column names specified for index %s on table %s";
    }
    
    @Override
    public final void timestampCachePuts(final long updateTimestampsCachePutCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.timestampCachePuts$str(), (Object)updateTimestampsCachePutCount);
    }
    
    protected String timestampCachePuts$str() {
        return "HHH000433: update timestamps cache puts: %s";
    }
    
    @Override
    public final void timestampCacheHits(final long updateTimestampsCachePutCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.timestampCacheHits$str(), (Object)updateTimestampsCachePutCount);
    }
    
    protected String timestampCacheHits$str() {
        return "HHH000434: update timestamps cache hits: %s";
    }
    
    @Override
    public final void timestampCacheMisses(final long updateTimestampsCachePutCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.timestampCacheMisses$str(), (Object)updateTimestampsCachePutCount);
    }
    
    protected String timestampCacheMisses$str() {
        return "HHH000435: update timestamps cache misses: %s";
    }
    
    @Override
    public final void entityManagerFactoryAlreadyRegistered(final String emfName, final String propertyName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.entityManagerFactoryAlreadyRegistered$str(), emfName, propertyName);
    }
    
    protected String entityManagerFactoryAlreadyRegistered$str() {
        return "HHH000436: Entity manager factory name (%s) is already registered.  If entity manager will be clustered or passivated, specify a unique value for property '%s'";
    }
    
    @Override
    public final void cannotResolveNonNullableTransientDependencies(final String transientEntityString, final Set<String> dependentEntityStrings, final Set<String> nonNullableAssociationPaths) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.cannotResolveNonNullableTransientDependencies$str(), transientEntityString, dependentEntityStrings, nonNullableAssociationPaths);
    }
    
    protected String cannotResolveNonNullableTransientDependencies$str() {
        return "HHH000437: Attempting to save one or more entities that have a non-nullable association with an unsaved transient entity. The unsaved transient entity must be saved in an operation prior to saving these dependent entities.\n\tUnsaved transient entity: (%s)\n\tDependent entities: (%s)\n\tNon-nullable association(s): (%s)";
    }
    
    @Override
    public final void naturalIdCachePuts(final long naturalIdCachePutCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.naturalIdCachePuts$str(), (Object)naturalIdCachePutCount);
    }
    
    protected String naturalIdCachePuts$str() {
        return "HHH000438: NaturalId cache puts: %s";
    }
    
    @Override
    public final void naturalIdCacheHits(final long naturalIdCacheHitCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.naturalIdCacheHits$str(), (Object)naturalIdCacheHitCount);
    }
    
    protected String naturalIdCacheHits$str() {
        return "HHH000439: NaturalId cache hits: %s";
    }
    
    @Override
    public final void naturalIdCacheMisses(final long naturalIdCacheMissCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.naturalIdCacheMisses$str(), (Object)naturalIdCacheMissCount);
    }
    
    protected String naturalIdCacheMisses$str() {
        return "HHH000440: NaturalId cache misses: %s";
    }
    
    @Override
    public final void naturalIdMaxQueryTime(final long naturalIdQueryExecutionMaxTime) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.naturalIdMaxQueryTime$str(), (Object)naturalIdQueryExecutionMaxTime);
    }
    
    protected String naturalIdMaxQueryTime$str() {
        return "HHH000441: Max NaturalId query time: %sms";
    }
    
    @Override
    public final void naturalIdQueriesExecuted(final long naturalIdQueriesExecutionCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.naturalIdQueriesExecuted$str(), (Object)naturalIdQueriesExecutionCount);
    }
    
    protected String naturalIdQueriesExecuted$str() {
        return "HHH000442: NaturalId queries executed to database: %s";
    }
    
    @Override
    public final void tooManyInExpressions(final String dialectName, final int limit, final String paramName, final int size) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.tooManyInExpressions$str(), dialectName, limit, paramName, size);
    }
    
    protected String tooManyInExpressions$str() {
        return "HHH000443: Dialect [%s] limits the number of elements in an IN predicate to %s entries.  However, the given parameter list [%s] contained %s entries, which will likely cause failures to execute the query in the database";
    }
    
    @Override
    public final void usingFollowOnLocking() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.usingFollowOnLocking$str(), new Object[0]);
    }
    
    protected String usingFollowOnLocking$str() {
        return "HHH000444: Encountered request for locking however dialect reports that database prefers locking be done in a separate select (follow-on locking); results will be locked after initial query executes";
    }
    
    @Override
    public final void aliasSpecificLockingWithFollowOnLocking(final LockMode lockMode) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.aliasSpecificLockingWithFollowOnLocking$str(), lockMode);
    }
    
    protected String aliasSpecificLockingWithFollowOnLocking$str() {
        return "HHH000445: Alias-specific lock modes requested, which is not currently supported with follow-on locking; all acquired locks will be [%s]";
    }
    
    @Override
    public final void embedXmlAttributesNoLongerSupported() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.embedXmlAttributesNoLongerSupported$str(), new Object[0]);
    }
    
    protected String embedXmlAttributesNoLongerSupported$str() {
        return "HHH000446: embed-xml attributes were intended to be used for DOM4J entity mode. Since that entity mode has been removed, embed-xml attributes are no longer supported and should be removed from mappings.";
    }
    
    @Override
    public final void explicitSkipLockedLockCombo() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.explicitSkipLockedLockCombo$str(), new Object[0]);
    }
    
    protected String explicitSkipLockedLockCombo$str() {
        return "HHH000447: Explicit use of UPGRADE_SKIPLOCKED in lock() calls is not recommended; use normal UPGRADE locking instead";
    }
    
    @Override
    public final void multipleValidationModes(final String modes) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.multipleValidationModes$str(), modes);
    }
    
    protected String multipleValidationModes$str() {
        return "HHH000448: 'jakarta.persistence.validation.mode' named multiple values: %s";
    }
    
    @Override
    public final void nonCompliantMapConversion(final String collectionRole) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.nonCompliantMapConversion$str(), collectionRole);
    }
    
    protected String nonCompliantMapConversion$str() {
        return "HHH000449: @Convert annotation applied to Map attribute [%s] did not explicitly specify attributeName using 'key'/'value' as required by spec; attempting to DoTheRightThing";
    }
    
    @Override
    public final void alternateServiceRole(final String requestedRole, final String targetRole) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.alternateServiceRole$str(), requestedRole, targetRole);
    }
    
    protected String alternateServiceRole$str() {
        return "HHH000450: Encountered request for Service by non-primary service role [%s -> %s]; please update usage";
    }
    
    @Override
    public final void rollbackFromBackgroundThread(final int status) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.rollbackFromBackgroundThread$str(), (Object)status);
    }
    
    protected String rollbackFromBackgroundThread$str() {
        return "HHH000451: Transaction afterCompletion called by a background thread; delaying afterCompletion processing until the original thread can handle it. [status=%s]";
    }
    
    @Override
    public final void unableToLoadScannedClassOrResource(final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToLoadScannedClassOrResource$str(), new Object[0]);
    }
    
    protected String unableToLoadScannedClassOrResource$str() {
        return "HHH000452: Exception while loading a class or resource found during scanning";
    }
    
    @Override
    public final void unableToDiscoverOsgiService(final String service, final Exception e) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToDiscoverOsgiService$str(), service);
    }
    
    protected String unableToDiscoverOsgiService$str() {
        return "HHH000453: Exception while discovering OSGi service implementations: %s";
    }
    
    @Override
    public final void unsupportedNamedParameters() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unsupportedNamedParameters$str(), new Object[0]);
    }
    
    protected String unsupportedNamedParameters$str() {
        return "HHH000456: Named parameters are used for a callable statement, but database metadata indicates named parameters are not supported.";
    }
    
    @Override
    public final void creatingPooledLoOptimizer(final int incrementSize, final String name) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.creatingPooledLoOptimizer$str(), (Object)incrementSize, name);
    }
    
    protected String creatingPooledLoOptimizer$str() {
        return "HHH000467: Creating pooled optimizer (lo) with [incrementSize=%s; returnClass=%s]";
    }
    
    @Override
    public final void logBadHbmAttributeConverterType(final String type, final String exceptionMessage) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.logBadHbmAttributeConverterType$str(), type, exceptionMessage);
    }
    
    protected String logBadHbmAttributeConverterType$str() {
        return "HHH000468: Unable to interpret type [%s] as an AttributeConverter due to an exception: %s";
    }
    
    protected String usingStoppedClassLoaderService$str() {
        return "HHH000469: The ClassLoaderService can not be reused. This instance was stopped already.";
    }
    
    @Override
    public final HibernateException usingStoppedClassLoaderService() {
        final HibernateException result = new HibernateException(String.format(this.getLoggingLocale(), this.usingStoppedClassLoaderService$str(), new Object[0]));
        _copyStackTraceMinusOne(result);
        return result;
    }
    
    private static void _copyStackTraceMinusOne(final Throwable e) {
        final StackTraceElement[] st = e.getStackTrace();
        e.setStackTrace(Arrays.copyOfRange(st, 1, st.length));
    }
    
    @Override
    public final void logUnexpectedSessionInCollectionNotConnected(final String msg) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.logUnexpectedSessionInCollectionNotConnected$str(), msg);
    }
    
    protected String logUnexpectedSessionInCollectionNotConnected$str() {
        return "HHH000470: An unexpected session is defined for a collection, but the collection is not connected to that session. A persistent collection may only be associated with one session at a time. Overwriting session. %s";
    }
    
    @Override
    public final void logCannotUnsetUnexpectedSessionInCollection(final String msg) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.logCannotUnsetUnexpectedSessionInCollection$str(), msg);
    }
    
    protected String logCannotUnsetUnexpectedSessionInCollection$str() {
        return "HHH000471: Cannot unset session in a collection because an unexpected session is defined. A persistent collection may only be associated with one session at a time. %s";
    }
    
    @Override
    public final void hikariProviderClassNotFound() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.hikariProviderClassNotFound$str(), new Object[0]);
    }
    
    protected String hikariProviderClassNotFound$str() {
        return "HHH000472: Hikari properties were encountered, but the Hikari ConnectionProvider was not found on the classpath; these properties are going to be ignored.";
    }
    
    @Override
    public final void cachedFileObsolete(final File cachedFile) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.cachedFileObsolete$str(), cachedFile);
    }
    
    protected String cachedFileObsolete$str() {
        return "HHH000473: Omitting cached file [%s] as the mapping file is newer";
    }
    
    protected String ambiguousPropertyMethods$str() {
        return "HHH000474: Ambiguous persistent property methods detected on %s; mark one as @Transient: [%s] and [%s]";
    }
    
    @Override
    public final String ambiguousPropertyMethods(final String entityName, final String oneMethodSig, final String secondMethodSig) {
        return String.format(this.getLoggingLocale(), this.ambiguousPropertyMethods$str(), entityName, oneMethodSig, secondMethodSig);
    }
    
    @Override
    public final void logCannotLocateIndexColumnInformation(final String columnIdentifierText, final String indexIdentifierText) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.logCannotLocateIndexColumnInformation$str(), columnIdentifierText, indexIdentifierText);
    }
    
    protected String logCannotLocateIndexColumnInformation$str() {
        return "HHH000475: Cannot locate column information using identifier [%s]; ignoring index [%s]";
    }
    
    @Override
    public final void executingScript(final String scriptName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.executingScript$str(), scriptName);
    }
    
    protected String executingScript$str() {
        return "HHH000476: Executing script [%s]";
    }
    
    @Override
    public final void startingDelayedSchemaDrop() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.startingDelayedSchemaDrop$str(), new Object[0]);
    }
    
    protected String startingDelayedSchemaDrop$str() {
        return "HHH000477: Starting delayed evictData of schema as part of SessionFactory shut-down'";
    }
    
    @Override
    public final void unsuccessfulSchemaManagementCommand(final String command) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.unsuccessfulSchemaManagementCommand$str(), command);
    }
    
    protected String unsuccessfulSchemaManagementCommand$str() {
        return "HHH000478: Unsuccessful: %s";
    }
    
    protected String collectionNotProcessedByFlush$str() {
        return "HHH000479: Collection [%s] was not processed by flush(). This is likely due to unsafe use of the session (e.g. used in multiple threads concurrently, updates during entity lifecycle hooks).";
    }
    
    @Override
    public final String collectionNotProcessedByFlush(final String role) {
        return String.format(this.getLoggingLocale(), this.collectionNotProcessedByFlush$str(), role);
    }
    
    @Override
    public final void stalePersistenceContextInEntityEntry(final String msg) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.stalePersistenceContextInEntityEntry$str(), msg);
    }
    
    protected String stalePersistenceContextInEntityEntry$str() {
        return "HHH000480: A ManagedEntity was associated with a stale PersistenceContext. A ManagedEntity may only be associated with one PersistenceContext at a time; %s";
    }
    
    @Override
    public final void unknownJavaTypeNoEqualsHashCode(final Class javaType) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unknownJavaTypeNoEqualsHashCode$str(), javaType);
    }
    
    protected String unknownJavaTypeNoEqualsHashCode$str() {
        return "HHH000481: Encountered Java type [%s] for which we could not locate a JavaType and which does not appear to implement equals and/or hashCode.  This can lead to significant performance problems when performing equality/dirty checking involving this Java type.  Consider registering a custom JavaType or at least implementing equals/hashCode.";
    }
    
    @Override
    public final void emptyCompositesEnabled() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.emptyCompositesEnabled$str(), new Object[0]);
    }
    
    protected String emptyCompositesEnabled$str() {
        return "HHH000483: An experimental - and now also deprecated - feature has been enabled (hibernate.create_empty_composites.enabled=true) that instantiates empty composite/embedded objects when all of its attribute values are null. This feature has known issues and should not be used in production. See Hibernate Jira issue HHH-11936 for details.";
    }
    
    @Override
    public final void viburProviderClassNotFound() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.viburProviderClassNotFound$str(), new Object[0]);
    }
    
    protected String viburProviderClassNotFound$str() {
        return "HHH000484: Vibur properties were encountered, but the Vibur ConnectionProvider was not found on the classpath; these properties are going to be ignored.";
    }
    
    @Override
    public final void attemptToAssociateProxyWithTwoOpenSessions(final String entityName, final Object id) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.ERROR, null, this.attemptToAssociateProxyWithTwoOpenSessions$str(), entityName, id);
    }
    
    protected String attemptToAssociateProxyWithTwoOpenSessions$str() {
        return "HHH000485: Illegally attempted to associate a proxy for entity [%s] with id [%s] with two open sessions.";
    }
    
    @Override
    public final void agroalProviderClassNotFound() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.agroalProviderClassNotFound$str(), new Object[0]);
    }
    
    protected String agroalProviderClassNotFound$str() {
        return "HHH000486: Agroal properties were encountered, but the Agroal ConnectionProvider was not found on the classpath; these properties are going to be ignored.";
    }
    
    @Override
    public final void immutableEntityUpdateQuery(final String sourceQuery, final String querySpaces) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.immutableEntityUpdateQuery$str(), sourceQuery, querySpaces);
    }
    
    protected String immutableEntityUpdateQuery$str() {
        return "HHH000487: The query: [%s] attempts to update an immutable entity: %s";
    }
    
    protected String bytecodeEnhancementFailedUnableToGetPrivateLookupFor$str() {
        return "HHH000488: Bytecode enhancement failed for class: %1$s. It might be due to the Java module system preventing Hibernate ORM from defining an enhanced class in the same package as class %1$s. In this case, the class should be opened and exported to Hibernate ORM.";
    }
    
    @Override
    public final String bytecodeEnhancementFailedUnableToGetPrivateLookupFor(final String className) {
        return String.format(this.getLoggingLocale(), this.bytecodeEnhancementFailedUnableToGetPrivateLookupFor$str(), className);
    }
    
    @Override
    public final void noJtaPlatform() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.noJtaPlatform$str(), new Object[0]);
    }
    
    protected String noJtaPlatform$str() {
        return "HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)";
    }
    
    @Override
    public final void usingJtaPlatform(final String jtaPlatformClassName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.usingJtaPlatform$str(), jtaPlatformClassName);
    }
    
    protected String usingJtaPlatform$str() {
        return "HHH000490: Using JTA platform [%s]";
    }
    
    @Override
    public final void ignoreNotFoundWithFetchTypeLazy(final String entity, final String association) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.ignoreNotFoundWithFetchTypeLazy$str(), entity, association);
    }
    
    protected String ignoreNotFoundWithFetchTypeLazy$str() {
        return "HHH000491: '%1$s.%2$s' uses both @NotFound and FetchType.LAZY. @ManyToOne and @OneToOne associations mapped with @NotFound are forced to EAGER fetching.";
    }
    
    @Override
    public final void queryPlanCacheHits(final long queryPlanCacheHitCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.queryPlanCacheHits$str(), (Object)queryPlanCacheHitCount);
    }
    
    protected String queryPlanCacheHits$str() {
        return "HHH000492: Query plan cache hits: %s";
    }
    
    @Override
    public final void queryPlanCacheMisses(final long queryPlanCacheMissCount) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.queryPlanCacheMisses$str(), (Object)queryPlanCacheMissCount);
    }
    
    protected String queryPlanCacheMisses$str() {
        return "HHH000493: Query plan cache misses: %s";
    }
    
    @Override
    public final void ignoreQueuedOperationsOnMerge(final String collectionInfoString) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.ignoreQueuedOperationsOnMerge$str(), collectionInfoString);
    }
    
    protected String ignoreQueuedOperationsOnMerge$str() {
        return "HHH000494: Attempt to merge an uninitialized collection with queued operations; queued operations will be ignored: %s";
    }
    
    @Override
    public final void queuedOperationWhenAttachToSession(final String collectionInfoString) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.queuedOperationWhenAttachToSession$str(), collectionInfoString);
    }
    
    protected String queuedOperationWhenAttachToSession$str() {
        return "HHH000495: Attaching an uninitialized collection with queued operations to a session: %s";
    }
    
    @Override
    public final void queuedOperationWhenDetachFromSession(final String collectionInfoString) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.INFO, null, this.queuedOperationWhenDetachFromSession$str(), collectionInfoString);
    }
    
    protected String queuedOperationWhenDetachFromSession$str() {
        return "HHH000496: Detaching an uninitialized collection with queued operations from a session: %s";
    }
    
    @Override
    public final void sequenceIncrementSizeMismatch(final String sequenceName, final int incrementSize, final int databaseIncrementSize) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.sequenceIncrementSizeMismatch$str(), sequenceName, incrementSize, databaseIncrementSize);
    }
    
    protected String sequenceIncrementSizeMismatch$str() {
        return "HHH000497: The increment size of the [%s] sequence is set to [%d] in the entity mapping while the associated database sequence increment size is [%d]. The database sequence increment size will take precedence to avoid identifier allocation conflicts.";
    }
    
    @Override
    public final void queuedOperationWhenDetachFromSessionOnRollback(final String collectionInfoString) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.queuedOperationWhenDetachFromSessionOnRollback$str(), collectionInfoString);
    }
    
    protected String queuedOperationWhenDetachFromSessionOnRollback$str() {
        return "HHH000498: Detaching an uninitialized collection with queued operations from a session due to rollback: %s";
    }
    
    @Override
    public final void ignoreImmutablePropertyModification(final String propertyName, final String entityName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.ignoreImmutablePropertyModification$str(), propertyName, entityName);
    }
    
    protected String ignoreImmutablePropertyModification$str() {
        return "HHH000502: The [%s] property of the [%s] entity was modified, but it won't be updated because the property is immutable.";
    }
    
    @Override
    public final void multipleSchemaCreationSettingsDefined() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.multipleSchemaCreationSettingsDefined$str(), new Object[0]);
    }
    
    protected String multipleSchemaCreationSettingsDefined$str() {
        return "HHH000504: Multiple configuration properties defined to create schema. Choose at most one among 'jakarta.persistence.create-database-schemas' or 'hibernate.hbm2ddl.create_namespaces'.";
    }
    
    @Override
    public final void ignoringServiceConfigurationError(final Class<?> serviceContract, final ServiceConfigurationError error) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, error, this.ignoringServiceConfigurationError$str(), serviceContract);
    }
    
    protected String ignoringServiceConfigurationError$str() {
        return "HHH000505: Ignoring ServiceConfigurationError caught while trying to instantiate service '%s'.";
    }
    
    @Override
    public final void enabledFiltersWhenDetachFromSession(final String collectionInfoString) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.enabledFiltersWhenDetachFromSession$str(), collectionInfoString);
    }
    
    protected String enabledFiltersWhenDetachFromSession$str() {
        return "HHH000506: Detaching an uninitialized collection with enabled filters from a session: %s";
    }
    
    protected String usingRemovedJavassistBytecodeProvider$str() {
        return "HHH000508: The Javassist based BytecodeProvider has been removed: remove the `hibernate.bytecode.provider` configuration property to switch to the default provider";
    }
    
    @Override
    public final HibernateException usingRemovedJavassistBytecodeProvider() {
        final HibernateException result = new HibernateException(String.format(this.getLoggingLocale(), this.usingRemovedJavassistBytecodeProvider$str(), new Object[0]));
        _copyStackTraceMinusOne(result);
        return result;
    }
    
    @Override
    public final void multiTableInsertNotAvailable(final String entityName) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.multiTableInsertNotAvailable$str(), entityName);
    }
    
    protected String multiTableInsertNotAvailable$str() {
        return "HHH000509: Multi-table insert is not available due to missing identity and window function support for: %s";
    }
    
    @Override
    public final void fetchModeJoinWithLazyWarning(final String role) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.fetchModeJoinWithLazyWarning$str(), role);
    }
    
    protected String fetchModeJoinWithLazyWarning$str() {
        return "HHH000510: Association with `fetch=\"join\"`/`@Fetch(FetchMode.JOIN)` and `lazy=\"true\"`/`FetchType.LAZY` found. This will be interpreted as lazy: %s";
    }
    
    @Override
    public final void unsupportedDatabaseVersion(final String databaseName, final String actualVersion, final String minimumVersion) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unsupportedDatabaseVersion$str(), databaseName, actualVersion, minimumVersion);
    }
    
    protected String unsupportedDatabaseVersion$str() {
        return "HHH000511: The %2$s version for [%s] is no longer supported, hence certain features may not work properly. The minimum supported version is %3$s. Check the community dialects project for available legacy versions.";
    }
    
    @Override
    public final void unableToDetermineCockroachDatabaseVersion(final String minimumVersion) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.unableToDetermineCockroachDatabaseVersion$str(), minimumVersion);
    }
    
    protected String unableToDetermineCockroachDatabaseVersion$str() {
        return "HHH000512: The database version version for the Cockroach Dialect could not be determined. The minimum supported version (%s) has been set instead.";
    }
    
    @Override
    public final void unableToGenerateReflectionOptimizer(final String className, final String cause) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.unableToGenerateReflectionOptimizer$str(), className, cause);
    }
    
    protected String unableToGenerateReflectionOptimizer$str() {
        return "HHH000513: Unable to create the ReflectionOptimizer for [%s]: %s";
    }
    
    @Override
    public final void postgreSQLJdbcDriverNotAccessible() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.postgreSQLJdbcDriverNotAccessible$str(), new Object[0]);
    }
    
    protected String postgreSQLJdbcDriverNotAccessible$str() {
        return "HHH000514: PostgreSQL JDBC driver classes are inaccessible and thus, certain DDL types like JSONB, JSON, GEOMETRY can not be used.";
    }
    
    protected String nullIdentitySelectString$str() {
        return "HHH000515: Can't retrieve the generated identity value, because the dialect does not support selecting the last generated identity and 'hibernate.jdbc.use_get_generated_keys' was disabled";
    }
    
    @Override
    public final HibernateException nullIdentitySelectString() {
        final HibernateException result = new HibernateException(String.format(this.getLoggingLocale(), this.nullIdentitySelectString$str(), new Object[0]));
        _copyStackTraceMinusOne(result);
        return result;
    }
    
    @Override
    public final void enhancementDiscoveryFailed(final String className, final Throwable cause) {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, cause, this.enhancementDiscoveryFailed$str(), className);
    }
    
    protected String enhancementDiscoveryFailed$str() {
        return "HHH000516: Failed to discover types for enhancement from class: %s";
    }
    
    @Override
    public final void ucpProviderClassNotFound() {
        super.log.logf(EntityManagerMessageLogger_$logger.FQCN, Logger.Level.WARN, null, this.ucpProviderClassNotFound$str(), new Object[0]);
    }
    
    protected String ucpProviderClassNotFound$str() {
        return "HHH000517: UCP properties were encountered, but the UCP ConnectionProvider was not found on the classpath; these properties are going to be ignored.";
    }
    
    static {
        FQCN = EntityManagerMessageLogger_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
